# Estado de implementación de Ancla

Revisión de trabajo: 10 de diciembre de 2026. Este documento describe el repositorio local; no es una declaración de preparación para producción.

## Resultado de auditoría

- Android nativo: Kotlin, Jetpack Compose, un módulo `app`, Android SDK 36 y JDK 17.
- Almacenamiento local: un bloque JSON cifrado con AES-GCM; clave en Android Keystore. No hay cuentas ni backend de Ancla.
- Permisos observados: Internet y ubicación aproximada. No se declaran llamada directa, SMS, libreta de contactos ni ubicación en segundo plano.
- Ayuda: acceso persistente a «Ayuda ahora», `ACTION_DIAL`, recursos disponibles antes de completar el onboarding y opción para omitirlo.
- Datos: los errores al descifrar bloquean el guardado para proteger el bloque anterior; hay acción explícita para borrar datos locales.
- Actividades existentes: plan personal, registro del ánimo, evolución, diario, contactos, respiración, grounding, relajación, atención plena, pequeños pasos y recursos.
- Directorio: búsqueda a proveedores públicos pausada hasta resolver cumplimiento de condiciones y límites agregados. La búsqueda externa usa la ruta oficial de Google Maps y conserva el radio elegido en el texto de consulta; Maps puede ignorar ese límite y Ancla no verifica resultados.
- Se incorporaron pruebas unitarias de recursos territoriales y de construcción de la URL externa, con localidad y radio.
- No se encontró licencia ni contacto de soporte público. Sergio proporcionó los logotipos oficiales en JPEG el 10/12/2026 y ya están en la app y la web.

## Prioridades

| Área | Estado | Pendiente / condición |
|---|---|---|
| P0 ayuda urgente y onboarding | Implementado parcialmente | Verificar enlaces y recursos con profesionales y en territorios objetivo; pruebas con dispositivos reales |
| P0 privacidad local | AES-GCM y Keystore existentes; borrado explícito añadido | Revisión independiente de seguridad y pruebas de migración/recuperación |
| P0 directorio | Proveedores públicos desactivados; alternativa externa manual | Diseñar servicio compatible con políticas, caché y límite por aplicación antes de reactivar búsqueda interna |
| P0 accesibilidad | Controles semánticos Compose y etiquetas visibles existentes | Auditoría completa TalkBack, tamaño de texto, contraste y navegación por teclado pendiente |
| P0 compilación | `assembleDebug` realizado | Reproducir en instalación limpia y completar matriz de aceptación |
| P0 pruebas | Comandos documentados en `docs/RELEASE_CHECKLIST.md` | Las pruebas de emulador/dispositivo real deben completarse antes de distribución |
| P0 web | Sitio estático y configuración Firebase preparados | Dominio, titularidad, textos legales y publicación no configurados |
| P1 crisis | Pantalla dedicada «Necesito ayuda ahora» con llamadas manuales, contactos, plan, refugio y ejercicios opcionales | Widget/accesos rápidos y pruebas amplias de accesibilidad pendientes |
| P1 refugio | Notas propias de texto, editar y borrar; límite 20, guardadas en el bloque cifrado | Fotos/audio pospuestos hasta implementar importación cifrada sin cachés/metadata; no se graba audio |
| P1 voz | Interfaz visual completa sigue disponible | Voz pospuesta porque no se ha verificado un TTS local y sin red en los dispositivos objetivo |
| P1 contenido | Fuentes enlazadas y carácter educativo indicado | Revisión por psicología/psiquiatría y usuarios con experiencia vivida pendiente |
| P2 institucional | Propuesta ética en documento | Sin marca blanca activa, acuerdos, ventas ni acceso a datos |
| P3 expansión | Pospuesta | Depende de validación, necesidades y recursos verificados |

## Verificación ejecutada para esta entrega

- `./gradlew.bat testDebugUnitTest lintDebug assembleDebug`: correcto con Gradle Wrapper 8.14.8.
- Tests: 3 correctos; validan configuración, fuentes y el estado de país no configurado.
- Lint: correcto; quedan avisos de dependencias/API por revisar, no errores.
- Emulador Android API 36: instalación y apertura correctas; onboarding limpio, selector de país y «Ayuda ahora» antes de configuración comprobados; al elegir España se ven 024 y 112.
- Emulador API 36: pantalla urgente dedicada y país sin configurar comprobados; al seleccionar España aparecen el marcador 112, la línea 024, alcance/fecha y enlaces oficiales. Se abrió el marcador con `ACTION_DIAL` y el número 112; no se inició ninguna llamada.
- Refugio: guardar una nota ficticia y recuperar su contenido tras cerrar y volver a abrir el proceso; no se probó importación de medios porque no está implementada.
- Logcat revisado tras la prueba; no se observó `FATAL EXCEPTION` de la app.
- No se hicieron pruebas de lectores de pantalla, accesibilidad completa, funcionamiento de llamadas reales ni establecimiento de Google Maps.
- APK debug de verificación: `app/build/outputs/apk/debug/app-debug.apk` (artefacto local ignorado por Git; no distribuir).
- Para el cambio del 10/12/2026 se volvió a ejecutar compilación, lint y pruebas. El emulador quedó activo como proceso de sistema pero sin publicar su puerto ADB, por lo que la inspección visual de este cambio no pudo repetirse.

## Decisiones de seguridad

1. No mostrar un número por defecto para un país desconocido; la ayuda abre configuración y permite elegir/omitir.
2. No hacer llamadas desde la app: el marcador se abre para que la persona decida.
3. No consultar proveedores abiertos de directorios hasta asegurar límites de uso agregados y posibilidad de cambio. El destino externo solo se abre tras acción explícita y recibe la búsqueda introducida en ese servicio.
4. No publicar, firmar APK de release ni habilitar costes de Firebase.
5. Se usan los archivos de logotipo proporcionados por Sergio para marca horizontal, app y web. La imagen JPG cuadrada sirve como favicon; los navegadores pueden escalarla según el contexto.

## Bloqueos externos

- Validación clínica y territorial con profesionales y personas usuarias.
- Revisión jurídica de privacidad, regulación sanitaria, menores, textos y responsabilidad.
- Revisión de seguridad independiente, pruebas reales de dispositivo y prueba de actualización.
- APK release con firma de producción custodiada por Sergio; no se ha creado ni usado esa clave.
- Identidad del proyecto Firebase, dominio, contacto de soporte y publicación autorizada.
- Revisar vigencia de fuentes, condiciones de servicios y requisitos de Android antes de distribución.
