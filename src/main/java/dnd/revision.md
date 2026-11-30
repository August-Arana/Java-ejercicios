
- Completá la tabla con tu código actual:

  | Relación | ¿Herencia, interfaz o composición? | ¿Es la correcta? ¿Por qué? |
  |---|---|---|
  | `Mago` y `Familiar` |      Composicion!| si|
  | `Personaje` y `Dado` | Composicion |si |
  | `Personaje` y `FormaDeAtacar` | composicion| si|
  | `Dragon` y `Monstruo` | herencia| si, tiene sentido|
  | `PocionDeVuelo` e `Item` | herencia|si, tiene sentido |
  | `Mochila` e `Item` | composicion|si, tiene sentido |

- **La prueba del Paladín**: un `Paladin` ataca con espada y cura aliados. ¿Qué clases tenés que **crear** y cuáles **modificar**?

No entendi del todo la pregunta, pero tengo que crear un paladin que herede de guerrero e implemente una interface para curar, en este momento no hay ninguhna
ok, revisando la respuesta:
No hay que modificar muchas clases, de hecho casi ninguna, es cuestion de crear curador y listo.
PD: En realidad no hacia falta que herede de guerrero, lo haces heredad de personaje y le implementas el estilo de combate, ya esta!



- 📜 **Pregunta corta**: ¿cuándo usarías herencia y cuándo composición? Dá un ejemplo de cada una de tu código.
herencia cuando una clase ES otra, composicion cuando una clase TIENE otra cosa, por ejemplo
guerrer ES UN personaje
Pero una mochila TIENE tiems
