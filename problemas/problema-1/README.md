\# Problema 1: Módulo Financiero de Impuestos Educativos



\## Descripción

Programa en Java que calcula el impuesto aplicable y el total a pagar en la compra de equipo tecnológico, evaluando dos proposiciones lógicas:

\* \*\*p:\*\* ¿El comprador es estudiante acreditado? (`1` = Verdadero, `0` = Falso)

\* \*\*q:\*\* ¿El equipo pertenece al catálogo educativo? (`1` = Verdadero, `0` = Falso)



\## Reglas Lógicas y Tasas Aplicables

\* \*\*Exención Total (0%):\*\* Se aplica cuando ambas proposiciones son verdaderas (p ∧ q).

\* \*\*Impuesto Reducido (8%):\*\* Se aplica cuando únicamente una de las proposiciones es verdadera (p ⊕ q).

\* \*\*Impuesto General (16%):\*\* Se aplica cuando ambas proposiciones son falsas (¬p ∧ ¬q).



\## Instrucciones de Compilación y Ejecución

Desde la terminal ubicada en la raíz del repositorio:



1\. \*\*Compilar el código fuente:\*\*

&#x20;  ```bash

&#x20;  javac problemas/problema-1/src/Problema1.java

&#x20;  ```



2\. \*\*Ejecutar el programa:\*\*

&#x20;  ```bash

&#x20;  java -cp problemas/problema-1/src Problema1

&#x20;  ```



\## Ejemplo de Ejecución

\*\*Entrada:\*\*

```text

Ingresa el precio base del producto : $1000

p: ¿El comprador es estudiante acreditado? (1 = Verdadero / 0 = Falso): 1

q: ¿El equipo es del catalogo educativo? (1 = Verdadero / 0 = Falso): 0

```



\*\*Salida:\*\*

```text

\*\*\*\* DICTAMEN FISCAL Y FINANCIERO \*\*\*\*

Precio Base del equipo: \\$1000.00

Proposición p (estudiante): 1 (Verdadero)

Proposición q (educativo): 0 (Falso)

Política aplicada: Impuesto Reducido (Tasa 8%)

Monto de impuesto: \\$80.00

TOTAL A PAGAR: \\$1080.00

```

