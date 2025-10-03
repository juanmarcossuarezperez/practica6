package practica7;

import java.util.Scanner;

public class Factorial {

    public static void Factorial(int numero,int indice){
        if (indice > 1) {
            int multiplicacion = numero * indice;
            indice--;
            int factorial = multiplicacion * indice;
            System.out.println("factorial: " + factorial);
           

           Factorial(multiplicacion,indice);
        }
   
       }
   
       public static void main(String[] args) {
        Scanner numeroCliente = new Scanner(System.in);
        int numero = numeroCliente.nextInt();
        int numeroMenosUno = numero - 1;
           Factorial(numero,numeroMenosUno);
   
       }
}
