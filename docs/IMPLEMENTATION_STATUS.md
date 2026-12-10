# Estado de implementación de Ancla

Revisión local: 10 de diciembre de 2026. Describe el repositorio de trabajo; no certifica que esté listo para producción.

## Funciones y datos observados

- Android nativo en Kotlin/Jetpack Compose; un módulo `app`, SDK 36 y JDK 17.
- Ayuda: «Ayuda ahora» accesible antes de ejercicios; abre `ACTION_DIAL`, no llama directamente. Sin país/número configurado no inventa teléfonos. El flujo informa que no monitoriza ni avisa a otras personas.
- Autocuidado: plan personal, ánimo, evolución, diario, contactos, respiración, grounding, relajación, atención plena, pequeños pasos, notas/refugio y recursos educativos. Los ejercicios son opcionales; no cuentan con revisión clínica formal para esta versión. No presentar comentarios de uso como validación clínica.
- Almacenamiento: datos locales en un bloque AES-GCM con clave de Android Keystore. `allowBackup=false`; el borrado local elimina ese bloque y la clave de la app, pero no promete borrado forense de copias del sistema/usuario.
- No se requieren cuentas; no hay backend de perfiles. No se declaran permisos directos de llamadas, SMS, libreta de contactos ni ubicación en segundo plano.
- Directorio: búsqueda manual a Photon/Komoot con OpenStreetMap; transmite localidad o ubicación aproximada, radio, categorías e IP. Caché temporal en memoria. Fichas abiertas por acción del usuario en Google Maps; los datos pueden estar incompletos o desactualizados.
- Ayuda se apoya en líneas de España, México y Colombia; alcance y vigencia deben revisarse por territorio antes de publicar.

## Web y servicios conectados

- `website/` es una web estática con inicio, aviso de privacidad en borrador y formulario de comentarios.
- Firebase project `ancla-222e2` y Hosting están provisionados; el contenido web no está desplegado. Plan Spark, sin facturación.
- Firebase Web App está registrada; Firestore `(default)` en `europe-southwest1` (Madrid). Reglas remotas actuales en producción deniegan el acceso cliente.
- `firestore.rules` local permitiría crear comentarios públicos limitados si se despliega; niega lectura/actualización/borrado. No se desplegó. App Check web está registrado con reCAPTCHA Enterprise/Fraud Defense; enforcement de Firestore no está activo y no hay métricas.
- Feedback sigue desactivado (`VITE_FEEDBACK_ENABLED=false`, local). No se enviaron comentarios de prueba. Retención, proceso de borrado y responsable de recepción siguen sin definirse.
- `.env.local` contiene solo configuración local y está ignorado por Git. No incluirlo en commits, logs ni capturas.
- El sitio no enlaza el repositorio. GitHub confirmó en consulta de solo lectura el 10/12/2026 que `sefafe10/Ancla` es público y su raíz no contiene archivo de licencia. No se modificó GitHub. La licencia del código y la estrategia de acceso siguen sin decidir; derechos de marca/contenidos son independientes.
- Riesgo del repositorio: cualquiera puede consultar y clonar el código publicado, pero no hay una licencia que conceda permisos de reutilización. No se encontró un `local.properties`, `.env.local`, almacén de claves o carpeta `build/` versionada; esta comprobación no sustituye un escaneo histórico de secretos.
- No se ha creado ni usado clave de release. No hay APK de producción firmado/verificado; el APK debug es solo para prueba local.

## Comprobaciones locales de esta revisión

- `./gradlew.bat testDebugUnitTest lintDebug assembleDebug`: terminó con `BUILD SUCCESSFUL` el 10/12/2026. Los resultados JUnit existentes contienen 5 pruebas, 0 fallos y 0 errores. Lint completó.
- Preparación local adicional: `./gradlew.bat testDebugUnitTest lintRelease assembleRelease` terminó con `BUILD SUCCESSFUL` el 10/12/2026. Generó `app/build/outputs/apk/release/app-release-unsigned.apk` (32.061.245 bytes, `versionName 0.2.0`, `versionCode 2`); sigue sin firmar y está excluido de Git. No se creó ni usó keystore.
- `npm run site:build`: `vite build` correcto el 10/12/2026; generó inicio y borrador de privacidad en `website/dist/` (artefacto ignorado localmente).
- Comprobación estática de enlaces de sección en `website/index.html`: todos apuntan a IDs existentes. Búsqueda de enlaces al repositorio/código fuente en `website/`: no quedan enlaces públicos.
- Revisión manual de los textos/código de ayuda, formulario, App Check, reglas locales, almacenamiento/manifiesto, enlaces del repositorio y navegación/accesibilidad CSS.
- No se ejecutó emulador ni Android real durante esta auditoría. Verificaciones previas en emuladores están en el historial del proyecto, pero no sustituyen pruebas actuales en teléfono, TalkBack ni las pruebas humanas.
- Sin despliegue, publicación, llamada, envío de feedback, cambio de claves, firma release ni cambio de facturación.

## Pendientes priorizados

| Prioridad | Área | Pendiente y quién puede resolverlo |
|---|---|---|
| P0 | Privacidad web | Sergio proporciona responsable y canales reales; con asesoría se completan finalidades/base aplicable, derechos, conservación, proceso de borrado, proveedores y fecha. No publicar los marcadores actuales. |
| P0 | GitHub/licencia | Sergio decide licencia del código y estrategia de visibilidad/acceso; resolver aparte los derechos de nombre, logotipo y contenidos. No cambiar la configuración remota sin autorización. |
| P0 | Ayuda urgente | Comprobar teléfonos, cobertura, horarios y enlaces oficiales vigentes en cada territorio justo antes de distribución. Colombia 106/123 requiere especial atención a cobertura territorial. |
| P0 | Android/accesibilidad | Probar en dispositivos reales: TalkBack, tamaño grande, navegación, modo avión, sin telefonía, instalación limpia, actualización conservando datos ficticios, recuperación y borrado. |
| P0 | Web/accesibilidad | Verificar manualmente teclado, lector de pantalla, zoom, contraste, móvil/tablet/escritorio y enlaces con navegador/dispositivo real. |
| P0 | Legal/propósito | Revisión legal/regulatoria y definición de público/territorios. No declarar diagnóstico, tratamiento, prevención, aprobación ni eficacia. |
| P1 | Publicar web | Completar privacidad, decidir contacto/dominio y publicación, aprobar revisión visual; despliegue separado y todavía no autorizado. |
| P1 | Feedback | Sergio decide si quiere recepción pública; definir responsable y retención; desplegar y probar reglas de Firestore, activar/revisar App Check y valorar el riesgo de texto libre; mantener apagado mientras tanto. |
| P1 | App descargable | Sergio decide canal; crear/custodiar clave de release fuera del repo; generar y verificar build, firma, hash, instalación/actualización y enlace. Nada de esto se ha hecho. |
| P2 | Clínicas | Definir propósito, servicios, datos, responsabilidades, afirmaciones, modelo comercial y derechos antes de cualquier oferta o contacto. |

## Límites

Ancla es una app gratuita de apoyo personal/autocuidado. No monitoriza ni solicita ayuda por la persona; no sustituye profesionales o emergencias. Los contenidos no están validados clínicamente. No se ofrecen anuncios, suscripciones ni pagos dentro de la app. Las opiniones de usuario son feedback de experiencia, no validación clínica.
