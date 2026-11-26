/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package com.mycompany.reloj_ejercicio;
import java.util.ArrayList;
import java.util.Scanner;

/**
 *
 * @author auristar
 */
public class Reloj_Ejercicio_ArrayList {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        
        ArrayList<Integer> reloj = new ArrayList<>();
        Scanner sc = new Scanner(System.in);
        boolean exit = false;
        
        do {          
            
            switch (menu(sc)) {
                case 0:
                    System.out.println("Saliendo del Sistema");
                    exit = true;
                    break;
                case 1:
                    
                     break;
                case 3:
                    
                    break;
                case 4:
                    
                    break;
                default:
                    System.out.println("Opcion no valida");
                    break;
            }
            
        } while (!exit);
        
        
        
    }
    public static int menu (Scanner sc) {
        
        System.out.println("Elige una opción 1-4");
        System.out.println();
        System.out.println("1.- Adelantar hora");
        System.out.println("2.- Retrasar hora");
        System.out.println("Adelantar minuto");
        System.out.println("Retrasar minuto");
        System.out.println("-----------------");
        
        int opc = sc.nextInt();
        return opc;
    }
}
