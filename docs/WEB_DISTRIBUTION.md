# Distribución web — estado local

La web estática se desarrolla en `website/` y se compila con Vite a `website/dist/`. Está publicada en https://ancla-222e2.web.app. El proyecto sigue en Firebase Spark, sin cuenta de facturación; no iniciar una prueba de crédito ni cambiar a Blaze. La política está redactada en `website/privacy.html`; una revisión jurídica externa sigue fuera del alcance técnico de este proyecto.

## Descarga del APK sin facturación

Firebase Hosting en Spark bloquea cargas de archivos `.apk` para proyectos creados desde septiembre de 2023; este proyecto es posterior a esa fecha. Mantener el sitio en Firebase Spark y servir el APK desde una GitHub Release. La APK de lanzamiento 0.2.0 está firmada y verificada localmente; su asset debe llamarse `app-release.apk`. El enlace de la web usa la ruta estable de la última Release. Una Release también ofrece ZIP/TAR del código de la etiqueta. El repositorio Ancla es público y no tiene licencia definida; revisar ese snapshot público antes de crear cada Release. No usar Firebase Blaze para alojar el APK.

## Desarrollo y revisión local

- `npm ci`: instala las dependencias fijadas en `package-lock.json`.
- `npm run site:dev`: sirve el sitio localmente.
- `npm run site:build`: compila inicio y privacidad a `website/dist/`.
- `npm run site:preview`: previsualiza la compilación.

La web mantiene enlace para saltar al contenido, landmarks semánticos, labels asociados, textos alternativos, foco visible, diseño adaptable y movimiento reducido. Comprobar manualmente teclado, zoom, contraste y lector de pantalla en navegador real antes de publicar. `robots.txt` permite indexación.

La web enlaza directamente el asset de descarga, no el repositorio. La licencia del código y los derechos de uso del nombre, logotipo y contenidos siguen siendo decisiones separadas.

## Privacidad y feedback

El formulario se configura mediante `VITE_FEEDBACK_ENABLED=true` y credenciales públicas del cliente en `.env.local`, ignorado por Git; no se añaden secretos de servidor ni claves privadas al repositorio. La app web «Ancla web» está registrada.

El feedback recoge únicamente selecciones cerradas para tipo, sección y aspecto, consentimiento, confirmación de 14 años o más, versión del aviso y marcas de servidor. No hay texto libre ni campos identificativos. Muestra un ID como referencia tras el envío. Firebase/Google y reCAPTCHA Enterprise pueden procesar IP y datos técnicos. La política establece un máximo de 120 días, con revisión y borrado manual mensual al superar los 60 días; no hay borrado automático. Cumplir este plazo depende de realizar la tarea manual.

Estado de seguridad comprobado:

- Firestore `(default)` existe en `europe-southwest1` (Madrid). En consola, la app está en producción. Las reglas remotas actuales deniegan el acceso de clientes.
- El archivo local `firestore.rules` **no** es deny-all para siempre: si se despliega, permite crear documentos con enumeraciones cerradas, consentimiento/versiones/fechas dentro de los límites definidos y deniega lectura, actualización y borrado. Su despliegue abre escrituras públicas limitadas y requiere protección App Check efectiva.
- reCAPTCHA Enterprise Essentials tiene clave web registrada en App Check para `ancla-222e2.web.app` y `ancla-222e2.firebaseapp.com`; la app web figura registrada con Fraud Defense. Firestore muestra «No se aplica»: enforcement no activo. No hay métricas de solicitudes.
- La consola todavía muestra Firestore como «No se aplica» y sin métricas; las reglas locales no deben desplegarse ni el feedback activarse mientras no se pueda habilitar y verificar enforcement. La clave de sitio está únicamente en `.env.local` y no se imprime en documentación.

Condiciones previas para activar feedback:

1. Revisar con asesoría la base jurídica, proveedores, transferencias y deberes de información.
2. Confirmar que se podrá ejecutar la revisión mensual y borrado manual de feedback que supere los 60 días.
3. Confirmar reglas y proyecto; desplegar las reglas limitadas, verificar create permitido y lectura/edición/borrado denegados, y habilitar enforcement de App Check.
4. Verificar los límites de Firebase Spark antes de activar envíos; no cambiar a Blaze ni vincular facturación.

## Privacidad de la app Android

La app no tiene cuentas ni backend de perfiles. Los datos personales de Ancla se almacenan cifrados localmente. El directorio se consulta a Photon/OpenStreetMap solo tras acción explícita; se comparte la localidad o ubicación aproximada, radio, categorías e IP. Al abrir una ficha Google Maps recibe el nombre/dirección seleccionados. Ver [privacidad y seguridad](PRIVACY_AND_SECURITY.md) y la política web.

## Checklist de publicación web

1. Revisar textos, teléfonos/fuentes oficiales, privacidad de todos los proveedores y accesibilidad.
2. Confirmar el procedimiento manual de borrado y revisión periódica.
3. Desplegar y comprobar reglas limitadas y enforcement de App Check antes de activar el feedback.
4. Ejecutar `npm run site:build` y revisar el sitio resultante en móvil, tablet y escritorio.
5. La identidad y el correo de contacto están publicados en la política; valorar si el servicio debe añadir aviso legal con domicilio profesional por aplicación de la LSSI. No inventar ni publicar el domicilio privado sin decisión del responsable.
6. Confirmar HTTPS, cabeceras y enlaces tras cada despliegue. La política se mantiene actualizada con la implementación; no equivale a asesoramiento legal.

El botón de descarga enlaza al asset APK firmado de la última GitHub Release, nunca a un APK debug ni a Firebase Hosting. La web muestra versión y SHA-256 para comprobar el archivo.

No enlazar APK de depuración. Las cuotas gratuitas pueden limitar o detener servicios al alcanzarse; no se cambia a un plan de pago como parte de esta preparación.
