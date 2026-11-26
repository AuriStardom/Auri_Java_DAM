/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.simulacro_taquillas;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Scanner;


/**
 *
 * @author auristar
 */
public class Simulacro_Taquillas {

    public static void main(String[] args) {
        // establecer valores de array
        ArrayList<Integer> taquillas = new ArrayList<>();
        int opc=0;
        Scanner sc = new Scanner(System.in);
        boolean exit = false;
        
        for (int i=0; i < 10; i++) {
            taquillas.add(0);
        }
        
        do {
            switch (menu(sc)) {
                case 1:
                    System.out.println("Por favor elija una taquilla 1-10");
                    int taquillaNum;
                    taquillaNum = sc.nextInt();
                    usarTaquilla(taquillas, taquillaNum);
                    break;
                case 2:
                    
                    break;
                case 3:
                    mostrar(taquillas);
                    break;
                case 4:
                   
                    break;
                case 5:
                    vaciar(taquillas);
                    exit=true;
                    break;
                    
                default: System.out.println("Opcion no valida");
            }
            
        } while (!exit);
        
        
    }
    
    public static int menu (Scanner sc) {
        
        System.out.println("1.- Usar Taquilla");
        System.out.println("2.- Liberar Taquilla");
        System.out.println("3.- Mostrar estado de las taquillas");
        System.out.println("4.- Calcular total de ocupación");
        System.out.println("5.- Salir del menú");
        System.out.println("Selecciona una opción 1-5");
        
        int op = sc.nextInt();
        return op;
    }
    public static boolean usarTaquilla (ArrayList<Integer> taquillas, int taquillaNum) {
        
        if (taquillas.get(taquillaNum)==1) {
            System.out.println("ocupada");
            return false;
        } else {
            taquillas.set(taquillaNum, 1);
            System.out.println("reservada");
            return true;
        }
        
        
    }
    public static void mostrar (ArrayList<Integer> taquillas) {
        taquillas.set(3,1); //validación para comprobar que funciona
        System.out.println("VESTUARIO \n");
        for (int i = 0; i < taquillas.size(); i++) {
            if (taquillas.get(i)==0) {
                System.out.print("disponible, ");
            }
            else {
                System.out.print("en uso, ");
            }
        }
    }
    public static void vaciar (ArrayList<Integer> taquillas) {
        taquillas.clear();
                    
        System.out.println("antes"); //validación para que no se imprima nada despues del vaciado
        for (Integer taquilla : taquillas) {
        System.out.println(taquilla + ",");
        }
    }
    
    
}
