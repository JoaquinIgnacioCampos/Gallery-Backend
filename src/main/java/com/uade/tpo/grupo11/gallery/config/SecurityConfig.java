package com.uade.tpo.grupo11.gallery.config;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

import static org.springframework.security.config.http.SessionCreationPolicy.STATELESS;

// El portero de la API: que rutas son publicas, cuales piden login y cuales piden rol.
// Se evalua de arriba hacia abajo y gana la primera regla que coincide: el orden importa.
@Configuration
@EnableWebSecurity
public class SecurityConfig {

    @Autowired
    private JwtAuthenticationFilter jwtAuthFilter;

    @Autowired
    private AuthenticationProvider authenticationProvider;

    @Autowired
    private JwtAuthenticationEntryPoint jwtAuthenticationEntryPoint;

    @Autowired
    private AccesoDenegadoHandler accesoDenegadoHandler;

    // Define que rutas son publicas, cuales exigen estar logueado y cuales exigen un rol.
    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
                // CSRF se apaga porque no usamos cookies de sesion: cada peticion
                // se autentica con su token, asi que ese ataque no aplica.
                .csrf(AbstractHttpConfigurer::disable)
                // Habilita CORS usando las reglas de CorsConfig: sin esto el navegador
                // bloquea al frontend porque corre en otro puerto que la API.
                .cors(Customizer.withDefaults())
                .authorizeHttpRequests(req -> req
                        .requestMatchers("/api/v1/auth/**").permitAll()
                        // La documentacion de la API es publica: sin esto Swagger devuelve 401.
                        .requestMatchers("/swagger-ui/**", "/swagger-ui.html", "/v3/api-docs/**").permitAll()
                        // La pagina de error de Spring tiene que ser publica: si no, una excepcion
                        // no manejada se veria como un 401 y el front pediria login sin motivo.
                        .requestMatchers("/error").permitAll()
                        // El chequeo de salud lo usan el hosting y el monitor de disponibilidad: no puede pedir login.
                        .requestMatchers("/actuator/health", "/actuator/health/**").permitAll()


                        // El propio perfil de artista sale del token: sin login no hay "me". Solo lo tienen los
                        // artistas: un ADMIN no tiene perfil, asi que "me" no le aplica y recibe 403 (no un 404).
                        // Va ANTES de la regla de las ventas y los encargos, porque "/api/artistas/*/facturas"
                        // tambien coincide con "/api/artistas/me/facturas" y gana la primera que coincide.
                        .requestMatchers(HttpMethod.GET, "/api/artistas/me", "/api/artistas/me/**")
                                .hasAnyAuthority("ARTISTA", "ARTISTA_CLIENTE")
                        .requestMatchers(HttpMethod.PATCH, "/api/artistas/me")
                                .hasAnyAuthority("ARTISTA", "ARTISTA_CLIENTE")
                        // Las ventas y los encargos de un artista son privados: van ANTES de la
                        // regla publica del catalogo, porque gana la primera que coincide y
                        // "/api/artistas/**" las dejaria abiertas. Que sea SU artista lo verifica el service.
                        .requestMatchers(HttpMethod.GET, "/api/artistas/*/facturas", "/api/artistas/*/encargos")
                                .hasAnyAuthority("ARTISTA", "ARTISTA_CLIENTE", "ADMIN")

                        // El catalogo se puede mirar sin loguearse, pero solo mirar.
                        .requestMatchers(HttpMethod.GET,
                                "/api/obras/**", "/api/variantes/**", "/api/imagenes/**",
                                "/api/estilos/**", "/api/tamanios-lienzo/**", "/api/marcos/**",
                                "/api/artistas/**").permitAll()

                        // ADMINISTRACION DE CUENTAS: asignar permisos. Solo ADMIN.
                        .requestMatchers("/api/usuarios/*/rol").hasAuthority("ADMIN")
                        // Listado completo: informacion sensible, solo ADMIN (regla que faltaba agregar).
                        .requestMatchers(HttpMethod.GET, "/api/usuarios").hasAuthority("ADMIN")
                        // METRICAS DEL SISTEMA: solo ADMIN.
                        .requestMatchers(HttpMethod.GET, "/api/admin/metricas")
                        .hasAuthority("ADMIN")

                        // Un usuario puntual: cualquier rol autenticado puede pedirlo; el service decide
                        // si es EL dueño o un ADMIN (OwnershipGuard), no esta regla.
                        .requestMatchers(HttpMethod.GET, "/api/usuarios/*")
                        .hasAnyAuthority("CLIENTE", "ARTISTA", "ARTISTA_CLIENTE", "ADMIN")

                        // CONFIGURACION DEL CATALOGO: estilos, tamanios y marcos son maestros
                        // del sistema, no de un artista puntual. Escribirlos es solo de ADMIN.
                        .requestMatchers(HttpMethod.POST,
                                "/api/estilos/**", "/api/tamanios-lienzo/**", "/api/marcos/**")
                                .hasAuthority("ADMIN")
                        .requestMatchers(HttpMethod.PUT,
                                "/api/estilos/**", "/api/tamanios-lienzo/**", "/api/marcos/**")
                                .hasAuthority("ADMIN")
                        .requestMatchers(HttpMethod.DELETE,
                                "/api/estilos/**", "/api/tamanios-lienzo/**", "/api/marcos/**")
                                .hasAuthority("ADMIN")

                        // PUBLICAR Y GESTIONAR OBRAS: solo quien vende.
                        .requestMatchers(HttpMethod.POST,
                                "/api/obras/**", "/api/variantes/**", "/api/imagenes/**")
                                .hasAnyAuthority("ARTISTA", "ARTISTA_CLIENTE", "ADMIN")
                        .requestMatchers(HttpMethod.PUT,
                                "/api/obras/**", "/api/variantes/**", "/api/imagenes/**")
                                .hasAnyAuthority("ARTISTA", "ARTISTA_CLIENTE", "ADMIN")
                        .requestMatchers(HttpMethod.PATCH, "/api/variantes/**")
                                .hasAnyAuthority("ARTISTA", "ARTISTA_CLIENTE", "ADMIN")
                        .requestMatchers(HttpMethod.DELETE,
                                "/api/obras/**", "/api/variantes/**", "/api/imagenes/**")
                                .hasAnyAuthority("ARTISTA", "ARTISTA_CLIENTE", "ADMIN")


                        // ENCARGOS: los pide quien compra; el estado lo mueve el artista.
                        // Que sea EL artista de ese encargo lo verifica el service, no esta regla.
                        .requestMatchers(HttpMethod.GET, "/api/encargos").hasAuthority("ADMIN")
                        .requestMatchers(HttpMethod.POST, "/api/encargos/**")
                                .hasAnyAuthority("CLIENTE", "ARTISTA_CLIENTE")
                        .requestMatchers(HttpMethod.PATCH, "/api/encargos/**")
                                .hasAnyAuthority("CLIENTE", "ARTISTA", "ARTISTA_CLIENTE")


                        // COMPRAR: carrito y checkout son de quien compra.
                        .requestMatchers("/api/carritos/**", "/api/items-carrito/**", "/api/checkout/**")
                                .hasAnyAuthority("CLIENTE", "ARTISTA_CLIENTE", "ADMIN")


                        // Compras: el listado completo es solo ADMIN; una compra puntual y "mis compras"
                        // quedan abiertas a cualquier rol logueado, el service filtra por comprador/vendedor/ADMIN.
                        .requestMatchers(HttpMethod.GET, "/api/compras").hasAuthority("ADMIN")
                        .requestMatchers(HttpMethod.GET, "/api/compras/me")
                        .hasAnyAuthority("CLIENTE", "ARTISTA", "ARTISTA_CLIENTE", "ADMIN")
                        .requestMatchers(HttpMethod.GET, "/api/compras/**")
                        .hasAnyAuthority("CLIENTE", "ARTISTA", "ARTISTA_CLIENTE", "ADMIN")

                        // Items de factura: el service verifica que seas el comprador o el artista involucrado.
                        .requestMatchers(HttpMethod.GET, "/api/items-factura/**")
                        .hasAnyAuthority("CLIENTE", "ARTISTA", "ARTISTA_CLIENTE", "ADMIN")


                        // Crear una compra vacia a nombre de un usuario es una correccion administrativa: sin esta regla
                        // cualquier usuario logueado podia crearle compras a otro (cae en "anyRequest().authenticated()").
                        .requestMatchers(HttpMethod.POST, "/api/usuarios/*/compras").hasAuthority("ADMIN")

                        // COMPRA/FACTURA/ITEM-FACTURA: los genera el checkout (llamada interna,
                        // no pasa por estas rutas HTTP). Escribirlos a mano queda solo para ADMIN,
                        // por ejemplo para una correccion administrativa.
                        .requestMatchers(HttpMethod.POST,
                                "/api/compras/**", "/api/facturas/**", "/api/items-factura/**")
                                .hasAuthority("ADMIN")
                        .requestMatchers(HttpMethod.PUT,
                                "/api/compras/**", "/api/facturas/**")
                                .hasAuthority("ADMIN")
                        .requestMatchers(HttpMethod.DELETE,
                                "/api/compras/**", "/api/facturas/**")
                                .hasAuthority("ADMIN")
                        // Ver una factura: quien la compró, el artista involucrado, o ADMIN.
                        .requestMatchers(HttpMethod.GET, "/api/facturas/**")
                        .hasAnyAuthority("CLIENTE", "ARTISTA", "ARTISTA_CLIENTE", "ADMIN")

                        // Todo lo demas exige estar logueado, sin importar el rol.
                        .anyRequest().authenticated())
                // STATELESS: el servidor no guarda sesiones. Cada peticion se identifica
                // sola con su token, que es lo que permite escalar sin estado compartido.
                // Sin token valido en una ruta que exige login: 401, el front pide volver a ingresar.
                // Logueado pero sin el rol necesario: 403, volver a ingresar no lo soluciona.
                .exceptionHandling(ex -> ex
                        .authenticationEntryPoint(jwtAuthenticationEntryPoint)
                        .accessDeniedHandler(accesoDenegadoHandler))
                .sessionManagement(session -> session.sessionCreationPolicy(STATELESS))
                .authenticationProvider(authenticationProvider)
                // Nuestro filtro de JWT corre antes que el de usuario y contrasenia de Spring,
                // porque en esta API la identidad llega en el token y no en un formulario.
                .addFilterBefore(jwtAuthFilter, UsernamePasswordAuthenticationFilter.class);

        return http.build();
    }
}
