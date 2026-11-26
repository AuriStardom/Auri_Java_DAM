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
        iniciarReloj (reloj);
        
        do {          
            
            switch (menu(reloj, sc)) {
                case 0:
                    System.out.println("Saliendo del Sistema");
                    exit = true;
                    break;
                case 1:
                    adelantarHora(reloj);
                     break;
                case 2:
                    retrasarHora(reloj);
                    break;
                case 3:
                    adelantarMinuto(reloj);
                    break;
                case 4:
                    retrasarMinuto(reloj);
                    break;
                default:
                    System.out.println("Opcion no valida");
                    break;
            }
            
        } while (!exit);
        
        
        
    }
    public static int menu (ArrayList<Integer> reloj, Scanner sc) {
        
        mostrarReloj (reloj);
        
        System.out.println("Elige una opcion 1-4");
        System.out.println();
        System.out.println("1.- Adelantar hora");
        System.out.println("2.- Retrasar hora");
        System.out.println("3.- Adelantar minuto");
        System.out.println("4.- Retrasar minuto");
        System.out.println("-----------------");
        
        int opc = sc.nextInt();
        return opc;
    }
    public static void mostrarReloj (ArrayList<Integer> reloj) {
        System.out.println("" + reloj.get(0) + reloj.get(1) + ":" + reloj.get(2) + reloj.get(3));
    }
    public static void iniciarReloj (ArrayList<Integer> reloj) {
        for(int i=0; i<4; i++) {
            reloj.add(0);
        }
    }
    public static void adelantarHora (ArrayList<Integer> reloj) {
        
        int hora = (reloj.get(0) * 10 + reloj.get(1));
        hora = (hora+1) % 24;
        reloj.set(0, hora/10);
        reloj.set(1, hora%10);
        
    }
    public static void adelantarMinuto (ArrayList<Integer> reloj) {
        
        int minuto = (reloj.get(2) * 10 + reloj.get(3));
        minuto = (minuto+1) % 60;
        reloj.set(2, minuto/10);
        reloj.set(3, minuto%10);
    }
    public static void retrasarHora (ArrayList<Integer> reloj) {
        int hora = (reloj.get(0) * 10 + reloj.get(1));
        if (hora == 0) {
        hora = 23;
        }
        else hora = (hora-1) % 24;
        reloj.set(0, hora/10);
        reloj.set(1, hora%10);
    }
    public static void retrasarMinuto (ArrayList<Integer> reloj) {
         int minuto = (reloj.get(2) * 10 + reloj.get(3));
        if (minuto == 0) {
            minuto = 59;
        }
        else minuto = (minuto-1) % 60;
        reloj.set(2, minuto/10);
        reloj.set(3, minuto%10);
    }
}
