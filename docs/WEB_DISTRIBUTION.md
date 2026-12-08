# Distribución web — preparación local

La carpeta `website/` es un sitio estático, sin dependencias externas de ejecución, formularios, cookies de seguimiento, píxeles o analítica. No está publicado. `firebase.json` prepara Firebase Hosting sin elegir proyecto ni desplegarlo.

## Desarrollo local

Sirve la carpeta `website/` con un servidor HTTP estático local y prueba `index.html` y `privacy.html` en escritorio y móvil. Comprueba enlaces, teclado, lector de pantalla, zoom y red lenta. `robots.txt` desautoriza indexación mientras el sitio siga siendo un borrador.

## Firebase Hosting

1. Sergio debe comprobar el proyecto Firebase y el dominio propios desde Firebase Console.
2. Revisar vigencia de cuotas y precios; este repositorio no selecciona proyecto ni activa facturación.
3. Revisar contenido, URL, privacidad, contacto técnico y estado de publicación.
4. Configurar el proyecto localmente y realizar despliegue manual solo tras autorización independiente.
5. Verificar HTTPS, cabeceras, descarga, logs que genere el proveedor, disponibilidad y rollback.

No se ejecutó Firebase CLI, no se configuró `.firebaserc` y no se desplegó. La descarga aparece como «En preparación» porque no existe un APK release firmado/verificado; no enlazar APK de depuración.

Las cuotas gratuitas pueden tener límites y los planes con uso adicional pueden generar costes. Confirmar los importes vigentes en https://firebase.google.com/pricing antes de cualquier despliegue o cambio de plan.
