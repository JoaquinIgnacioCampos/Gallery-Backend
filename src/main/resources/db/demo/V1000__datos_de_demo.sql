-- Datos de ejemplo de la demo (perfil demo). Generado a partir del export de MySQL: no editar a mano.
-- Las fechas de descuento son relativas al dia de la carga, asi siempre hay descuentos vigentes y vencidos.

INSERT INTO estilos (estilo_id, nombre_estilo) VALUES
(2, 'Abstracto'),
(4, 'Expresionismo'),
(1, 'Impresionismo'),
(7, 'Minimalismo'),
(6, 'Pop Art'),
(3, 'Realismo'),
(5, 'Surrealismo');

INSERT INTO marco (id_marco, color_marco, nombre_marco, precio_marco, public_id_marco, url_marco) VALUES
(1, 'Dorado', 'Marco Dorado Clasico', 2500.00, 'gallery/marcos/sbytlzui2reifd6swrbs', 'https://res.cloudinary.com/gcnb6tfw/image/upload/v1792462835/gallery/marcos/sbytlzui2reifd6swrbs.png'),
(2, 'Negro', 'Marco Negro Simple', 1500.00, 'gallery/marcos/nh23bfwpvucmgyppc0og', 'https://res.cloudinary.com/gcnb6tfw/image/upload/v1792462838/gallery/marcos/nh23bfwpvucmgyppc0og.png'),
(3, 'Blanco', 'Marco Blanco Galeria', 1800.00, 'gallery/marcos/myfbfczdjso26payajzx', 'https://res.cloudinary.com/gcnb6tfw/image/upload/v1792365258/gallery/marcos/myfbfczdjso26payajzx.png'),
(4, 'Marron', 'Marco Madera Nogal', 2200.00, 'gallery/marcos/tpqkujbshtrzqtopib6j', 'https://res.cloudinary.com/gcnb6tfw/image/upload/v1792462840/gallery/marcos/tpqkujbshtrzqtopib6j.png'),
(5, 'Plata', 'Marco Plata', 2000.00, 'gallery/marcos/og3ezcgqnvnfg7hhie0w', 'https://res.cloudinary.com/gcnb6tfw/image/upload/v1792365259/gallery/marcos/og3ezcgqnvnfg7hhie0w.png');

INSERT INTO tamanio_lienzo (id_tamanio, ancho_lienzo, largo_lienzo, nombre_tamanio) VALUES
(1, 21, 29.7, 'A4'),
(2, 29.7, 42, 'A3'),
(3, 42, 59.4, 'A2'),
(4, 50, 70, '50 x 70 cm'),
(5, 100, 150, 'Mural');

INSERT INTO usuario (usuario_id, apellido_persona, contrasenia_usuario, email_usuario, fecha_creacion, nombre_persona, nombre_usuario, rol_usuario, telefono_usuario) VALUES
(1, 'Gallery', '$2a$10$o3CLwyWMUG3RTGpe1YVjiu4wQyADSQZDH5kUy9mzXfQvbq8rROnLe', 'admin@gallery.com', '2026-10-17 20:45:57.506000', 'Admin', 'admindemo', 'ADMIN', '111'),
(2, 'Bosch', '$2a$10$DE/GsVChK254QhRirctvPOsjCGJozFEtXTzaKI.oHiMla0oKfJUTO', 'artista1@gallery.com', '2026-10-17 20:46:03.748000', 'Ana', 'artista1demo', 'ARTISTA_CLIENTE', '111'),
(3, 'Fernandez', '$2a$10$DE/GsVChK254QhRirctvPOsjCGJozFEtXTzaKI.oHiMla0oKfJUTO', 'cliente1@gallery.com', '2026-10-17 21:00:31.977000', 'Lucia', 'cliente1demo', 'CLIENTE', '111'),
(4, 'Gomez', '$2a$10$DE/GsVChK254QhRirctvPOsjCGJozFEtXTzaKI.oHiMla0oKfJUTO', 'cliente2@gallery.com', '2026-10-17 21:00:31.977000', 'Martin', 'cliente2demo', 'CLIENTE', '111'),
(5, 'Vega', '$2a$10$DE/GsVChK254QhRirctvPOsjCGJozFEtXTzaKI.oHiMla0oKfJUTO', 'artista2@gallery.com', '2026-10-17 21:00:31.977000', 'Bruno', 'artista2demo', 'ARTISTA_CLIENTE', '111'),
(6, 'Paz', '$2a$10$DE/GsVChK254QhRirctvPOsjCGJozFEtXTzaKI.oHiMla0oKfJUTO', 'cliente3@gallery.com', '2026-10-18 20:14:16.967000', 'Sofia', 'cliente3', 'CLIENTE', '1115616268'),
(7, 'Ruiz', '$2a$10$DE/GsVChK254QhRirctvPOsjCGJozFEtXTzaKI.oHiMla0oKfJUTO', 'artista5@gallery.com', '2026-10-18 20:14:16.976000', 'Elena', 'artista5', 'ARTISTA_CLIENTE', '1115790486'),
(8, 'Villaverde', '$2a$10$DE/GsVChK254QhRirctvPOsjCGJozFEtXTzaKI.oHiMla0oKfJUTO', 'artista4@gallery.com', '2026-10-18 20:14:16.978000', 'Pilar', 'artista4', 'ARTISTA_CLIENTE', '1115782567'),
(9, 'Rey', '$2a$10$DE/GsVChK254QhRirctvPOsjCGJozFEtXTzaKI.oHiMla0oKfJUTO', 'cliente4@gallery.com', '2026-10-18 20:14:16.978000', 'Tomas', 'cliente4', 'CLIENTE', '1115624187'),
(10, 'Mendez', '$2a$10$DE/GsVChK254QhRirctvPOsjCGJozFEtXTzaKI.oHiMla0oKfJUTO', 'artista3@gallery.com', '2026-10-18 20:14:16.984000', 'Carla', 'artista3', 'ARTISTA_CLIENTE', '1115774648'),
(11, 'Castro', '$2a$10$DE/GsVChK254QhRirctvPOsjCGJozFEtXTzaKI.oHiMla0oKfJUTO', 'cliente6@gallery.com', '2026-10-18 20:14:17.169000', 'Julian', 'cliente6', 'CLIENTE', '1115640025'),
(12, 'Silva', '$2a$10$DE/GsVChK254QhRirctvPOsjCGJozFEtXTzaKI.oHiMla0oKfJUTO', 'cliente8@gallery.com', '2026-10-18 20:14:17.176000', 'Nicolas', 'cliente8', 'CLIENTE', '1115655863'),
(13, 'Diaz', '$2a$10$DE/GsVChK254QhRirctvPOsjCGJozFEtXTzaKI.oHiMla0oKfJUTO', 'cliente5@gallery.com', '2026-10-18 20:14:17.187000', 'Valentina', 'cliente5', 'CLIENTE', '1115632106'),
(14, 'Lopez', '$2a$10$DE/GsVChK254QhRirctvPOsjCGJozFEtXTzaKI.oHiMla0oKfJUTO', 'cliente7@gallery.com', '2026-10-18 20:14:17.192000', 'Camila', 'cliente7', 'CLIENTE', '1115647944');

INSERT INTO artista (artista_id, acepta_encargos, nombre_artistico, usuario_id) VALUES
(1, TRUE, 'Ana Bosch', 2),
(2, FALSE, 'Bruno Vega', 5),
(3, TRUE, 'Carla Mendez', 10),
(4, TRUE, 'Pilar Villaverde', 8),
(5, TRUE, 'Elena Ruiz', 7);

INSERT INTO carrito (carrito_id, direccion_cliente, usuario_id) VALUES
(1, NULL, 1),
(2, NULL, 2),
(3, NULL, 5),
(4, 'Av. Siempre Viva 742', 3),
(5, 'Calle Falsa 123', 4),
(6, NULL, 8),
(7, NULL, 9),
(8, NULL, 7),
(9, 'Av. Libertador 2450', 6),
(10, NULL, 10),
(11, 'San Martin 1500', 11),
(12, 'Belgrano 321', 12),
(13, 'Mitre 88', 13),
(14, NULL, 14);

INSERT INTO compra (compra_id, fecha_compra, total_compra, usuario_id, costo_envio, direccion_entrega, tipo_entrega) VALUES
(1, '2026-10-18 20:14:38.174414', 21000.00, 3, 1500.00, 'Av. Siempre Viva 742', 'ENVIO_DOMICILIO'),
(2, '2026-10-18 20:14:38.466115', 44700.00, 3, 0.00, 'Galería Grupo 11, Brandsen 805, CABA', 'RETIRO_LOCAL'),
(3, '2026-10-18 20:14:38.714625', 19300.00, 3, 1500.00, 'Av. Siempre Viva 742', 'ENVIO_DOMICILIO'),
(4, '2026-10-18 20:14:38.864454', 50500.00, 4, 0.00, 'Galería Grupo 11, Brandsen 805, CABA', 'RETIRO_LOCAL'),
(5, '2026-10-18 20:14:39.095175', 34360.00, 6, 1500.00, 'Av. Libertador 2450', 'ENVIO_DOMICILIO'),
(6, '2026-10-18 20:14:39.278667', 9800.00, 6, 0.00, 'Galería Grupo 11, Brandsen 805, CABA', 'RETIRO_LOCAL'),
(7, '2026-10-18 20:14:39.497879', 41300.00, 13, 1500.00, 'Mitre 88', 'ENVIO_DOMICILIO'),
(8, '2026-10-18 20:14:39.693612', 9700.00, 11, 0.00, 'Galería Grupo 11, Brandsen 805, CABA', 'RETIRO_LOCAL'),
(9, '2026-10-18 20:14:39.947756', 34400.00, 12, 1500.00, 'Belgrano 321', 'ENVIO_DOMICILIO'),
(10, '2026-10-18 20:14:40.118537', 25500.00, 12, 0.00, 'Galería Grupo 11, Brandsen 805, CABA', 'RETIRO_LOCAL'),
(11, '2026-10-18 20:14:40.265028', 12100.00, 3, 1500.00, 'Av. Siempre Viva 742', 'ENVIO_DOMICILIO'),
(12, '2026-10-18 20:14:40.505569', 39400.00, 4, 1500.00, 'Calle Falsa 123', 'ENVIO_DOMICILIO'),
(13, '2026-10-18 20:14:40.692626', 22050.00, 13, 0.00, 'Galería Grupo 11, Brandsen 805, CABA', 'RETIRO_LOCAL'),
(14, '2026-10-18 20:14:42.779188', 22000.00, 6, NULL, NULL, NULL),
(15, '2026-10-18 20:14:43.055999', 15000.00, 13, NULL, NULL, NULL);

INSERT INTO factura (factura_id, detalle_factura, fecha_creacion_factura, precio_total_factura, artista_id, compra_id) VALUES
(1, NULL, '2026-10-18 20:14:38.185434', 19500.00, 1, 1),
(2, NULL, '2026-10-18 20:14:38.472110', 26500.00, 1, 2),
(3, NULL, '2026-10-18 20:14:38.487131', 18200.00, 3, 2),
(4, NULL, '2026-10-18 20:14:38.718628', 7800.00, 2, 3),
(5, NULL, '2026-10-18 20:14:38.731640', 10000.00, 1, 3),
(6, NULL, '2026-10-18 20:14:38.867459', 50500.00, 1, 4),
(7, NULL, '2026-10-18 20:14:39.101167', 19360.00, 1, 5),
(8, NULL, '2026-10-18 20:14:39.114181', 13500.00, 4, 5),
(9, NULL, '2026-10-18 20:14:39.283666', 9800.00, 1, 6),
(10, NULL, '2026-10-18 20:14:39.501882', 9300.00, 1, 7),
(11, NULL, '2026-10-18 20:14:39.516874', 30500.00, 3, 7),
(12, NULL, '2026-10-18 20:14:39.697612', 9700.00, 1, 8),
(13, NULL, '2026-10-18 20:14:39.951783', 9400.00, 1, 9),
(14, NULL, '2026-10-18 20:14:39.968793', 23500.00, 4, 9),
(15, NULL, '2026-10-18 20:14:40.123426', 25500.00, 1, 10),
(16, NULL, '2026-10-18 20:14:40.271035', 10600.00, 1, 11),
(17, NULL, '2026-10-18 20:14:40.509571', 10400.00, 1, 12),
(18, NULL, '2026-10-18 20:14:40.528567', 27500.00, 2, 12),
(19, NULL, '2026-10-18 20:14:40.696627', 22050.00, 3, 13),
(20, 'Encargo #7: Caballo blanco en el campo', '2026-10-18 20:14:42.783185', 22000.00, 4, 14),
(21, 'Encargo #8: Paisaje de montaña en acuarela', '2026-10-18 20:14:43.060998', 15000.00, 4, 15);

INSERT INTO obra (id, descripcion_obra, en_venta, nombre_obra, artista_id, eliminada) VALUES
(1, 'Oleo sobre lienzo con espatula. Un ojo que se funde con un girasol: la mitad de la cara se vuelve flor.', TRUE, 'Ojo de girasol', 1, FALSE),
(2, 'Oleo con relieve. Una rosa armada con planos de color, como un vitral, sobre un fondo dorado.', TRUE, 'Rosa de vitral', 1, FALSE),
(3, 'Acrilico con espatula. Una ciudad rojiza que se refleja en el agua, con un sol rojo a la izquierda.', TRUE, 'Ciudad reflejada', 1, FALSE),
(4, 'Estudio a partir de Ojo de girasol: la pupila y las pestañas, trabajadas en detalle.', TRUE, 'Estudio de pupila', 1, FALSE),
(5, 'Los petalos inferiores del girasol, con la espatula marcada y los ocres quemados.', TRUE, 'Estudio de petalos dorados', 1, FALSE),
(6, 'El corazon del girasol sobre fondo negro, en una pincelada ancha y gestual.', TRUE, 'Girasol en sombra', 1, FALSE),
(7, 'Las hojas de la rosa de vitral como un estudio aparte: verdes planos separados por lineas negras.', TRUE, 'Estudio de hojas', 1, FALSE),
(8, 'Un recorte de la rosa: los rojos y los amarillos del vitral en primer plano.', TRUE, 'Estudio de vitral', 1, FALSE),
(9, 'La franja roja de Ciudad reflejada, aislada como una pieza vertical.', TRUE, 'Estudio de rojo urbano', 1, FALSE),
(10, 'La parte baja de la ciudad: los azules y los ocres del reflejo en el agua.', TRUE, 'Estudio de reflejo', 1, FALSE),
(11, 'El sol rojo sobre blanco y amarillo, reducido a lo esencial.', TRUE, 'Estudio de sol rojo', 1, FALSE),
(12, 'Acrilico sobre tela. Un rostro cortado por el encuadre, con la mirada como unico punto de calma.', TRUE, 'Mirada', 2, FALSE),
(13, 'Estudio previo de Mirada. Despublicada: solo la ve su artista, en Mis obras.', FALSE, 'Estudio de la mirada', 2, FALSE),
(14, 'Un boceto que el artista dio de baja. Ya esta eliminada: no se ve en ningun listado, pero queda en el historial de quien la compro.', TRUE, 'Boceto descartado', 2, TRUE),
(15, 'Tecnica mixta con hoja de oro. Un retrato armado con planos y telas, entre el cubismo y el collage.', TRUE, 'Retrato dorado', 3, FALSE),
(16, 'Acrilico en colores saturados. Un jaguar de manchas negras sobre rosas, azules y naranjas.', TRUE, 'Jaguar rosa', 3, FALSE),
(17, 'Todavia sin variantes (tamanos y precios): no aparece en el catalogo hasta que se carguen.', TRUE, 'Retrato en proceso', 3, FALSE),
(18, 'Tiene variantes pero todavia no tiene fotos: no aparece en el catalogo hasta que se suban.', TRUE, 'Borrador sin fotos', 3, FALSE),
(19, 'Oleo sobre lienzo. Un caballo pardo de frente, con la crin al viento y la mirada atenta.', TRUE, 'Caballo pardo', 4, FALSE);

INSERT INTO encargos (encargo_id, descripcion_encargo, estado_encargo, fecha_creacion_encargo, tipo_lienzo, tipo_pintura, artista_id, marco_id, tamanio_id, usuario_id, factura_id, precio_acordado) VALUES
(1, 'Retrato de mi perro en estilo realista', 'PENDIENTE', '2026-10-18 20:14:41.641727', 'LIENZO', 'OLEO', 1, 2, 2, 12, NULL, NULL),
(2, 'Vista de la costa al amanecer', 'PENDIENTE', '2026-10-18 20:14:41.812188', 'LIENZO', 'ACRILICO', 1, 1, 3, 12, NULL, 18000.00),
(3, 'Retrato familiar en tecnica mixta', 'APROBADO', '2026-10-18 20:14:42.060063', 'TELA', 'ACRILICO', 3, 4, 2, 3, NULL, 25000.00),
(4, 'Retrato familiar para regalo de cumpleaños', 'EN_PROCESO', '2026-10-18 20:14:42.304931', 'LIENZO', 'OLEO', 1, 2, 2, 4, NULL, 32000.00),
(5, 'Caballo blanco en el campo', 'TERMINADO', '2026-10-18 20:14:42.552809', 'LIENZO', 'OLEO', 4, 3, 2, 6, 20, 22000.00),
(6, 'Paisaje de montaña en acuarela', 'PAGADO', '2026-10-18 20:14:42.845101', 'PAPEL', 'ACUARELA', 4, 1, 1, 13, 21, 15000.00),
(7, 'Mural pequeño para la cocina', 'CANCELADO', '2026-10-18 20:14:43.145729', 'MADERA', 'GRAFITI', 5, 4, 2, 11, NULL, NULL),
(8, 'Ilustracion para la tapa de un libro', 'PENDIENTE', '2026-10-18 20:14:43.295857', 'PAPEL', 'ACUARELA', 5, 2, 1, 9, NULL, NULL),
(9, 'Paisaje de montaña en acuarela', 'PENDIENTE', '2026-10-18 20:14:43.350993', 'PAPEL', 'ACUARELA', 1, 1, 1, 3, NULL, 9500.00);

INSERT INTO estilo_obra (obra_id, estilo_id) VALUES
(3, 1),
(10, 1),
(2, 2),
(3, 2),
(7, 2),
(8, 2),
(9, 2),
(11, 2),
(15, 2),
(1, 3),
(4, 3),
(18, 3),
(19, 3),
(6, 4),
(12, 4),
(13, 4),
(14, 4),
(15, 4),
(17, 4),
(1, 5),
(5, 5),
(6, 5),
(16, 6);

INSERT INTO imagen (imagen_id, orden_imagen, obra_id, public_id_imagen, url_imagen) VALUES
(1, 1, 3, 'gallery/obras/lbwumc3b25u6h9exewh3', 'https://res.cloudinary.com/gcnb6tfw/image/upload/v1792365265/gallery/obras/lbwumc3b25u6h9exewh3.jpg'),
(2, 1, 1, 'gallery/obras/hdav4qvfrobhvaka3isc', 'https://res.cloudinary.com/gcnb6tfw/image/upload/v1792365265/gallery/obras/hdav4qvfrobhvaka3isc.jpg'),
(3, 1, 2, 'gallery/obras/qxcucfuokp11oz6cyjpg', 'https://res.cloudinary.com/gcnb6tfw/image/upload/v1792365265/gallery/obras/qxcucfuokp11oz6cyjpg.jpg'),
(4, 2, 2, 'gallery/obras/fvhmvo8nms0rj3yckd7q', 'https://res.cloudinary.com/gcnb6tfw/image/upload/v1792365267/gallery/obras/fvhmvo8nms0rj3yckd7q.jpg'),
(5, 2, 1, 'gallery/obras/sshmhjiylhdhkn7cgdoo', 'https://res.cloudinary.com/gcnb6tfw/image/upload/v1792365267/gallery/obras/sshmhjiylhdhkn7cgdoo.jpg'),
(6, 1, 4, 'gallery/obras/e3odzebyfotwakrtn5ss', 'https://res.cloudinary.com/gcnb6tfw/image/upload/v1792365267/gallery/obras/e3odzebyfotwakrtn5ss.jpg'),
(7, 1, 5, 'gallery/obras/xlclw2xuo3ykt8ckp7bt', 'https://res.cloudinary.com/gcnb6tfw/image/upload/v1792365268/gallery/obras/xlclw2xuo3ykt8ckp7bt.jpg'),
(8, 3, 1, 'gallery/obras/ltpcrhbrlotn0ns73jah', 'https://res.cloudinary.com/gcnb6tfw/image/upload/v1792365268/gallery/obras/ltpcrhbrlotn0ns73jah.jpg'),
(9, 1, 6, 'gallery/obras/fpavdjefxiekrjhl2vig', 'https://res.cloudinary.com/gcnb6tfw/image/upload/v1792365268/gallery/obras/fpavdjefxiekrjhl2vig.jpg'),
(10, 1, 9, 'gallery/obras/oie9mlfofgdrswp71ycn', 'https://res.cloudinary.com/gcnb6tfw/image/upload/v1792365270/gallery/obras/oie9mlfofgdrswp71ycn.jpg'),
(11, 1, 8, 'gallery/obras/ntjxepdsiooubynfgov0', 'https://res.cloudinary.com/gcnb6tfw/image/upload/v1792365270/gallery/obras/ntjxepdsiooubynfgov0.jpg'),
(12, 1, 7, 'gallery/obras/suez8nmrw8u36lzbfzmk', 'https://res.cloudinary.com/gcnb6tfw/image/upload/v1792365270/gallery/obras/suez8nmrw8u36lzbfzmk.jpg'),
(13, 1, 10, 'gallery/obras/vppep2auuenyhtorhf8b', 'https://res.cloudinary.com/gcnb6tfw/image/upload/v1792365271/gallery/obras/vppep2auuenyhtorhf8b.jpg'),
(14, 1, 11, 'gallery/obras/tg2nf2ry9khbg5vfuhcp', 'https://res.cloudinary.com/gcnb6tfw/image/upload/v1792365271/gallery/obras/tg2nf2ry9khbg5vfuhcp.jpg'),
(15, 1, 12, 'gallery/obras/x2bureukrn8xe9e0rnay', 'https://res.cloudinary.com/gcnb6tfw/image/upload/v1792365271/gallery/obras/x2bureukrn8xe9e0rnay.jpg'),
(16, 1, 13, 'gallery/obras/szpnthk70lmdaarv9vfy', 'https://res.cloudinary.com/gcnb6tfw/image/upload/v1792365272/gallery/obras/szpnthk70lmdaarv9vfy.jpg'),
(17, 1, 14, 'gallery/obras/ad4yila9o9pwh4gplzcm', 'https://res.cloudinary.com/gcnb6tfw/image/upload/v1792365273/gallery/obras/ad4yila9o9pwh4gplzcm.jpg'),
(18, 1, 15, 'gallery/obras/kafiikgj3qp29c8kqsmt', 'https://res.cloudinary.com/gcnb6tfw/image/upload/v1792365273/gallery/obras/kafiikgj3qp29c8kqsmt.jpg'),
(19, 1, 16, 'gallery/obras/ax5t0sfj3fpre6kkeoft', 'https://res.cloudinary.com/gcnb6tfw/image/upload/v1792365274/gallery/obras/ax5t0sfj3fpre6kkeoft.jpg'),
(20, 1, 17, 'gallery/obras/jnus4jystmntagjm65vo', 'https://res.cloudinary.com/gcnb6tfw/image/upload/v1792365274/gallery/obras/jnus4jystmntagjm65vo.jpg'),
(21, 2, 15, 'gallery/obras/kdybalosugvypapnm3cq', 'https://res.cloudinary.com/gcnb6tfw/image/upload/v1792365274/gallery/obras/kdybalosugvypapnm3cq.jpg'),
(22, 2, 16, 'gallery/obras/cefrjhab0hfne0rqtxqk', 'https://res.cloudinary.com/gcnb6tfw/image/upload/v1792365275/gallery/obras/cefrjhab0hfne0rqtxqk.jpg'),
(23, 1, 19, 'gallery/obras/oiido8otuo8ccgjhgvku', 'https://res.cloudinary.com/gcnb6tfw/image/upload/v1792365276/gallery/obras/oiido8otuo8ccgjhgvku.jpg'),
(24, 2, 19, 'gallery/obras/xqhcve49yfuvmkdwcf9l', 'https://res.cloudinary.com/gcnb6tfw/image/upload/v1792365277/gallery/obras/xqhcve49yfuvmkdwcf9l.jpg');

INSERT INTO variante (variante_id, descuento_hasta, porcentaje_descuento, precio_variante, stock_variante, obra_id, id_tamanio) VALUES
(1, NULL, NULL, 18000.00, 6, 1, 1),
(2, CURRENT_DATE + 59, 20, 30000.00, 4, 1, 2),
(3, NULL, NULL, 52000.00, 2, 1, 3),
(4, NULL, NULL, 14000.00, 8, 2, 1),
(5, NULL, NULL, 24000.00, 5, 2, 2),
(6, NULL, NULL, 45000.00, 3, 2, 4),
(7, NULL, NULL, 48000.00, 3, 3, 3),
(8, CURRENT_DATE + 29, 10, 42000.00, 4, 3, 4),
(9, NULL, NULL, 8500.00, 9, 4, 1),
(10, NULL, NULL, 14500.00, 5, 4, 2),
(11, NULL, NULL, 8000.00, 7, 5, 1),
(12, NULL, NULL, 8200.00, 10, 6, 1),
(13, NULL, NULL, 7800.00, 6, 7, 1),
(14, CURRENT_DATE + 14, 15, 8800.00, 8, 8, 1),
(15, NULL, NULL, 15000.00, 4, 8, 2),
(16, NULL, NULL, 7500.00, 9, 9, 1),
(17, NULL, NULL, 13000.00, 3, 9, 2),
(18, NULL, NULL, 7600.00, 7, 10, 1),
(19, NULL, NULL, 8100.00, 8, 11, 1),
(20, CURRENT_DATE + -11, 15, 26000.00, 3, 12, 2),
(21, NULL, NULL, 50000.00, 1, 12, 3),
(22, NULL, NULL, 9000.00, 5, 13, 1),
(23, NULL, NULL, 6000.00, 3, 14, 1),
(24, NULL, NULL, 28000.00, 4, 15, 2),
(25, NULL, NULL, 55000.00, 2, 15, 3),
(26, NULL, NULL, 16000.00, 5, 16, 1),
(27, CURRENT_DATE + 44, 25, 27000.00, 3, 16, 2),
(28, NULL, NULL, 5000.00, 2, 18, 1),
(29, NULL, NULL, 12000.00, 0, 19, 1),
(30, NULL, NULL, 21000.00, 1, 19, 2);

INSERT INTO item_carrito (item_id, cantidad, carrito_id, marco_id, variante_id) VALUES
(1, 2, 5, 3, 4),
(2, 1, 5, 2, 27),
(3, 1, 9, 3, 22),
(4, 1, 9, 2, 23),
(5, 1, 9, 1, 1),
(6, 1, 7, 4, 5),
(7, 1, 13, 2, 30),
(8, 1, 11, 4, 30),
(9, 1, 12, 2, 8),
(10, 2, 12, 3, 24);

INSERT INTO items_factura (item_factura_id, cantidad_items, descuento, total_item, factura_id, marco_id, variante_id) VALUES
(1, 1, 0.00, 19500.00, 1, 2, 1),
(2, 1, 0.00, 26500.00, 2, 1, 5),
(3, 1, 0.00, 18200.00, 3, 4, 26),
(4, 1, 0.00, 7800.00, 4, 3, 23),
(5, 1, 0.00, 10000.00, 5, 2, 9),
(6, 1, 0.00, 50500.00, 6, 1, 7),
(7, 2, 2640.00, 19360.00, 7, 4, 14),
(8, 1, 0.00, 13500.00, 8, 2, 29),
(9, 1, 0.00, 9800.00, 9, 3, 11),
(10, 1, 0.00, 9300.00, 10, 2, 13),
(11, 1, 0.00, 30500.00, 11, 1, 24),
(12, 1, 0.00, 9700.00, 12, 4, 16),
(13, 1, 0.00, 9400.00, 13, 3, 18),
(14, 1, 0.00, 23500.00, 14, 1, 30),
(15, 1, 6000.00, 25500.00, 15, 2, 2),
(16, 1, 0.00, 10600.00, 16, 1, 19),
(17, 1, 0.00, 10400.00, 17, 4, 12),
(18, 1, 0.00, 27500.00, 18, 2, 20),
(19, 1, 6750.00, 22050.00, 19, 3, 27);

INSERT INTO mensajes (mensaje_id, contenido_mensaje, usuario_emisor, encargo_id, fecha_creacion_mensaje) VALUES
(1, 'Hola Ana! Queria encargarte un retrato de mi perro. Tengo varias fotos.', 12, 1, '2026-10-18 20:14:41.710469'),
(2, 'Me encantaria algo con colores calidos.', 12, 2, '2026-10-18 20:14:41.870774'),
(3, 'Perfecto, te propongo $18.000 y lo tengo en tres semanas.', 2, 2, '2026-10-18 20:14:41.918802'),
(4, 'Hola Carla! Son cuatro personas, te mando las fotos por aca.', 3, 3, '2026-10-18 20:14:42.105058'),
(5, 'Genial, queda en $25.000. Empiezo cuando aceptes el precio.', 10, 3, '2026-10-18 20:14:42.144077'),
(6, 'Hola! Queria consultar el tiempo estimado de entrega.', 4, 4, '2026-10-18 20:14:42.342957'),
(7, 'Hola! Puedo tenerlo listo en 2 semanas.', 2, 4, '2026-10-18 20:14:42.378435'),
(8, 'Quiero un caballo blanco corriendo en un campo.', 6, 5, '2026-10-18 20:14:42.594610'),
(9, 'Listo, lo termine. Ya podes pagarlo desde el encargo.', 8, 5, '2026-10-18 20:14:42.631604'),
(10, 'Un paisaje de montaña con nieve, por favor.', 13, 6, '2026-10-18 20:14:42.880919'),
(11, 'Entregado! Gracias por tu compra.', 8, 6, '2026-10-18 20:14:42.916256'),
(12, 'Hola Elena, queria un mural chico para mi cocina.', 11, 7, '2026-10-18 20:14:43.181859'),
(13, 'Hola! Ahora no tengo lugar en mi agenda, lo siento.', 7, 7, '2026-10-18 20:14:43.212945');

-- Los ids van escritos a mano: cada secuencia sigue despues del ultimo.
DO $$
DECLARE c record;
BEGIN
  FOR c IN SELECT table_name, column_name FROM information_schema.columns
           WHERE table_schema = 'public' AND is_identity = 'YES' LOOP
    EXECUTE format('SELECT setval(pg_get_serial_sequence(%L, %L), COALESCE(MAX(%I), 0) + 1, false) FROM %I',
                   c.table_name, c.column_name, c.column_name, c.table_name);
  END LOOP;
END $$;
