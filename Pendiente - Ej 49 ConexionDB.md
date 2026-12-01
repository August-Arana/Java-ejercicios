# Pendiente: Ejercicio 49, corregir `ConexionDB`

> Nota guardada el 1/12 para retomar. La analogía del teléfono ya está en `apuntes/09-jdbc-dao-capas.md` (sección "Analogía: una llamada telefónica" y "`ConexionDB` es la operadora").

## Tu `ConexionDB`: 4 cosas para corregir

**1. Faltan los imports.** Arriba, debajo del `package`:
```java
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
```

**2. `void` → `Connection`.** Un método `void` no puede tener `return algo`. Tiene que prometer que devuelve la conexión:
```java
public Connection conectar() {
```

**3. `catch (Exception )` no compila.** Le falta el nombre de la variable, la `e`. Además, `Exception` atrapa *cualquier* error, incluso bugs tuyos que no tienen nada que ver con la base. Conviene atrapar solo los dos errores que pueden pasar, como hace el apunte:
```java
} catch (ClassNotFoundException e) {
    ...
} catch (SQLException e) {
    ...
}
```

**4. Los `catch` vacíos.** Si quedan vacíos, Java te dice *missing return statement*: el método promete devolver una `Connection` y, si falla, no tiene ninguna para devolver. Por ahora, en cada `catch`:
```java
throw new RuntimeException("No se encontró el driver de H2", e);
```
y
```java
throw new RuntimeException("No se pudo conectar a la base", e);
```
(Después se reemplaza por tu excepción propia.)

Opcional: renombrar `instanciar()` a `getInstance()`, como en el apunte. Si no lo cambiás, funciona igual.

## Para probar que funciona

Una vez corregido, armá un `main` chico:
```java
try (Connection c = ConexionDB.instanciar().conectar()) {
    System.out.println("Conectado: " + !c.isClosed());
} catch (SQLException e) {
    System.out.println("Error: " + e.getMessage());
}
```

Si imprime `Conectado: true` y aparece el archivo `datos/mazmorra.mv.db`, la conexión anda. La dependencia de H2 ya está en el `pom.xml`.

## Después

Seguir con el Ejercicio 49: crear la tabla `PERSONAJE` e insertar 3 personajes con `PreparedStatement`, desde un `main` aparte (no adentro de `conectar()`).
