package ar.edu.tup.tp8.excepciones;

import ar.edu.tup.tp8.util.Input;
import java.io.*;

public class DemoExcepciones {
    public static void run(){
        while(true){
            System.out.println("\n-- Parte 2: Ejercicios de Excepciones --");
            System.out.println("1) Division segura (ArithmeticException)");
            System.out.println("2) Conversion de cadena a numero (NumberFormatException)");
            System.out.println("3) Lectura de archivo (FileNotFoundException)");
            System.out.println("4) Excepcion personalizada (EdadInvalidaException)");
            System.out.println("5) Try-with-resources (BufferedReader)");
            System.out.println("0) Volver");
            int op = Input.leerInt("> ");
            switch(op){
                case 1: divisionSegura(); break;
                case 2: conversionCadena(); break;
                case 3: lecturaArchivo(); break;
                case 4: excepcionPersonalizada(); break;
                case 5: tryWithResources(); break;
                case 0: return;
                default: System.out.println("Opcion invalida.");
            }
        }
    }

    private static void divisionSegura(){
        int a = Input.leerInt("Ingrese numerador: ");
        int b = Input.leerInt("Ingrese denominador: ");
        try{
            int r = a / b;
            System.out.println("Resultado: " + r);
        }catch(ArithmeticException e){
            System.out.println("Error: no se puede dividir por cero.");
        }
    }

    private static void conversionCadena(){
        String s = Input.leerLinea("Ingrese un numero entero (texto): ");
        try{
            int n = Integer.parseInt(s.trim());
            System.out.println("Entero: " + n);
        }catch(NumberFormatException e){
            System.out.println("Error: el texto no es un entero valido.");
        }
    }

    private static void lecturaArchivo(){
        String ruta = Input.leerLinea("Ruta del archivo: ");
        BufferedReader br = null;
        try{
            br = new BufferedReader(new FileReader(ruta));
            String line;
            while((line = br.readLine()) != null){
                System.out.println(line);
            }
        }catch(FileNotFoundException e){
            System.out.println("Archivo no encontrado: " + e.getMessage());
        }catch(IOException e){
            System.out.println("Error de E/S: " + e.getMessage());
        }finally{
            if(br != null){
                try{ br.close(); }catch(IOException ignored){}
            }
        }
    }

    private static void excepcionPersonalizada(){
        int edad = Input.leerInt("Ingrese edad (0..120): ");
        try{
            validarEdad(edad);
            System.out.println("Edad valida.");
        }catch(EdadInvalidaException e){
            System.out.println("Edad invalida: " + e.getMessage());
        }
    }

    private static void validarEdad(int edad) throws EdadInvalidaException {
        if(edad < 0 || edad > 120){
            throw new EdadInvalidaException("La edad debe estar entre 0 y 120.");
        }
    }

    private static void tryWithResources(){
        String ruta = Input.leerLinea("Ruta del archivo: ");
        try(BufferedReader br = new BufferedReader(new FileReader(ruta))){
            String line;
            while((line = br.readLine()) != null){
                System.out.println(line);
            }
        }catch(IOException e){
            System.out.println("Error leyendo archivo: " + e.getMessage());
        }
    }
}
