package ar.edu.tup.tp8.util;

import java.util.Scanner;

public class Input {
    private static final Scanner sc = new Scanner(System.in);

    public static String leerLinea(String prompt){
        System.out.print(prompt);
        return sc.nextLine();
    }
    public static int leerInt(String prompt){
        while(true){
            try{
                System.out.print(prompt);
                String s = sc.nextLine().trim();
                return Integer.parseInt(s);
            }catch(Exception e){
                System.out.println("Ingrese un numero entero valido.");
            }
        }
    }
    public static double leerDouble(String prompt){
        while(true){
            try{
                System.out.print(prompt);
                String s = sc.nextLine().trim().replace(',', '.');
                return Double.parseDouble(s);
            }catch(Exception e){
                System.out.println("Ingrese un numero (use punto o coma para decimales).");
            }
        }
    }
}
