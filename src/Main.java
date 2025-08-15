import org.binaryminds.controller.*;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int opcion;

        System.out.println("--------------------------------SISTEMA DE EJERCICIOS----------------------------");
        System.out.println("Bienvenido al sistema de ejercicios, seleccione una opcion: ");
        System.out.println("1.Identificar numero par o impar");
        System.out.println("2.Numero primo");
        System.out.println("3.Adivinar numero");
        System.out.println("4.Lista de tareas");
        System.out.println("5.Agenda de contactos");
        opcion=scanner.nextInt();

        switch (opcion){
            case 1:
                Ejercicios uno = new Ejercicios();
                break;
            case 2:

                break;
            case 3:
                break;
            case 4:
                break;
            case 5:
                break;

        }

    }
}