package org.binaryminds.controller;
import java.util.Scanner;

public class Ejercicios {

    public int Ejercicio(int a){

        Scanner scanner = new Scanner(System.in);

        int numeroSolicitado=a;



        System.out.println("ingrese un numero para verificar si es par o impar");
        numeroSolicitado=scanner.nextInt();

        if (numeroSolicitado %2==0){
            System.out.println("El numero: " + numeroSolicitado + " es par");

        }else {
            System.out.println("El numero: " + numeroSolicitado + " es impar " );
        }
        return numeroSolicitado;
    }

    public int Ejercicio2(int numeroPrimo){

    }

    public int Ejercicio3(int numeroGrado){
        int numeroGrados=numeroGrado;
        int opcion;
        System.out.println("Bienvenido a conversion de grados");
        System.out.println("Seleccione una conversion: ");
        System.out.println("1.Celcius a farenheint");
        System.out.println("2.farenheit a celcius");

        switch ()
    }

}
