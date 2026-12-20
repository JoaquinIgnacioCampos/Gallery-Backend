# 7. Images in external storage

Status: accepted

## Context
Storing image bytes in the database makes it large and slow, and free hosting tiers have small disks.

## Decision
Photos live in Cloudinary. The database stores only the URL and the `public_id` needed to delete the file. Uploads are
checked by their first bytes (JPG, PNG, GIF, WEBP), not by the declared content type.

## Consequences
- Replacing or deleting a photo removes the old file only after the database transaction commits. If the transaction
  rolls back, a file uploaded in it is deleted instead. In the worst case an orphan file remains, which is harmless.
- The API starts without Cloudinary credentials and fails with a clear message only when someone uploads a photo.
