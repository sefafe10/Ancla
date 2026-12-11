# Distribución web — estado local

La web estática se desarrolla en `website/` y se compila con Vite a `website/dist/`. Está publicada en https://ancla-222e2.web.app. El proyecto sigue en Firebase Spark, sin cuenta de facturación; no iniciar una prueba de crédito ni cambiar a Blaze. El feedback continúa desactivado y el aviso de privacidad completo sigue marcado como borrador.

## Descarga del APK sin facturación

Firebase Hosting en Spark bloquea cargas de archivos `.apk` para proyectos creados desde septiembre de 2023; este proyecto es posterior a esa fecha. Mantener el sitio en Firebase Spark y servir el APK desde una GitHub Release. La APK de lanzamiento 0.2.0 está firmada y verificada localmente; su asset debe llamarse `app-release.apk`. El enlace de la web usa la ruta estable de la última Release. Una Release también ofrece ZIP/TAR del código de la etiqueta. El repositorio Ancla es público y no tiene licencia definida; revisar ese snapshot público antes de crear cada Release. No usar Firebase Blaze para alojar el APK.

## Desarrollo y revisión local

- `npm ci`: instala las dependencias fijadas en `package-lock.json`.
- `npm run site:dev`: sirve el sitio localmente.
- `npm run site:build`: compila inicio y privacidad a `website/dist/`.
- `npm run site:preview`: previsualiza la compilación.

La web mantiene enlace para saltar al contenido, landmarks semánticos, labels asociados, textos alternativos, foco visible, diseño adaptable y movimiento reducido. Comprobar manualmente teclado, zoom, contraste y lector de pantalla en navegador real antes de publicar. `robots.txt` desautoriza indexación mientras el sitio sea un borrador.

La web enlaza directamente el asset de descarga, no el repositorio. La licencia del código y los derechos de uso del nombre, logotipo y contenidos siguen siendo decisiones separadas.

## Privacidad y feedback

El formulario permanece desactivado por `VITE_FEEDBACK_ENABLED=false`; la compilación no debe pasar a activo solo porque existan credenciales Firebase. La app web «Ancla web» está registrada. Los valores cliente se guardan en `.env.local` ignorado por Git; no se añaden secretos de servidor ni claves privadas al repositorio.

La propuesta de feedback remite categoría, texto libre, consentimiento afirmativo, versión del aviso y marcas de servidor a Cloud Firestore. Muestra un ID de documento como referencia después del envío para atender solicitudes. Aunque no hay campos identificativos, el texto libre puede contener datos personales o de salud. La página desaconseja introducirlos, pero no los detecta ni los filtra. Firebase/Google y reCAPTCHA Enterprise pueden procesar IP y datos técnicos. La retención propuesta es de 90 días con revisión manual mensual y borrado en un máximo de 120 días; no hay borrado automático.

Estado de seguridad comprobado:

- Firestore `(default)` existe en `europe-southwest1` (Madrid). En consola, la app está en producción. Las reglas remotas actuales deniegan el acceso de clientes.
- El archivo local `firestore.rules` **no** es deny-all para siempre: si se despliega, permite crear documentos con categoría/texto/consentimiento/versiones/fechas dentro de los límites definidos y deniega lectura, actualización y borrado. Su despliegue abre escrituras públicas limitadas y requiere protección App Check efectiva.
- reCAPTCHA Enterprise Essentials tiene clave web registrada en App Check para `ancla-222e2.web.app` y `ancla-222e2.firebaseapp.com`; la app web figura registrada con Fraud Defense. Firestore muestra «No se aplica»: enforcement no activo. No hay métricas de solicitudes.
- No se han desplegado reglas, activado feedback ni enviado comentarios. La clave de sitio está únicamente en `.env.local` y no se imprime en documentación.

Condiciones previas para activar feedback:

1. Revisar la propuesta de base jurídica, proveedores y transferencias con asesoría adecuada.
2. Confirmar que se podrá ejecutar la revisión mensual y borrado manual de comentarios vencidos y sensibles.
3. Confirmar reglas y proyecto; desplegar las reglas limitadas, verificar create permitido y lectura/edición/borrado denegados, y habilitar enforcement de App Check.
4. Verificar los límites de Firebase Spark antes de activar envíos; no cambiar a Blaze ni vincular facturación.

## Privacidad de la app Android

La app no tiene cuentas ni backend de perfiles. Los datos personales de Ancla se almacenan cifrados localmente. El directorio se consulta a Photon/OpenStreetMap solo tras acción explícita; se comparte la localidad o ubicación aproximada, radio, categorías e IP. Al abrir una ficha Google Maps recibe el nombre/dirección seleccionados. Ver [privacidad y seguridad](PRIVACY_AND_SECURITY.md) y el aviso web en borrador.

## Checklist de publicación web

1. Completar los campos `[PENDIENTE: ...]` de `website/privacy.html` con información aportada por Sergio, sin publicar marcadores.
2. Revisar textos, teléfonos/fuentes oficiales, privacidad de todos los proveedores y accesibilidad.
3. Mantener el feedback desactivado hasta cumplir las condiciones anteriores.
4. Ejecutar `npm run site:build` y revisar el sitio resultante en móvil, tablet y escritorio.
5. El sitio informativo ya está publicado con autorización expresa. La página de privacidad sigue identificada como borrador y no debe presentarse como aviso definitivo.
6. Confirmar HTTPS, cabeceras y enlaces tras cada despliegue; no activar feedback ni publicar información legal incompleta como definitiva.

El botón de descarga enlaza al asset APK firmado de la última GitHub Release, nunca a un APK debug ni a Firebase Hosting. La web muestra versión y SHA-256 para comprobar el archivo.

No enlazar APK de depuración. Las cuotas gratuitas pueden limitar o detener servicios al alcanzarse; no se cambia a un plan de pago como parte de esta preparación.
