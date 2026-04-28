package org.example.view;

import java.util.InputMismatchException;
import java.util.Scanner;

public class MenuPrincipal {

    Scanner sc = new Scanner(System.in);
    MenuCRUD menuCrud = new MenuCRUD();
    MenuCitas menuCitas = new MenuCitas();
    MenuConsultas menuConsultas = new MenuConsultas();

    public void iniciar(){
        int opcion = -1;

        do{
            System.out.println("-----CLÍNICA VETERINARIA-----");
            System.out.println("1. Consultas e Historiales.");
            System.out.println("2. Gestión de citas.");
            System.out.println("3. Gestión de la base de datos.");
            System.out.println("0. Salir del programa.");
            try {
                opcion = sc.nextInt();
            } catch (InputMismatchException e) {
                opcion = -1;
            } finally {
                sc.nextLine();
            }

            try {
                switch (opcion) {
                    case 1:
                        menuConsultas.menuConsultas();
                        break;
                    case 2:
                        menuCitas.menuGestionCitas();
                        break;
                    case 3:
                        menuCrud.menuGestion();
                        break;
                    case 0:
                        System.out.println("Saliendo del programa.");
                        break;
                    default:
                        System.out.println("Opción no válida.");
                        break;
                }
            } catch (RuntimeException e) {
                System.out.println("Algo ha salido mal. Vuelve a intentarlo.");
            }

        } while(opcion != 0);
    }
}
