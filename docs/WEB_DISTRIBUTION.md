# Distribución web — preparación local

La web estática se desarrolla en `website/` y se compila con Vite a `website/dist/`, la carpeta que Firebase Hosting publicaría. La página no está desplegada. `firebase.json` apunta a Hosting y a las reglas locales de Firestore. El proyecto Firebase seleccionado es `ancla-222e2`; sus valores públicos de cliente se guardan en `.env.local`, que está excluido de Git.

## Desarrollo y comprobación

- `npm ci`: instala las dependencias fijadas en `package-lock.json`.
- `npm run site:dev`: sirve la web en local.
- `npm run site:build`: compila las páginas de inicio y privacidad a `website/dist/`.
- `npm run site:preview`: previsualiza la compilación.

Revisa `index.html` y `privacy.html` en escritorio, tablet y móvil. Comprueba navegación por teclado, estados de foco, ampliación de texto, movimiento reducido, enlaces y avisos del formulario. `robots.txt` se copia a la compilación y desautoriza indexación mientras el sitio sea un borrador.

## Feedback y Firebase

El formulario no envía nada mientras `VITE_FEEDBACK_ENABLED` no sea `true`; el flag sigue desactivado. No lo actives hasta completar todas las condiciones siguientes:

1. La app web «Ancla web» ya está registrada en Firebase. Sus valores públicos (API key web, project ID y app ID) están en `.env.local`; no añadir credenciales de servidor ni claves privadas al repositorio.
2. Cloud Firestore ya está creado en la región `europe-southwest1` (Madrid), en modo de producción. Las reglas iniciales deniegan todo acceso de clientes. Aún hay que desplegar `firestore.rules`, que solo aceptará la categoría, el texto limitado y una marca de tiempo del servidor, y bloqueará lectura, actualización y borrado desde el sitio.
3. reCAPTCHA Enterprise está configurado con una clave de sitio para `ancla-222e2.web.app` y `ancla-222e2.firebaseapp.com`; «Ancla web» está registrada en App Check con Fraud Defense (umbral medio, 0,5; TTL de una hora). La clave se guarda solo en `.env.local`. Firestore sigue en «No se aplica» (sin enforcement), porque no hay feedback activo ni tráfico que validar. Si se habilita más adelante, comprobar las métricas antes de exigir App Check.
4. Decidir y publicar la conservación de comentarios, completar los datos del responsable y revisar el aviso de privacidad antes de permitir envíos.
5. No pedir nombre, correo ni teléfono en el formulario. Mantener el aviso que prohíbe compartir datos personales o de salud; este canal no es para emergencias.

No se ha enviado feedback de prueba ni se ha ejecutado ningún despliegue. El feedback seguirá deshabilitado hasta que se desplieguen las reglas, se complete la revisión de privacidad y conservación y se decida expresamente abrir la recepción de comentarios.

## Firebase Hosting

1. Proyecto seleccionado en `.firebaserc` como `ancla-222e2`. El sitio de Hosting `ancla-222e2` ya está aprovisionado (`https://ancla-222e2.web.app`), pero todavía no tiene contenido publicado.
2. El proyecto permanece en el plan Spark, sin facturación vinculada. No se inició la prueba de crédito de Google Cloud ni se vinculó una cuenta de facturación. App Check usa reCAPTCHA Enterprise Essentials; sin facturación no se puede generar un cargo, aunque al alcanzar límites de cuota las solicitudes pueden fallar o dejar de estar disponibles.
3. Completar la revisión de textos, privacidad, contacto técnico y estado de publicación.
4. Ejecutar `npm run site:build` y probar la carpeta `website/dist/` antes de cualquier despliegue.
5. Desplegar solo tras revisar el contenido y autorizar explícitamente la publicación.
6. Verificar HTTPS, cabeceras, disponibilidad, uso de Firestore y proceso de rollback.

Firebase Hosting permanece sin despliegue. La descarga aparece como «todavía no disponible» porque no existe un APK release firmado/verificado; no enlazar APK de depuración.

Las cuotas gratuitas tienen límites y la disponibilidad puede detenerse al alcanzarlos. No cambiar a Blaze ni vincular facturación sin una decisión expresa del propietario.
