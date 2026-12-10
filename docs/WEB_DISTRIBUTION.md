# Distribución web — estado local

La web estática se desarrolla en `website/` y se compila con Vite a `website/dist/`. Firebase Hosting para `ancla-222e2` está aprovisionado, pero no se ha desplegado contenido y la sesión de Firebase CLI necesita reautenticación. El proyecto sigue en Spark y sin cuenta de facturación. No iniciar una prueba de crédito ni cambiar a Blaze. El feedback continúa desactivado y el aviso de privacidad completo sigue marcado como borrador.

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

El formulario permanece desactivado por `VITE_FEEDBACK_ENABLED=false`; no habilitarlo en esta preparación. La compilación no debe pasar a activo solo porque existan credenciales Firebase. La app web «Ancla web» está registrada. Los valores cliente se guardan en `.env.local` ignorado por Git; no se añaden secretos de servidor ni claves privadas al repositorio.

Si en el futuro se habilita el envío, el código remite categoría, texto libre y marca temporal de servidor a Cloud Firestore. Aunque no hay campos identificativos, el texto libre puede contener datos personales o de salud. La página desaconseja introducirlos, pero no los detecta ni los filtra. Firebase/Google y reCAPTCHA Enterprise pueden procesar IP y datos técnicos. La política de conservación no se ha decidido.

Estado de seguridad comprobado:

- Firestore `(default)` existe en `europe-southwest1` (Madrid). En consola, la app está en producción. Las reglas remotas actuales deniegan el acceso de clientes.
- El archivo local `firestore.rules` **no** es deny-all para siempre: si se despliega, permite crear documentos de feedback con categoría/texto/fecha de servidor dentro de los límites definidos y deniega lectura, actualización y borrado. Por tanto, su despliegue abre escrituras públicas limitadas y debe ser una decisión explícita, después de resolver privacidad y retención.
- reCAPTCHA Enterprise Essentials tiene clave web registrada en App Check para `ancla-222e2.web.app` y `ancla-222e2.firebaseapp.com`; la app web figura registrada con Fraud Defense. Firestore muestra «No se aplica»: enforcement no activo. No hay métricas de solicitudes.
- No se han desplegado reglas, activado feedback ni enviado comentarios. La clave de sitio está únicamente en `.env.local` y no se imprime en documentación.

Condiciones previas para valorar activar feedback, que requieren decisión de Sergio:

1. Proporcionar y aprobar responsable y canal de privacidad/soporte; asesoría confirma información legal aplicable.
2. Elegir y comunicar plazo de retención y proceso de borrado; determinar quién revisa y borra entradas.
3. Decidir aceptar comentarios públicos y entender que el campo libre puede contener información sensible a pesar de las advertencias.
4. Confirmar reglas y proyecto; desplegar las reglas limitadas, probar create permitido y lectura/edición/borrado denegados, y habilitar enforcement de App Check tras revisar sus métricas.
5. Hacer revisión de privacidad y comprobar consumo y cuotas del plan Spark antes de activar envíos.

## Privacidad de la app Android

La app no tiene cuentas ni backend de perfiles. Los datos personales de Ancla se almacenan cifrados localmente. El directorio se consulta a Photon/OpenStreetMap solo tras acción explícita; se comparte la localidad o ubicación aproximada, radio, categorías e IP. Al abrir una ficha Google Maps recibe el nombre/dirección seleccionados. Ver [privacidad y seguridad](PRIVACY_AND_SECURITY.md) y el aviso web en borrador.

## Checklist de publicación web

1. Completar los campos `[PENDIENTE: ...]` de `website/privacy.html` con información aportada por Sergio, sin publicar marcadores.
2. Revisar textos, teléfonos/fuentes oficiales, privacidad de todos los proveedores y accesibilidad.
3. Mantener el feedback desactivado hasta cumplir las condiciones anteriores.
4. Ejecutar `npm run site:build` y revisar el sitio resultante en móvil, tablet y escritorio.
5. Publicar el sitio informativo solo tras autorización expresa; esta autorización ya se ha dado, pero la sesión CLI requiere reautenticación.
6. Confirmar HTTPS, cabeceras, enlaces y despliegue antes de anunciar la URL.

El botón de descarga enlaza al asset APK firmado de la última GitHub Release, nunca a un APK debug ni a Firebase Hosting. La web muestra versión y SHA-256 para comprobar el archivo.

No enlazar APK de depuración. Las cuotas gratuitas pueden limitar o detener servicios al alcanzarse; no se cambia a un plan de pago como parte de esta preparación.
