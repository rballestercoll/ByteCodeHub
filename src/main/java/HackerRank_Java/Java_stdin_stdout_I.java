package HackerRank_Java;

/*
La mayoría de los retos de HackerRank requieren leer datos desde stdin
(entrada estándar) y escribir la salida en stdout (salida estándar).

Una forma popular de leer datos desde stdin es usando la clase Scanner y
especificando el flujo de entrada como System.in. Por ejemplo:

    Scanner scanner = new Scanner(System.in);
    String myString = scanner.next();
    int myInt = scanner.nextInt();
    scanner.close();

    System.out.println("myString is: " + myString);
    System.out.println("myInt is: " + myInt);

El código anterior crea un objeto Scanner y lo usa para leer un String y un int.
Después cierra el objeto Scanner porque ya no hay más datos que leer, y escribe
la salida usando System.out.println(String).

Por ejemplo, si la entrada es:
Hi 5

Nuestro código imprimirá:
myString is: Hi
myInt is: 5

De manera alternativa, también puedes usar la clase BufferedReader.

--------------------------------------------------
Tarea
En este reto, debes leer N enteros desde stdin y luego imprimirlos en stdout.
Cada entero debe imprimirse en una nueva línea.
Para facilitar el problema, parte del código ya está proporcionado en el editor.

Formato de entrada:
Habrá N líneas de entrada, y cada línea contendrá un único número entero.

Ejemplo de entrada:
42
100
125

Ejemplo de salida:
42
100
125
*/

import  java.util.Scanner;

public class Java_stdin_stdout_I {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter  th first number: ");
        int a = sc.nextInt();
        System.out.print("Enter th second number: ");
        int b = sc.nextInt();
        System.out.print("Enter th third number: ");
        int c = sc.nextInt();

        System.out.print("The first number is: " + a + "\n");
        System.out.print("The second number is: " + b + "\n");
        System.out.print("The third number is: " + c + "\n");
    }
}
