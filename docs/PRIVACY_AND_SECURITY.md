# Privacidad y seguridad

Estado local de desarrollo, 10 de diciembre de 2026. Pendiente de auditoría independiente y revisión legal.

## Datos de la app

El plan personal, preferencias, contactos de confianza, notas del refugio, diario, registros de ánimo y objetivos se guardan en un bloque local cifrado AES-GCM. La clave se mantiene en Android Keystore. Ancla no requiere cuenta y no dispone de backend de usuarios, analítica conductual, anuncios ni SDK de publicidad según el código auditado.

El usuario puede borrar el bloque y la clave local desde la sección de apoyo, con confirmación. Android puede tener sus propios mecanismos del sistema operativo; no afirmar borrado forense de copias o imágenes del dispositivo. El contenido seleccionado para compartir se entrega al selector nativo solo después de una acción del usuario. No se crean enlaces web del plan.

## Red y terceros

La búsqueda de centros y profesionales se realiza solo al tocar Buscar. Para una localidad, Photon recibe el texto introducido y consulta un punto aproximado; después recibe ese centro, el radio y las categorías solicitadas para buscar lugares cercanos. Para «Buscar cerca de mí», Android solicita ubicación aproximada y Photon recibe esas coordenadas, el radio y las categorías. Photon y los proveedores de Internet pueden ver la dirección IP del dispositivo. No se envían el plan, contactos, diario, ánimo ni otros datos personales guardados en Ancla; las búsquedas se mantienen solo en memoria de la app durante el proceso y los resultados se cachean temporalmente en memoria para evitar repetir consultas. Google Maps solo recibe el nombre/dirección del centro si la persona pulsa «Ver ficha en Google Maps».

El geocodificador y el buscador cercano usan el servicio público de Photon operado por Komoot y datos de OpenStreetMap. Son servicios externos sin garantía de disponibilidad; OpenStreetMap puede no tener todos los centros ni datos de contacto vigentes. La pantalla atribuye la fuente y advierte que Ancla no verifica las fichas. Para la búsqueda actual se envían consultas puntuales por acción, se limita la frecuencia local y se cachean los resultados durante seis horas. Si el directorio crece, habrá que migrar a una instancia o proveedor contratado con límites adecuados.

Los sitios de fuentes enlazados y la telefonía son servicios externos. La app no puede asegurar conectividad, disponibilidad de un proveedor, que una llamada se complete ni que un establecimiento esté abierto.

## Almacenamiento y errores

- `allowBackup=false` se mantiene en el manifiesto auditado.
- No guardar secretos, claves de firma o credenciales Firebase en el repositorio.
- Si falla la lectura/descifrado, no continuar guardando un bloque vacío sobre los datos existentes. Se permite reintentar o borrar explícitamente.
- La eliminación afecta al bloque cifrado de Ancla y a la clave en Keystore; no garantiza borrado de copias del sistema o del usuario.

## Proveedores y límites

La app usa Photon de forma explícita y puntual, con identificación del cliente, atribución, límite local de frecuencia y caché en memoria. Photon es un servicio público sin garantía de disponibilidad y pide un uso razonable; si el uso de Ancla aumenta, migrar a infraestructura propia o un proveedor con condiciones y capacidad acordes. Las cuotas gratuitas de Firebase pueden agotarse; no se activa facturación en este proyecto.

## Pendiente antes de una publicación

- Threat model y revisión independiente de código y dependencias.
- Pruebas de corrupción de datos, reinstalación, actualización y revocación de claves.
- Política pública de privacidad y contacto responsable revisados por asesoría.
- Verificar manifiesto, permisos efectivos, tráfico con inspección autorizada y ausencia de telemetría accidental.
- Revisar requisitos normativos por público, territorios y finalidad declarada.

## Referencias técnicas

- Android Keystore: https://developer.android.com/privacy-and-security/keystore
- Photon (servidor público y uso razonable): https://github.com/komoot/photon
- OpenStreetMap (atribución y licencia): https://www.openstreetmap.org/copyright
- Firebase Hosting: https://firebase.google.com/docs/hosting
- RGPD (texto oficial): https://eur-lex.europa.eu/eli/reg/2016/679/oj
