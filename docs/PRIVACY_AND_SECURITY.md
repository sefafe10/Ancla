# Privacidad y seguridad

Estado local de desarrollo, 8 de diciembre de 2026. Pendiente de auditoría independiente y revisión legal.

## Datos de la app

El plan personal, preferencias, contactos de confianza, notas del refugio, diario, registros de ánimo y objetivos se guardan en un bloque local cifrado AES-GCM. La clave se mantiene en Android Keystore. Ancla no requiere cuenta y no dispone de backend de usuarios, analítica conductual, anuncios ni SDK de publicidad según el código auditado.

El usuario puede borrar el bloque y la clave local desde la sección de apoyo, con confirmación. Android puede tener sus propios mecanismos del sistema operativo; no afirmar borrado forense de copias o imágenes del dispositivo. El contenido seleccionado para compartir se entrega al selector nativo solo después de una acción del usuario. No se crean enlaces web del plan.

## Red y terceros

La app requiere Internet para enlaces externos y recursos web. La búsqueda automatizada contra Nominatim, Photon y Overpass está pausada. Al pulsar una búsqueda externa se abre Google Maps con la consulta explícita; Google recibe esa consulta según sus propias condiciones y políticas. La ubicación del dispositivo no se solicita para esta ruta.

Los sitios de fuentes enlazados y la telefonía son servicios externos. La app no puede asegurar conectividad, disponibilidad de un proveedor, que una llamada se complete ni que un establecimiento esté abierto.

## Almacenamiento y errores

- `allowBackup=false` se mantiene en el manifiesto auditado.
- No guardar secretos, claves de firma o credenciales Firebase en el repositorio.
- Si falla la lectura/descifrado, no continuar guardando un bloque vacío sobre los datos existentes. Se permite reintentar o borrar explícitamente.
- La eliminación afecta al bloque cifrado de Ancla y a la clave en Keystore; no garantiza borrado de copias del sistema o del usuario.

## Proveedores y límites

Antes de reactivar directorios externos, evaluar términos vigentes, frecuencia y uso agregado de la app, identificación del cliente, atribución, caché, privacidad, SLA, transferencia internacional y mecanismo para cambiar proveedor sin actualización. Las cuotas gratuitas de Firebase pueden agotarse; no se activa facturación en este proyecto.

## Pendiente antes de una publicación

- Threat model y revisión independiente de código y dependencias.
- Pruebas de corrupción de datos, reinstalación, actualización y revocación de claves.
- Política pública de privacidad y contacto responsable revisados por asesoría.
- Verificar manifiesto, permisos efectivos, tráfico con inspección autorizada y ausencia de telemetría accidental.
- Revisar requisitos normativos por público, territorios y finalidad declarada.

## Referencias técnicas

- Android Keystore: https://developer.android.com/privacy-and-security/keystore
- Nominatim: https://operations.osmfoundation.org/policies/nominatim/
- Firebase Hosting: https://firebase.google.com/docs/hosting
- RGPD (texto oficial): https://eur-lex.europa.eu/eli/reg/2016/679/oj
