# Distribución web — preparación local

La web estática se desarrolla en `website/` y se compila con Vite a `website/dist/`, la carpeta que Firebase Hosting publicaría. La página no está desplegada. `firebase.json` apunta a Hosting y a las reglas locales de Firestore; no hay `.firebaserc` ni proyecto seleccionado.

## Desarrollo y comprobación

- `npm ci`: instala las dependencias fijadas en `package-lock.json`.
- `npm run site:dev`: sirve la web en local.
- `npm run site:build`: compila las páginas de inicio y privacidad a `website/dist/`.
- `npm run site:preview`: previsualiza la compilación.

Revisa `index.html` y `privacy.html` en escritorio, tablet y móvil. Comprueba navegación por teclado, estados de foco, ampliación de texto, movimiento reducido, enlaces y avisos del formulario. `robots.txt` se copia a la compilación y desautoriza indexación mientras el sitio sea un borrador.

## Feedback y Firebase

El formulario no envía nada mientras falte el archivo `.env.local` de la raíz del repositorio o `VITE_FEEDBACK_ENABLED` no sea `true`; empieza desde `.env.example`. No actives el flag hasta completar todas las condiciones siguientes:

1. Registrar una aplicación web en el proyecto Firebase propio y copiar sus valores públicos a `.env.local` (API key web, project ID y app ID). No añadir credenciales de servidor ni claves privadas al repositorio.
2. Crear Cloud Firestore y desplegar `firestore.rules`. Las reglas solo aceptan la categoría, el texto limitado y una marca de tiempo del servidor; bloquean lectura, actualización y borrado desde el sitio.
3. Configurar reCAPTCHA Enterprise, registrar la aplicación en App Check y añadir la clave pública de sitio a `.env.local`. Activar la aplicación de App Check para Firestore y comprobar métricas antes de exigirla.
4. Decidir y publicar la conservación de comentarios, completar los datos del responsable y revisar el aviso de privacidad antes de permitir envíos.
5. No pedir nombre, correo ni teléfono en el formulario. Mantener el aviso que prohíbe compartir datos personales o de salud; este canal no es para emergencias.

La base de datos no se crea ni se configura desde el navegador. Las reglas preparadas no están aplicadas a un proyecto hasta desplegarlas. No se ha configurado Firebase, no se ha enviado feedback de prueba y no se ha ejecutado ningún despliegue.

## Firebase Hosting

1. Verificar el proyecto Firebase y el dominio propios desde Firebase Console.
2. Revisar vigencia de cuotas y precios; este repositorio no selecciona proyecto ni activa facturación.
3. Completar la revisión de textos, privacidad, contacto técnico y estado de publicación.
4. Ejecutar `npm run site:build` y probar la carpeta `website/dist/` antes de cualquier despliegue.
5. Configurar `.firebaserc` localmente y desplegar solo tras una autorización independiente.
6. Verificar HTTPS, cabeceras, disponibilidad, uso de Firestore y proceso de rollback.

No se ejecutó Firebase CLI, no se configuró `.firebaserc` y no se desplegó. La descarga aparece como «todavía no disponible» porque no existe un APK release firmado/verificado; no enlazar APK de depuración.

Las cuotas gratuitas pueden tener límites y los planes con uso adicional pueden generar costes. Confirmar los importes vigentes en https://firebase.google.com/pricing antes de cualquier despliegue o cambio de plan.
