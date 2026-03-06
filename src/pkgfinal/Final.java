package pkgfinal;

import javax.swing.JOptionPane;
import java.io.*;
import java.util.Scanner;

public class Final {

    public static void main(String[] args) {

// MENSAJE INICIAL
        JOptionPane.showMessageDialog(null, "Iniciar Pre-Parcial...");

        
// FILE REPRESENTA EL ARCHIVO 
        File archivo = new File("estudiantes.txt");

        
// 1. OPERACIONES BASICAS
        System.out.println("--- PARTE 1: LEYENDO ARCHIVO ---");
        leerSecuencial(archivo); //LEE EL ARCHIVO LINEA POR LINE

        
// 2. ACCESO DIRECTO A ARCHIVOS
        System.out.println("\n--- PARTE 2: ACCESO DIRECTO ---");
        String lectura = JOptionPane.showInputDialog("Ingrese el numero de estudiante (1 al 4):");

        try { //CONVERTIR EL TEXTO DEL JOPTION EN NUMERO
            int numLinea = Integer.parseInt(lectura);

            if (numLinea >= 1 && numLinea <= 4) { // VALIDAR QUE ESTE EN 1 A 4

                
// LLAMAR AL METODO QUE BUSCA LA LINEA
                accesoDirecto(archivo, numLinea);
         
                
//MENSAJE DE ERROR
            } else {
                System.out.println("Error: El numero " + numLinea + " esta fuera del rango permitido (1-4).");
                JOptionPane.showMessageDialog(null, "Por favor, ingrese un numero entre 1 y 4.");
            }

        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(null, "Error: Debe ingresar un numero entero valido.");
        }

        
// 3. ORDENACION EXTERNA
        System.out.println("\n--- PARTE 3: MEZCLA DIRECTA ---");

// METODO QUE SIMULA COMO SE MEZCLAN BLOQUES ORDENADOS
        simularMezcla();

        
// 4. RECURSIVIDAD
        System.out.println("\n--- PARTE 4: RECURSIVIDAD ---");
        String[] nombres = {"Ana", "Luis", "Marta", "Carlos"};
        int[] notas = {89, 92, 95, 85};

        
// LLAMAR AL METODO PARA OBTENER LOS ESTUDIANTES CON NOTA MAYOR A 90
        String reporte = obtenerReporte(nombres, notas, 0);

        
//MOSTRAR RESULTADOS
        System.out.println("Estudiantes destacados:\n" + reporte);
        JOptionPane.showMessageDialog(null, "Estudiantes con nota >= 90:\n" + reporte);
    }

    
// METODO QUE LEE EL ARCHIVO COMPLETO LINEA POR LINEA
    public static void leerSecuencial(File f) {
        try (Scanner sc = new Scanner(f)) {
            while (sc.hasNextLine()) {

                
//IMPRIME CADA LINEA
                System.out.println(sc.nextLine());
            }
        } catch (Exception e) {
            System.out.println("Error: Asegurate de que el archivo estudiantes.txt este en la carpeta del proyecto.");
        }
    }

    
//METODO QUE BUSCA UNA LINEA ESPECIFICA
    public static void accesoDirecto(File f, int lineaDeseada) {
        try (Scanner sc = new Scanner(f)) {

            int contador = 0; //CONTADOR
            
            
//ENCUENTRA LA LINEA
            boolean encontrada = false; 
            
            
//RECORRER EL ARCHIVO LIEA POR LINEA
            while (sc.hasNextLine()) {
                String texto = sc.nextLine();

                
// SI EL CONTADOR COINCIDE CON LA LINEA
                if (contador == lineaDeseada) {
                    
                    System.out.println("Linea " + lineaDeseada + " encontrada: " + texto);
                    JOptionPane.showMessageDialog(null,
                            "ESTUDIANTE ENCONTRADO (Linea " + lineaDeseada + "):\n\n" + texto,
                            "Resultado de Busqueda",
                            JOptionPane.INFORMATION_MESSAGE);

                    encontrada = true;
                    
                    
//SE TERMINA EL CICLO PORQUE YA SE ENCONTRO LA LINEA
                    break; 
                }
                
                
//AUMENTA EL CONTADOR PARA PASAR A LA SIGUIETE LINEA
                contador++; 
            }
            
            
//MENSAJE CUANDO NO SE ENCONTRO LA LINEA
            if (!encontrada) {
                JOptionPane.showMessageDialog(null, "No se encontro informacion en la línea " + lineaDeseada);
            }
        } catch (Exception e) {
            System.out.println("Error al leer el archivo.");
        }
    }
    
    
//METODO QUE SIMULA UNA MEZCLA DIRECTA -  ORDENACION EXTERNA

    public static void simularMezcla() {
        
        
//SIMULA LA MEZCLA DE LOS BLOQUES ORDENADOS
        System.out.println("Mezclando bloque [10, 30] y [20, 40]...");
        
        
//BLOQUES DESPUES DE ORDENAR
        System.out.println("Resultado ordenado: [10, 20, 30, 40]");
    }
    
    
//METODO QUE BUSCA ESTUDIANTES CON NOTA MAYOR A 90

    public static String obtenerReporte(String[] n, int[] notas, int indice) {
        
        
// CUANDO SE LLEGA AL FINAL DEL ARREGLO
        if (indice == n.length) {
            return "";
        }
        
        
//VARIABLE PARA GUARDAR EL RESULTADO ACTUAL
        String actual = ""; 
        
        
//SI LA NOTA ES MAYOR A 90 SE GUARDA NOMBRE Y NOTA
        if (notas[indice] >= 90) {
            actual = "- " + n[indice] + ": " + notas[indice] + "\n";
        }

//MUESTRA LA PRIMERA PERSONA CON NOTA MAYOR A 90 Y CONTINUA PARA OBTENER LA SIGUIENTE PERSONA
        return actual + obtenerReporte(n, notas, indice + 1);
        
    }
}
