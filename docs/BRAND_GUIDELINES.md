# Guía provisional de identidad visual

El 10 de diciembre de 2026 Sergio proporcionó el símbolo y el logotipo horizontal oficiales. Estos JPEG se han incorporado como recursos originales, sin redibujarlos.

## Versiones en el repositorio

- App: `app/src/main/res/drawable-nodpi/ancla_logo_symbol.jpg` para el icono adaptativo y `ancla_logo_wordmark.jpg` en la cabecera.
- Web: `website/assets/ancla-symbol.jpg` y `website/assets/ancla-wordmark.jpg`.
- El icono adaptativo usa el símbolo sin texto sobre fondo oscuro; el logotipo horizontal se usa donde hay espacio suficiente.

## Paleta aproximada

| Uso | Color |
|---|---|
| Fondo de marca | `#082833` (aproximado al JPEG) |
| Fondo cálido de la app | `#FFF9F1` |
| Azul verdoso oscuro / texto | `#283B3A` |
| Teal principal | `#3D786B` |
| Teal claro | `#B9D9CC` |
| Menta del logotipo | `#90E9D7` (aproximado al JPEG) |
| Acento cálido | `#E5B75F` |
| Superficie | `#FFFEFC` |

El JPEG tiene compresión con pequeñas variaciones; los dos valores del logotipo son muestras aproximadas, no valores vectoriales oficiales.

## Uso

- Preferir la versión horizontal sobre fondo claro; usar símbolo solo en tamaños compactos.
- Mantener espacio de seguridad mínimo equivalente a un cuarto del diámetro del ancla.
- No estirar, rotar, añadir sombras, recolorear con tonos no documentados ni recortar el aro/cabo.
- En Android, no superar la máscara del icono adaptativo; comprobar en fondos claros y oscuros.
- La forma actual es vectorial y escala sin pérdida. No rasterizarla para recursos que admitan SVG/XML.
- Mantener contraste de texto y controles conforme a revisión WCAG aplicable; los colores por sí solos no indican estado.

## Pendiente

Preparar una variante favicon ampliamente compatible y revisar legibilidad de la marca en modo oscuro y en iconos en varios launchers antes de distribuir.
