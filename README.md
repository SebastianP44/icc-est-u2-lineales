# icc-est-u2-lineales

Unidad 2: estructuras lineales. Repositorio con ejemplos, demostraciones y ejercicios de **pilas** en Java.

## Estructura del proyecto

```
src/
├── App.java                     Punto de entrada: instancia StacksDemos
├── models/
│   └── Person.java              Record usado en los ejemplos
└── stacks/
    ├── StackEjemplos.java       Ejemplos introductorios de pilas
    ├── demos/
    │   ├── StacksDemos.java     Coordinadora: ejecuta las tres demostraciones
    │   ├── StackDemo1.java      Validación de delimitadores
    │   ├── StackDemo2.java      Inversión del orden de palabras
    │   └── StackDemo3.java      Evaluación de expresiones posfijas
    └── exercises/
        ├── StacksEjercicios.java
        └── StackEjercicio1.java
```

`App` solo instancia `StacksDemos`; su constructor llama a `StackDemo1.run()`, `StackDemo2.run()` y `StackDemo3.run()`. La lógica de cada demostración permanece en su propio archivo.

## Demostraciones guiadas

| Demo | Clase | Problema | Estructura | Costo |
|------|-------|----------|------------|-------|
| 2.1 | `StackDemo1` | Validar `()`, `[]` y `{}` correctamente anidados | `Deque<Character>` | Tiempo Θ(n), memoria auxiliar Θ(n) |
| 2.2 | `StackDemo2` | Invertir el orden de las palabras de un texto | `Deque<String>` + `StringBuilder` | Tiempo y memoria O(n) |
| 2.3 | `StackDemo3` | Evaluar expresiones posfijas con enteros y `+ - * /` | `Deque<Integer>` | Tiempo y memoria O(n) |

Cada `run()` ejecuta los casos de prueba del material y verifica el resultado con `check`. En la Demo 3, las excepciones esperadas (`IllegalArgumentException` y `NumberFormatException`) se capturan dentro de `run()` para que no interrumpan las demás demostraciones.

Notas:

- `NumberFormatException` hereda de `IllegalArgumentException`, por lo que la prueba compara la clase exacta de la excepción.
- La Demo 3 no detecta desbordamiento de `int` (por ejemplo, `Integer.MIN_VALUE / -1`); el contrato lo excluye.

## Ejecución

Desde la raíz del proyecto:

```
javac -d bin -sourcepath src src/App.java
java -cp bin App
```

También se puede ejecutar `App.java` desde VS Code.

Salida esperada:

```
Demo 1 -> Validacion de delimitadores
"([])" -> valido
"([)]" -> invalido
"" -> valido
"(" -> invalido
")" -> invalido
"a{b[c]}" -> valido

Demo 2 -> Inversion del orden de palabras
"Java usa pilas" -> "pilas usa Java"
"uno dos tres" -> "tres dos uno"
"uno dos" -> "dos uno"
"Java" -> "Java"
"" -> ""
"   " -> ""

Demo 3 -> Evaluacion de expresiones posfijas
"8 3 - 2 *" -> 10
"7 2 /" -> 3
"-4 2 *" -> -8
"5" -> 5
"2 +" -> IllegalArgumentException: Operandos insuficientes
"2 3" -> IllegalArgumentException: Operandos sobrantes
"4 0 /" -> IllegalArgumentException: División por cero
"x" -> NumberFormatException: For input string: "x"
```
## Ejercicios prácticos (paquete `stacks.exercises`)

Se resolvieron 7 de los 12 ejercicios del material teórico (sección 3). Cada uno es una clase
independiente con un método público `run()`, que ejecuta los casos del material y al menos un caso adicional.
`StacksEjercicios` es la clase coordinadora: su constructor ejecuta los siete `run()`, y `App.java`
solo instancia `StacksEjercicios`.

| Ejercicio | Archivo | Descripción |
|-----------|---------|-------------|
| 3.02 | `StackEjercicio2.java`  | Inversión de caracteres con una pila |
| 3.04 | `StackEjercicio4.java`  | Pila de capacidad fija (arreglo propio y excepciones) |
| 3.05 | `StackEjercicio5.java`  | Conversión decimal a binario |
| 3.08 | `StackEjercicio8.java`  | Diagnóstico de delimitadores |
| 3.09 | `StackEjercicio9.java`  | Pila con consulta del mínimo en O(1) |
| 3.11 | `StackEjercicio11.java` | Colisión de objetos |
| 3.12 | `StackEjercicio12.java` | Temperaturas futuras (pila monótona, O(n)) |