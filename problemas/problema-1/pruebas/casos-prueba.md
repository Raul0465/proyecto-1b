&#x20;Casos de Prueba — Problema 1 (Módulo Financiero de Impuestos Educativos)



A continuación se documentan 10 casos de prueba ejecutados en `Problema1.java` evaluando las proposiciones lógicas `p` (estudiante) y `q` (equipo educativo) y los impuestos correspondientes (0%, 8% y 16%).



| Caso | Precio Base ($) | Proposición p (Estudiante) | Proposición q (Educativo) | Tasa Esperada | Impuesto Esperado ($) | Total Esperado ($) | Salida del Programa | Resultado |

| :--- | :--- | :--- | :--- | :--- | :--- | :--- | :--- | :--- |

| \*\*1\*\* | `1000.00` | `1` (Verdadero) | `1` (Verdadero) | `0%` | `0.00` | `1000.00` | `$1000.00` (Tasa 0%) | Correcto |

| \*\*2\*\* | `1000.00` | `1` (Verdadero) | `0` (Falso) | `8%` | `80.00` | `1080.00` | `$1080.00` (Tasa 8%) | Correcto |

| \*\*3\*\* | `1000.00` | `0` (Falso) | `1` (Verdadero) | `8%` | `80.00` | `1080.00` | `$1080.00` (Tasa 8%) | Correcto |

| \*\*4\*\* | `1000.00` | `0` (Falso) | `0` (Falso) | `16%` | `160.00` | `1160.00` | `$1160.00` (Tasa 16%) | Correcto |

| \*\*5\*\* | `15500.00` | `1` (Verdadero) | `1` (Verdadero) | `0%` | `0.00` | `15500.00` | `$15500.00` (Tasa 0%) | Correcto |

| \*\*6\*\* | `8500.50` | `1` (Verdadero) | `0` (Falso) | `8%` | `680.04` | `9180.54` | `$9180.54` (Tasa 8%) | Correcto |

| \*\*7\*\* | `4200.00` | `0` (Falso) | `1` (Verdadero) | `8%` | `336.00` | `4536.00` | `$4536.00` (Tasa 8%) | Correcto |

| \*\*8\*\* | `2500.00` | `0` (Falso) | `0` (Falso) | `16%` | `400.00` | `2900.00` | `$2900.00` (Tasa 16%) | Correcto |

| \*\*9\*\* | `0.00` | `0` (Falso) | `0` (Falso) | `16%` | `0.00` | `0.00` | `$0.00` (Tasa 16%) | Correcto |

| \*\*10\*\* | `-500.00` | N/A | N/A | Error validación | N/A | N/A | `Error: El precio base no puede ser menor a 0.` | Correcto |

