# CINEX — Sistema de Taquilla de Cine

**Programación Orientada a Objetos 2026-2**
**Universidad Nacional de Colombia**

---

> **Enlace al video:** _[pendiente — pegar el enlace del video aquí]_
>
> **Enlace al repositorio:** https://github.com/jcastiblancof-afk/CineApp

---

## 1. Título y autores

**Título del proyecto:** CINEX — Sistema de Taquilla de Cine

**Autores:**

| Nombre | Rol |
|--------|-----|
| Juan Camilo Castiblanco Forero | Desarrollo, diseño y documentación |

---

## 2. Objetivos

**Objetivo general:**
Desarrollar una aplicación en Java que digitalice la venta de boletas y la gestión de asientos de un cine pequeño, reemplazando el control manual en papel.

**Objetivos específicos:**
- Modelar el negocio del cine con clases propias (películas, funciones, salas, boletas, clientes).
- Atender la operación diaria principal: vender boletas de principio a fin.
- Aplicar reglas reales del negocio (descuentos, validaciones por clasificación).
- Representar la sala como una cuadrícula de asientos que el usuario puede consultar y modificar.
- Ofrecer, en la entrega final, una interfaz gráfica que conserve la información entre sesiones.

---

## 3. El cliente y su problema

**Cliente:** CINEX es un cine independiente de barrio, con una sola sala, que proyecta varias funciones al día.

**¿Qué hace hoy?** Vende las boletas en un talonario físico y marca los asientos ocupados en una hoja impresa del plano de la sala. Al final del día cuenta el dinero a mano.

**Problema concreto:**
- No sabe en tiempo real cuántos asientos quedan disponibles para una función.
- No tiene registro de cuánto vendió en el día ni de qué tipo de boleta se vende más.
- No lleva control de clientes frecuentes ni aplica descuentos de forma consistente.
- El plano de asientos en papel se presta a errores (vender dos veces el mismo asiento).

**¿Cómo lo resuelve CINEX (la app)?** Centraliza la venta, calcula precios y descuentos automáticamente, muestra la sala como una cuadrícula en vivo, y entrega un resumen del día con un clic.

---

## 4. Requisitos

### 4.1 Requisitos funcionales

| ID | Requisito |
|----|-----------|
| RF-01 | El sistema debe mostrar la cartelera con las películas y funciones del día. |
| RF-02 | El sistema debe permitir vender una boleta eligiendo función, tipo y asiento. |
| RF-03 | El sistema debe calcular el precio según el tipo de boleta (General, Preferencial, VIP). |
| RF-04 | El sistema debe aplicar un 15% de descuento a clientes estudiantes. |
| RF-05 | El sistema debe impedir vender un asiento que ya está ocupado. |
| RF-06 | El sistema debe mostrar la sala como una cuadrícula con el estado de cada asiento. |
| RF-07 | El sistema debe permitir buscar películas por parte del título. |
| RF-08 | El sistema debe acumular puntos de cliente frecuente y permitir canjearlos. |
| RF-09 | El sistema debe generar un resumen del día (boletas, recaudo, ticket promedio). |
| RF-10 | (Entrega Final) El sistema debe guardar la información y cargarla al reiniciar. |

### 4.2 Requisitos no funcionales

| ID | Requisito |
|----|-----------|
| RNF-01 | La aplicación debe estar escrita en Java (JDK 17 o superior). |
| RNF-02 | Las entregas 1 y 2 deben funcionar en consola, sin interfaz gráfica. |
| RNF-03 | La entrega final debe usarse completamente desde ventanas. |
| RNF-04 | La lógica del negocio debe estar separada de la interfaz (en paquetes propios). |
| RNF-05 | Los errores deben mostrarse al usuario de forma clara, no como fallos del programa. |
| RNF-06 | El código debe estar organizado en paquetes y comentado. |
| RNF-07 | La interfaz debe ser clara y usable, con una apariencia moderna. |

---

## 5. Historias de usuario

### Entrega 1

**HU-01 — Vender una boleta**
> Como taquillero, quiero vender una boleta para una función, para atender al cliente que llega a comprar.

**HU-02 — Aplicar descuento a estudiantes**
> Como dueño del cine, quiero que se aplique automáticamente el descuento a estudiantes, para no tener que calcularlo a mano.

**HU-03 — Ver el resumen del día**
> Como dueño del cine, quiero ver cuánto vendí al cerrar, para saber cómo me fue en la jornada.

### Entrega 2

**HU-04 — Diferentes tipos de boleta**
> Como cliente, quiero elegir entre boleta General, Preferencial o VIP, para pagar según la experiencia que quiero.

**HU-05 — Ver la sala**
> Como taquillero, quiero ver el plano de asientos de la sala, para saber cuáles están libres.

**HU-06 — Buscar una película**
> Como taquillero, quiero buscar una película escribiendo parte del nombre, para encontrarla rápido sin leer toda la lista.

### Entrega Final

**HU-07 — Usar la app desde ventanas**
> Como taquillero, quiero usar la aplicación con botones y formularios, para trabajar más rápido que escribiendo en consola.

**HU-08 — No perder la información**
> Como dueño del cine, quiero que la información quede guardada al cerrar la app, para no empezar de cero cada día.

---

## 6. Criterios de aceptación (historias implementadas)

**HU-01 — Vender una boleta**
- [x] Al elegir función, tipo y asiento, se genera una boleta con número único.
- [x] El asiento queda marcado como ocupado tras la venta.
- [x] Se muestra una factura con los datos de la compra.

**HU-02 — Descuento a estudiantes**
- [x] Si el cliente es estudiante, el precio se reduce 15% automáticamente.
- [x] El descuento se refleja en la factura.

**HU-04 — Tipos de boleta**
- [x] Cada tipo (General, Preferencial, VIP) calcula su precio de forma distinta.
- [x] El cálculo se hace de forma polimórfica, sin preguntar por el tipo con `if`.

**HU-05 — Ver la sala**
- [x] La sala se dibuja como una cuadrícula de 6 filas × 10 columnas.
- [x] Cada asiento muestra su estado (libre, ocupado, reservado) por color/símbolo.
- [x] El usuario puede consultar o cambiar una posición.

**HU-06 — Buscar película**
- [x] Al escribir parte del título, se filtran las películas que lo contienen.
- [x] La búsqueda ignora mayúsculas y minúsculas.

**HU-08 — Persistencia**
- [x] Al cerrar la app, los datos se guardan en archivos CSV.
- [x] Al abrir la app, los datos se cargan desde esos archivos.

---

## 7. Diagrama de clases UML

El diagrama completo está en `docs/CINEX.png`. Fue generado con PlantUML a partir de la estructura real del código.

![Diagrama de clases](CINEX.png)

**Descripción breve:**
- El paquete `modelo` contiene las clases de datos y la jerarquía de boletas.
- El paquete `servicio` contiene `TaquillaService`, que gestiona toda la lógica.
- Los paquetes `excepciones` y `persistencia` apoyan la entrega final.

---

## 8. Justificación de los conceptos de POO

Esta sección explica **dónde** y **por qué** se usó cada concepto, no solo que se usó.

### 8.1 Encapsulamiento
Todas las clases del modelo tienen sus atributos `private` y exponen el acceso mediante getters y setters. **Por qué:** proteger el estado de los objetos. Por ejemplo, el precio de una `Boleta` no se asigna desde fuera arbitrariamente; se calcula con `calcularPrecio()`.

### 8.2 Herencia
`Boleta` es una clase **abstracta** de la que heredan `BoletaGeneral`, `BoletaPreferencial` y `BoletaVIP`. **Por qué:** las tres comparten datos comunes (número, asiento, función, cliente) pero cada una cobra distinto. La herencia evita repetir el código común.

### 8.3 Polimorfismo
`TaquillaService` guarda las boletas en una lista de tipo `Boleta`, pero cada objeto es en realidad una de las subclases. Al recorrer la lista y llamar `b.calcularPrecio()`, **cada boleta responde según su tipo sin que el código pregunte cuál es**. **Por qué:** para cobrar una compra basta recorrer la lista; agregar un nuevo tipo de boleta no obliga a tocar el código de cobro.

Ejemplo real del código:
- `BoletaGeneral` → $14.000 (con 15% si es estudiante)
- `BoletaPreferencial` → $18.000 + $3.000 de combo (con 15% si es estudiante)
- `BoletaVIP` → $25.000, o $40.000 con cena (sin descuento, es premium)

### 8.4 Abstracción
La clase abstracta `Boleta` define el método abstracto `calcularPrecio()` que obliga a cada subclase a implementar su propia fórmula. **Por qué:** garantiza que toda boleta sepa calcular su precio, sin imponer cómo.

### 8.5 Composición y asociación
- `Funcion` **tiene** una `Pelicula` (composición): no hay función sin película.
- `Boleta` **se asocia** con `Funcion` y `Cliente`: una boleta pertenece a una función y a un comprador.

**Por qué:** refleja el mundo real del cine, donde los objetos se relacionan entre sí.

### 8.6 Interfaces (Entrega Final)
La interfaz `Facturable` la implementan `Boleta` y `Reserva`. **Por qué:** ambas pueden facturarse aunque son cosas distintas; la interfaz las obliga a ofrecer `calcularTotal()` y `generarResumen()` sin compartir herencia.

### 8.7 Excepciones propias (Entrega Final)
`AsientoOcupadoException` y `FuncionNoDisponibleException` se lanzan ante operaciones inválidas. **Por qué:** comunican el error de forma clara y la interfaz lo muestra al usuario, en vez de que el programa falle.

### 8.8 Colecciones y lambdas (Entrega Final)
- `ArrayList` para películas, funciones, clientes y boletas.
- `HashMap<String, Integer>` para contar ventas por tipo de boleta.
- Lambdas con `stream().filter()` para la búsqueda y `sorted()` para ordenar el resumen.

**Por qué:** en la entrega final la app maneja muchos elementos; las colecciones y lambdas simplifican buscar, filtrar y agrupar.

---

## 9. Estructura del código

```
CineApp/
├── entrega1/src/           → 7 clases, menú consola, sin arreglos
├── entrega2/src/
│   ├── app/                → Main (menú)
│   ├── modelo/             → clases + jerarquía de boletas + Asiento
│   └── servicio/           → Taquilla (catálogo polimórfico + matriz)
└── entregafinal/src/
    ├── app/                → Main (abre la ventana)
    ├── modelo/             → + Facturable (interfaz) + Reserva
    ├── servicio/           → TaquillaService (toda la lógica)
    ├── excepciones/        → excepciones propias
    ├── persistencia/       → Archivos (guardar/cargar CSV)
    └── interfaz/           → ventana y paneles Swing (FlatLaf)
```

---

## 10. Instrucciones para ejecutar

### Entrega 1
```
cd entrega1/src
javac -encoding UTF-8 *.java
java Main
```

### Entrega 2
```
cd entrega2/src
javac -encoding UTF-8 app/Main.java modelo/*.java servicio/Taquilla.java
java app.Main
```

### Entrega Final (con interfaz gráfica)
```
cd entregafinal
javac -encoding UTF-8 -cp "lib/flatlaf-3.4.1.jar" -d src src/modelo/*.java src/excepciones/*.java src/servicio/*.java src/persistencia/*.java src/interfaz/*.java src/app/Main.java
java -cp "src;lib/flatlaf-3.4.1.jar" app.Main
```

---

## 11. Página de contribuciones

| Integrante | Contribución | Nota acordada (0-5) |
|------------|-------------|---------------------|
| Juan Camilo Castiblanco Forero | Modelado de clases, lógica de negocio, interfaz gráfica, persistencia, documentación y diagrama UML. | 5.0 |

---

_Documento actualizado en cada entrega según lo indicado en la guía del proyecto._
