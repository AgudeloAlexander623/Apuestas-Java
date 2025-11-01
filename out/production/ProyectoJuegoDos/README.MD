# Mini Proyecto #2 — Juego CRAPS (Java Swing)

## Descripción
Este proyecto implementa una versión simple y educativa del juego **Craps** usando Java y Swing. 
La aplicación permite:
- Jugar rondas indefinidas.
- Colocar una apuesta antes de cada ronda.
- Realizar el **tiro de salida (come-out roll)** y, si corresponde, continuar con lanzamientos hasta resolver el punto.
- Abandonar la partida en cualquier momento.
- Mostrar saldo, rondas jugadas, punto actual y log de eventos.

**Nota**: los pagos están simplificados (1:1) para fines didácticos.

---

## Archivos
- `CrapsMain.java` — punto de entrada.
- `CrapsModel.java` — lógica del juego.
- `CrapsView.java` — interfaz gráfica (3 vistas: Menú, Mesa, Reglas/Acerca).
- `CrapsController.java` — control de eventos y coordinación MVC.
- `README.md` — documentación (este archivo).

---

## Reglas implementadas (resumen)
1. **Tiro de salida**:
   - 7 u 11 -> **gana**.
   - 2, 3, 12 -> **pierde** (Craps).
   - 4,5,6,8,9,10 -> se establece **punto**.
2. **Fase de punto**:
   - Si el jugador obtiene el punto antes de sacar 7 -> **gana**.
   - Si sale 7 antes del punto -> **pierde**.
3. Apuesta simplificada: si gana, recibe la cantidad apostada (1:1). Si pierde, se resta la apuesta.
4. Puedes jugar tantas rondas como tu saldo lo permita o abandonar en cualquier momento.

---

## Requisitos
- Java JDK 8 o superior.
- No necesita librerías externas.

---

## Cómo compilar y ejecutar (línea de comandos)
1. Coloca los archivos `.java` en un mismo directorio.
2. En una terminal, compila:
```bash
javac *.java
