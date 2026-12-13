# CINEX — Sistema de Taquilla de Cine

**Programación Orientada a Objetos 2026-2 | Universidad Nacional de Colombia**

## Integrantes

| Nombre | Contribución | Nota |
|--------|-------------|------|
| Juan Camilo [Apellido] | Desarrollo completo, diseño, documentación | 5.0 |

## Descripción del proyecto

**Cliente:** CineX, sala de cine independiente del barrio que hoy vende boletas en talonarios físicos y lleva el control de asientos en papel.

**Problema:** No tiene forma de saber en tiempo real cuántos asientos hay disponibles, cuánto ha recaudado en el día ni quiénes son sus clientes frecuentes.

**Solución:** Aplicación de escritorio que digitaliza la taquilla: vende boletas, gestiona asientos en cuadrícula, aplica descuentos automáticos y guarda todo entre sesiones.

## Requisitos

- Java JDK 17 o superior
- (Entrega Final) ninguna dependencia externa — solo JDK estándar

## Instrucciones para correr el programa

### Entrega 1 — Mostrador

```bash
cd entrega1/src
javac -encoding UTF-8 *.java
java Main
```

### Entrega 2 — Catálogo

```bash
cd entrega2/src
javac -encoding UTF-8 app/Main.java modelo/*.java servicio/Taquilla.java
java app.Main
```

### Entrega Final — AppLab (GUI)

```bash
cd entregafinal/src
javac -encoding UTF-8 app/Main.java modelo/*.java servicio/*.java excepciones/*.java persistencia/*.java interfaz/*.java
java app.Main
```

O desde VS Code: abrir la carpeta y presionar **Run** en `Main.java`.

## Estructura del proyecto

```
CineApp/
├── entrega1/          → Entrega 1: consola, sin arreglos
├── entrega2/          → Entrega 2: paquetes, herencia, polimorfismo, matriz
│   └── src/
│       ├── app/       → Main.java (menú)
│       ├── modelo/    → Boleta (abstracta), BoletaGeneral, BoletaPreferencial, BoletaVIP,
│       │                Pelicula, Funcion, Cliente, Asiento
│       └── servicio/  → Taquilla (catálogo polimórfico + cuadrícula)
└── entregafinal/      → Entrega Final: GUI Swing + persistencia
    └── src/
        ├── app/
        ├── modelo/
        ├── servicio/
        ├── excepciones/
        ├── persistencia/
        └── interfaz/
```

## Conceptos POO utilizados

| Concepto | Dónde |
|----------|-------|
| Clases y objetos | `Pelicula`, `Funcion`, `Cliente`, `Asiento`, `Sala` |
| Encapsulamiento | Atributos `private` con getters/setters en todas las clases |
| Herencia | `Boleta` abstracta → `BoletaGeneral`, `BoletaPreferencial`, `BoletaVIP` |
| Polimorfismo | Arreglo `Boleta[]` donde cada elemento llama `calcularPrecio()` según su tipo |
| Abstracción | Clase abstracta `Boleta` con método abstracto `calcularPrecio()` |
| Composición | `Funcion` tiene `Pelicula`; `Boleta` tiene `Funcion` y `Cliente` |
| (E. Final) Interfaces | `Facturable` implementada por `Boleta` y `Reserva` |
| (E. Final) Excepciones | `AsientoOcupadoException`, `FuncionNoDisponibleException` |
