
package programas;

import java.util.Scanner;
public class Operaciones {
   public static void main(String[] args){
       int n1,n2,suma,resta;
       Scanner lectura=new Scanner(System.in);
       //entrada
       System.out.print("Ingresar Número 1:");
       n1=lectura.nextInt();
       System.out.print("Ingresar Número 2:");
       n2=lectura.nextInt();
       //proceso
       suma=n1+n2;
       resta=n1-n2;
       //salida
       System.out.println("La suma de los números es:"+suma);
       System.out.println("La resta de los números es:"+resta);
       
   } 
}
