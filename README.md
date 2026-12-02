# Adivina el número — Cliente/Servidor con sockets TCP (Java)

Juego de consola en red: el **servidor** piensa un número aleatorio entre 1 y 100 y el **cliente** intenta adivinarlo. Tras cada intento, el servidor responde si el número secreto es mayor o menor, hasta que el cliente acierta.

Caso práctico 2 de la Unidad 3 (programación de comunicaciones en red) del módulo **Programación de Servicios y Procesos** — 2º DAM, CESUR.

## Tecnologías

- Java (`java.net.Socket`, `java.net.ServerSocket`)
- Flujos de texto con `BufferedReader` / `PrintWriter`
- Gestión de recursos con `try-with-resources`

## Cómo funciona

```
Cliente                          Servidor (puerto 5002)
   |  ---- conexión TCP ---->        |  genera número secreto (1-100)
   |  ---- "50" ------------>        |
   |  <--- "MAYOR" -----------       |
   |  ---- "75" ------------>        |
   |  <--- "MENOR" -----------       |
   |  ---- "63" ------------>        |
   |  <--- "CORRECTO 3" ------       |  cierra la partida y espera otro cliente
```

### Protocolo

| El cliente envía | El servidor responde | Significado |
|---|---|---|
| Un número | `MAYOR` | El número secreto es mayor |
| Un número | `MENOR` | El número secreto es menor |
| Un número | `CORRECTO <n>` | Acierto, en `n` intentos |
| Texto no numérico | `ERROR: introduce un número` | Entrada no válida (la partida continúa) |

### Detalles de implementación

- El servidor se queda en un bucle `accept()` y atiende a los clientes **uno detrás de otro**: cada nuevo cliente empieza una partida con un número secreto nuevo.
- Las entradas no numéricas se controlan con `NumberFormatException`, sin cerrar la conexión.
- Todos los sockets y flujos se cierran automáticamente con `try-with-resources`.

## Estructura

```
src/
├── Servidor.java   # Genera el número, valida intentos y responde
└── Cliente.java    # Lee del teclado, envía intentos y muestra respuestas
```

## Cómo ejecutarlo

Requisitos: JDK 17 o superior.

```bash
# Compilar
javac -d out src/*.java

# Terminal 1: arrancar el servidor
java -cp out Servidor

# Terminal 2: arrancar el cliente
java -cp out Cliente
```

También se puede ejecutar desde IntelliJ IDEA: primero `Servidor`, después `Cliente`.


## Autor

**Romanick Raga** — Estudiante de 2º de Desarrollo de Aplicaciones Multiplataforma (CESUR)
