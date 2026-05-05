/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package lab2p1_orlandoavila;
import java.util.Scanner;

public class Lab2P1_OrlandoAvila {

    public static void main(String[] args) {
        Scanner leer = new Scanner(System.in);
        System.out.println("MENU");
        System.out.println("1. - Dividir sin Dividir");
        System.out.println("2. - Suma de numeros");
        System.out.println("3. - Es PRIMO?");
        System.out.println("4. - Salir");
        int opcion = leer.nextInt();
        char cont = 's';
        while (opcion != 4){
            
            if (opcion == 1){
                
                while (cont == 's'){
                    System.out.println("Ingrese el Dividendo");
                    int divide = leer.nextInt();
                    System.out.println("Ingrese el Divisor");
                    int divisor = leer.nextInt();
                    if (divisor > divide){
                        System.out.println("El divisor no puede ser mayor que el dividendo");
                    }else{
                        int contador = 0;
                        int num = 0; //Cuenta cuantas veces cabe el divisor en el dividendo   
                        
                        while (divide >= num+divisor){
                            num = num + divisor;
                            contador = contador+1;
                        }
                        int residuo = divide - num;
                        System.out.println("El cociente es: "+contador);
                        System.out.println("El residuo es: "+residuo);
                        System.out.println("Desea continuar? s/n");
                        cont = leer.next().charAt(0);
                    }
                }//While repite la opcion 1    
            }// Fin de opcion 1
            else{
                if (opcion == 2){
                    while (cont == 's'){
                    System.out.println("Ingrese el numero para sumar sus digitos");
                    int numi = leer.nextInt();
                    int suma = 0;
                    int numi2 = 0;
                    int contas = 0;
                    if (numi > 0){
                        numi2 = numi;
                        while (numi2 > 0){
                            suma = suma + (numi2 % 10);
                            numi2 = numi2 / 10;
                            contas = contas+1;
                        }
                        System.out.println("La suma de los digitos de "+numi+" es: "+suma);
                        System.out.println("Desea continuar? s/n");
                        cont = leer.next().charAt(0);
                    }else{
                        System.out.println("El numero debe ser mayor a 0");
                    }
                    }//While para repetir opcion 2
                }//Fin de opcion 2
                else{
                    if (opcion == 3){
                        while (cont == 's'){
                            System.out.println("Ingrese el numero que desea probar");
                            int nump = leer.nextInt();
    
                            int Primo = 0;
                            if (nump < 2) {
                                Primo = 1;
                            }
                            int i = 2;
                            /*Un ciclo que divide numeros para encontrar si hay division exactas
                            */
                            while (i * i <= nump && Primo == 0) {
                                if (nump % i == 0) {
                                    Primo = 1;
                                }
                                i = i + 1;
                            }
                            if (Primo == 0) {
                                System.out.println("El numero "+ nump + " ES PRIMO");
                            } else {
                                System.out.println("El numero "+nump + " NO ES PRIMO");
                            }
                            System.out.println("Desea continuar? s/n");
                            cont = leer.next().charAt(0);
                        }//Fin while opcion 3
                    }//Fin de opcion 3
                    else{
                        System.out.println("Ingrese un numero de la lista");
                    }//Fin, se imprime opcion invalida. 
                }
            }
            cont = 's';
            System.out.println("MENU");
            System.out.println("1. - Dividir sin Dividir");
            System.out.println("2. - Suma de digitos");
            System.out.println("3. - Es PRIMO?");
            System.out.println("4. - Salir");
            opcion = leer.nextInt();    
        }//Fin del while
        
    }
    
}//Fin de la clase
