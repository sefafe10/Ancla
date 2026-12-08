# Guía provisional de identidad visual

El prompt cita un logotipo original aportado por Sergio, pero ese archivo fuente no está disponible en el repositorio ni entre los adjuntos accesibles de esta tarea. Por ello, esta guía es temporal y utiliza como referencia el vector actual `ic_ancla_logo.xml`; debe ajustarse al recibir el original. No se afirma que la marca existente sea idéntica al diseño citado.

## Versiones en el repositorio

- App: símbolo de ancla vectorial actual, `ic_ancla_logo.xml` y `ic_ancla_foreground.xml`.
- Web: símbolo vectorial derivado en `website/assets/ancla-symbol.svg` y logotipo horizontal `website/assets/ancla-wordmark.svg`.
- El icono Android adaptativo conserva el símbolo en su zona segura y recursos monocromáticos existentes.

## Paleta aproximada

| Uso | Color |
|---|---|
| Fondo cálido | `#FFF9F1` |
| Azul verdoso oscuro / texto | `#283B3A` |
| Teal principal | `#3D786B` |
| Teal claro | `#B9D9CC` |
| Acento cálido | `#E5B75F` |
| Superficie | `#FFFEFC` |

Son valores del tema/vector actual, no extracción medida del logo original.

## Uso

- Preferir la versión horizontal sobre fondo claro; usar símbolo solo en tamaños compactos.
- Mantener espacio de seguridad mínimo equivalente a un cuarto del diámetro del ancla.
- No estirar, rotar, añadir sombras, recolorear con tonos no documentados ni recortar el aro/cabo.
- En Android, no superar la máscara del icono adaptativo; comprobar en fondos claros y oscuros.
- La forma actual es vectorial y escala sin pérdida. No rasterizarla para recursos que admitan SVG/XML.
- Mantener contraste de texto y controles conforme a revisión WCAG aplicable; los colores por sí solos no indican estado.

## Pendiente

Reemplazar esta derivación por variantes comparadas con el original oficial, exportar PNG/favicons necesarios y validar la identidad con Sergio antes de cualquier campaña o publicación.
