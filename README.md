# Métodos Numéricos: Euler y Runge-Kutta (RK4)

Programas en Java que resuelven ecuaciones diferenciales ordinarias con condición inicial y comparan el resultado con la solución exacta.

## Contenido

| Clase | Ecuación | Solución exacta |
|---|---|---|
| MetodoEuler | y' = x − y, y(0) = 1 | y = x − 1 + 2e^(−x) |
| MetodoRungeKutta | y' = x + y, y(0) = 1 | y = 2e^x − x − 1 |

Parámetros: x0 = 0, h = 0.1, xFinal = 0.3 (se puede cambiar h a 0.05 o 0.01).

## Salida

Cada programa muestra una tabla con n, x_n, y_n, y_exacta y el error absoluto.

## Ejecución

Abrir el proyecto en NetBeans y ejecutar la clase deseada.

*Autora:* Yamilet Cardeña López
