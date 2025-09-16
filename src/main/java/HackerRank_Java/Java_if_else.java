package HackerRank_Java;

/*
En este reto, se pone a prueba tu conocimiento del uso de sentencias condicionales
if-else para automatizar procesos de toma de decisiones.

--------------------------------------------------
Tarea
Dado un número entero n, realiza las siguientes acciones condicionales:

- Si n es impar, imprime "Weird".
- Si n es par y está en el rango inclusivo de 2 a 5, imprime "Not Weird".
- Si n es par y está en el rango inclusivo de 6 a 20, imprime "Weird".
- Si n es par y mayor que 20, imprime "Not Weird".

Completa el código base proporcionado en tu editor para imprimir si el número es
"weird" o no.

--------------------------------------------------
Formato de entrada:
Una única línea que contiene un número entero positivo n.

Restricciones:
(El enunciado no especifica restricciones numéricas adicionales).

--------------------------------------------------
Formato de salida:
Imprime "Weird" si el número cumple las condiciones para ser considerado extraño;
en caso contrario, imprime "Not Weird".

--------------------------------------------------
Ejemplo de entrada 0:
3

Ejemplo de salida 0:
Weird

Explicación:
El caso de prueba 0 es impar, y los números impares son "Weird",
por lo que se imprime "Weird".

--------------------------------------------------
Ejemplo de entrada 1:
24

Ejemplo de salida 1:
Not Weird

Explicación:
El caso de prueba 1 es par y mayor que 20, por lo que NO es "Weird".
Así que se imprime "Not Weird".
*/


import java.util.Scanner;

public class Java_if_else {
    public static void main(String args[]) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int n = input.nextInt();

        if (n % 2 != 0) {
            System.out.println("Weird");
        }else if (n % 2 == 0 && n >= 2 && n <= 5) {
            System.out.println("Not Weird");
        }else if (n % 2 == 0 && n >= 6 && n <= 20) {
            System.out.println("Weird");
        }else {
            System.out.println("Not Weird");
        }
    }
}



/*
PRIMERAMENTE ABORDÉ ESTE EJERCICIO ACIENDOLO TODO SOBRE:
IF...
IF...
IF...

Sin embargo la forma correcta, tanto por diseño como por complejidad es mejor hacerlo como ha quedado
 */