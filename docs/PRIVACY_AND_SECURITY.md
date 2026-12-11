# Privacidad y seguridad

Estado local de desarrollo, 10 de diciembre de 2026. Pendiente de auditoría independiente y revisión legal. El borrador de aviso público está en `website/privacy.html` y contiene marcadores que deben completarse antes de publicarlo.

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

El formulario web está desactivado (`VITE_FEEDBACK_ENABLED=false`). La propuesta preparada envía categoría, texto, consentimiento afirmativo, versión del aviso y marcas de tiempo a Firestore; no solicita identidad. Tras un envío, muestra un ID de documento como referencia para solicitudes. El campo libre todavía puede contener datos personales o de salud; la interfaz lo desaconseja, pero no los detecta ni filtra. Firebase/Google y reCAPTCHA Enterprise pueden procesar IP y datos técnicos. La retención propuesta es de 90 días con revisión manual mensual, lo que supone eliminar cada registro antes de que cumpla 120 días. No hay borrado automático configurado.

Firestore remoto tiene reglas de producción que actualmente deniegan accesos de clientes. Las reglas locales `firestore.rules`, si se despliegan, solo permitirían crear feedback con consentimiento/versiones y límites esperados; deniegan lectura, actualización y borrado desde cliente. App Check registra la app web con reCAPTCHA Enterprise/Fraud Defense, pero enforcement de Firestore no está activo y no hay métricas. El borrador ahora propone consentimiento (RGPD 6.1.a) y conservación limitada, pero esos criterios no están activos ni tienen revisión jurídica. No desplegar las reglas ni habilitar el formulario hasta revisar los proveedores y el aviso, asegurar que se puede cumplir el borrado manual, probar reglas y activar/verificar enforcement de App Check. El envío no tiene autenticación de usuario ni revisión automática del texto.

No se han enviado datos de prueba. Feedback se concibe como opinión voluntaria sobre experiencia de uso, no como prueba de seguridad o eficacia clínica.

## Pendiente antes de una publicación

- Threat model y revisión independiente de código y dependencias.
- Pruebas de corrupción de datos, reinstalación, actualización y revocación de claves.
- Política pública de privacidad, base jurídica propuesta, proveedores y contacto responsable revisados antes de activar feedback.
- Verificar manifiesto, permisos efectivos, tráfico con inspección autorizada y ausencia de telemetría accidental.
- Revisar requisitos normativos por público, territorios y finalidad declarada.
- La identidad/contacto y finalidad propuestos están en `website/privacy.html`; revisar con asesoría la base jurídica, la información de proveedores y el procedimiento real de borrado antes de activarlo.
- Decidir licencia del código y estrategia de GitHub, separadas de los derechos del nombre, logotipo y contenidos.
- Antes de activar feedback, verificar que se podrá ejecutar la retención propuesta, revisar proveedores/regiones y desplegar y verificar reglas y enforcement de App Check.

## Referencias técnicas

- Android Keystore: https://developer.android.com/privacy-and-security/keystore
- Photon (servidor público y uso razonable): https://github.com/komoot/photon
- OpenStreetMap (atribución y licencia): https://www.openstreetmap.org/copyright
- Firebase Hosting: https://firebase.google.com/docs/hosting
- RGPD (texto oficial): https://eur-lex.europa.eu/eli/reg/2016/679/oj
