# CINEX — Sistema de Taquilla de Cine

**Programación Orientada a Objetos 2026-2 | Universidad Nacional de Colombia**

## Integrantes

| Nombre | Contribución | Nota |
|--------|-------------|------|
| Juan Camilo Castiblanco Forero | Desarrollo completo, diseño, documentación | 5.0 |

## Descripción del proyecto

**Cliente:** CineX, sala de cine independiente del barrio que hoy vende boletas en talonarios físicos y lleva el control de asientos en papel.

**Problema:** No tiene forma de saber en tiempo real cuántos asientos hay disponibles, cuánto ha recaudado en el día ni quiénes son sus clientes frecuentes.

**Solución:** Aplicación de escritorio que digitaliza la taquilla: vende boletas, gestiona asientos en cuadrícula, aplica descuentos automáticos y guarda todo entre sesiones.

## Requisitos

- Java JDK 17 o superior
- La Entrega Final usa la librería FlatLaf, incluida en `entregafinal/lib/`

## Instrucciones para correr el programa

### Forma fácil (Windows) — doble clic

En la carpeta raíz del proyecto hay tres archivos ejecutables:

- `EJECUTAR_Entrega1.bat` → compila y corre la Entrega 1
- `EJECUTAR_Entrega2.bat` → compila y corre la Entrega 2
- `EJECUTAR_EntregaFinal.bat` → compila y abre la aplicación con interfaz gráfica

Haz **doble clic** en el que quieras ejecutar. Compila y arranca solo.

### Forma manual (PowerShell en Windows)

> En PowerShell los comodines `*.java` no se expanden solos, por eso se listan
> los archivos con `Get-ChildItem`.

**Entrega 1 — Mostrador:**
```powershell
cd entrega1/src
javac -encoding UTF-8 (Get-ChildItem *.java).Name
java Main
```

**Entrega 2 — Catálogo:**
```powershell
cd entrega2/src
javac -encoding UTF-8 app/Main.java (Get-ChildItem modelo/*.java).FullName servicio/Taquilla.java
java app.Main
```

**Entrega Final — AppLab (GUI):**
```powershell
cd entregafinal
$fuentes = (Get-ChildItem -Recurse -Filter *.java -Path src).FullName
javac -encoding UTF-8 -cp "lib/flatlaf-3.4.1.jar" -d src $fuentes
java -cp "src;lib/flatlaf-3.4.1.jar" app.Main
```

### Forma manual (CMD / símbolo del sistema de Windows)

**Entrega Final:**
```cmd
cd entregafinal
dir /s /b src\*.java > _s.txt
javac -encoding UTF-8 -cp lib\flatlaf-3.4.1.jar -d src @_s.txt
del _s.txt
java -cp "src;lib\flatlaf-3.4.1.jar" app.Main
```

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
