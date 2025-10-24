package ar.edu.tup.tp8;

import ar.edu.tup.tp8.util.Input;
import ar.edu.tup.tp8.ecommerce.DemoInterfacesEcommerce;
import ar.edu.tup.tp8.excepciones.DemoExcepciones;

public class MenuPrincipal {
    public static void run(){
        while(true){
            System.out.println("\n=== TP8 - MENU PRINCIPAL ===");
            System.out.println("1) Parte 1 - Interfaces (e-commerce)");
            System.out.println("2) Parte 2 - Ejercicios de excepciones");
            System.out.println("0) Salir");
            int op = Input.leerInt("> ");
            switch(op){
                case 1: DemoInterfacesEcommerce.run(); break;
                case 2: DemoExcepciones.run(); break;
                case 0: System.out.println("Hasta luego!"); return;
                default: System.out.println("Opcion invalida.");
            }
        }
    }
}
