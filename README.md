- Jeimy Alejandra Yaya Martinez 
# 🕹️ Matrix Escape Game

Un proyecto en **Java** inspirado en *The Matrix* 🎬 donde **Neo (`N`)** debe llegar al **teléfono (`T`)** antes de que los **Agentes (`A`)** lo atrapen.  

El tablero es una **matriz de 10x10** con:
- `N` → Neo  
- `A` → Agentes  
- `T` → Teléfono  
- `#` → Muros  
- `.` → Espacios vacíos  


## ✨ Objetivo
- 🟢 **Neo gana** si alcanza el teléfono.  
- 🔴 **Agentes ganan** si alcanzan a Neo.  


## ⚙️ Implementación con Hilos

El juego está implementado usando **programación concurrente** con la clase `Thread` de Java.  
- **Neo** y cada **Agente** se ejecutan en **hilos separados**.  
- Esto significa que **se mueven de manera "independiente" y simultánea**, simulando un comportamiento realista de persecución y escape.  
- La clase `MatrixGame` se encarga de coordinar los hilos y actualizar el estado del tablero.

### 🔑 Ejemplo: creación y ejecución de hilos
```java
Neo neo = board.getNeo();
List<Agent> agents = board.getAgents();

neo.start(); 
for (Agent agent : agents) {
    agent.start(); 
}
```
Cada hilo tiene su propio ciclo de ejecución run(), donde realizan:
- **Neo**: se mueve hacia el teléfono.
- **Agentes**: se mueven persiguiendo a Neo.

## 🛠️ Clases principales
`MatrixGame` Coordina el inicio de la partida y la finalización cuando alguien gana.   
`Board` Representa el tablero (grid), gestiona posiciones, validaciones y actualizaciones sincronizadas para evitar inconsistencias al mover múltiples hilos al mismo tiempo.   
`Neo` Hilo que representa a Neo, se mueve en dirección al teléfono evitando agentes y muros.   
`Agent` Hilo que representa a cada agente, se mueve hacia Neo de forma constante.   

## 📑 Sincronización de hilos
Como múltiples hilos actualizan el tablero, se usan métodos sincronizados (synchronized) para garantizar que:   
- Dos personajes no sobrescriban la misma celda a la vez.   
- Se respeten las reglas de movimiento (no atravesar muros ni ocupar la misma posición ilegalmente).   

Ejemplo:
```
public synchronized void updatePosition(int oldRow, int oldCol, int newRow, int newCol, char character) {
    if (grid[oldRow][oldCol] != '#' && grid[oldRow][oldCol] != 'T') {
        grid[oldRow][oldCol] = '.';
    }
    grid[newRow][newCol] = character;
}
```

## 🖼️ Ejemplo de salida en consola


<p align="center">
  <img src="img/image.png" alt="alt text" />
</p>


## 🎮 Cómo ejecutar
1. Clonar el proyecto o copiar los archivos.   
2. Compilar el código:   
```
javac src/main/java/eci/matrixgame/game/*.java src/main/java/eci/matrixgame/threads/*.java
```
3. Ejecutar el programa:   
```
java -cp src/main/java/eci/matrixgame/game MatrixGame 
```

