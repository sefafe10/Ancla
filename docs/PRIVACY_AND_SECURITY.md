# Privacidad y seguridad

Estado revisado, 11 de diciembre de 2026. La política pública está en `website/privacy.html`; describe el comportamiento observado y debe revisarse cuando cambien la app, la web o sus proveedores. Este documento técnico no sustituye una revisión jurídica.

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

La app usa Photon de forma explícita y puntual, con identificación del cliente, atribución, límite local de frecuencia y caché en memoria. Photon es un servicio público sin garantía de disponibilidad y pide un uso razonable; si el uso de Ancla aumenta, migrar a infraestructura propia o un proveedor con condiciones y capacidad acordes.

## Web, feedback y Firebase

La web está publicada en `https://ancla-222e2.web.app`; el proyecto permanece en Spark y no tiene facturación vinculada. La configuración web local está en `.env.local`, ignorado por Git; no copiarlo ni exponer sus valores en documentación o capturas.

El formulario web recoge solo tres selecciones cerradas (tipo, sección y aspecto), una casilla de consentimiento afirmativo, la confirmación de edad mínima, la versión del aviso y marcas de tiempo. No permite texto libre ni pide identidad. Tras un envío correcto muestra el ID del documento como referencia. Firebase/Google y reCAPTCHA Enterprise pueden procesar IP y datos técnicos. El plazo publicado es un máximo de 120 días, con revisión y borrado manual mensual al superar 60 días para dejar margen. No hay borrado automático configurado; cumplir el plazo requiere efectuar esa tarea manualmente.

Firestore remoto tiene reglas de producción que actualmente deniegan accesos de clientes. Las reglas locales `firestore.rules`, si se despliegan, solo permitirían crear feedback con selecciones cerradas, consentimiento/versiones/fechas esperadas; deniegan lectura, actualización y borrado desde cliente. App Check registra la app web con reCAPTCHA Enterprise/Fraud Defense, pero enforcement de Firestore no está activo y el panel aún muestra que no hay métricas. Por tanto, las reglas no deben desplegarse como escritura pública ni el formulario debe activarse hasta habilitar y verificar enforcement de App Check. El envío no tiene autenticación de usuario ni revisión automática; el diseño de opciones cerradas evita almacenar narraciones personales.

No se han enviado datos de prueba. Feedback se concibe como opinión voluntaria sobre experiencia de uso, no como prueba de seguridad o eficacia clínica.

## Pendiente antes de una publicación

- Threat model y revisión independiente de código y dependencias.
- Pruebas de corrupción de datos, reinstalación, actualización y revocación de claves.
- Revisar con asesoría la base jurídica, proveedores, transferencias y deberes de información antes de presentar la política como asesoramiento legal definitivo.
- Verificar manifiesto, permisos efectivos, tráfico con inspección autorizada y ausencia de telemetría accidental.
- Revisar requisitos normativos por público, territorios y finalidad declarada.
- El responsable y contacto publicados son los datos indicados por el titular. La política no publica domicilio postal; comprobar si el servicio concreto queda sujeto a los deberes de información de la LSSI y completar el aviso legal con un domicilio profesional si corresponde, sin exponer una dirección privada sin decidirlo.
- Confirmar que se podrá ejecutar la revisión mensual y borrado manual, y vigilar límites del plan Spark; no existe borrado automático.
- Decidir licencia del código y estrategia de GitHub, separadas de los derechos del nombre, logotipo y contenidos.
- Antes de activar feedback, desplegar y verificar las reglas limitadas y el enforcement de App Check; no activar si la consola no permite confirmar la protección.

## Referencias técnicas

- Android Keystore: https://developer.android.com/privacy-and-security/keystore
- Photon (servidor público y uso razonable): https://github.com/komoot/photon
- OpenStreetMap (atribución y licencia): https://www.openstreetmap.org/copyright
- Firebase Hosting: https://firebase.google.com/docs/hosting
- RGPD (texto oficial): https://eur-lex.europa.eu/eli/reg/2016/679/oj
