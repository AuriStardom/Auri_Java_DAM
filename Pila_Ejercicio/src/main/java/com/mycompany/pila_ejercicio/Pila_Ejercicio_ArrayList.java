/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package com.mycompany.pila_ejercicio;
import java.util.ArrayList;
import java.util.Scanner;

/**
 *
 * @author auristar
 */
public class Pila_Ejercicio_ArrayList {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        
        ArrayList<Integer> pila = new ArrayList<>();
        boolean exit = false;
        Scanner sc = new Scanner(System.in);
        
        
        do {            
            
            switch (menu(sc)) {
                
                case 0:
                    System.out.println("Saliendo del programa");
                    exit = true;
                    break;
                case 1:
                    apilar(pila, sc);
                    break;
                case 2:
                    desapilar(pila);
                    break;
                case 3:
                    mostrarPrimero(pila);
                    break;
                case 4:
                    mostrarUltimo(pila);
                    break;
                default:
                    System.out.println("opcion no valida");
            }
            
            
        } while (!exit);
        
    }
    
    public static int menu (Scanner sc) {
        
        System.out.println("Selecciona una opción (1-4) o 0 para salir:");
        System.out.println();
        System.out.println("1.- Apilar");
        System.out.println("2.- Desaplilar");
        System.out.println("3.- Mostrar Primero");
        System.out.println("4.- Mostrar Último");
        System.out.println("-------------------");
        
        int opc = sc.nextInt();
        return opc;
    }
    public static void apilar (ArrayList<Integer> pila, Scanner sc) {
        if (pila.size()<10) {
        System.out.println("Introduzca un numero:");
        int num = sc.nextInt();
        pila.add(num);
        } else System.out.println("La pila está llena");
    }
    public static void desapilar (ArrayList<Integer> pila) {
        if(pila.isEmpty()) {
            System.out.println("La pila está vacia");
        } else pila.remove(pila.size()-1);
    }
    public static void mostrarPrimero (ArrayList<Integer> pila) {
        if(pila.isEmpty()) {
            System.out.println("La pila está vacía");
        } else {
            System.out.println(pila.get(0));
        }
    }
    public static void mostrarUltimo(ArrayList<Integer> pila) {
        if(pila.isEmpty()) {
            System.out.println("La pila está vacía");
        } else {
            System.out.println(pila.get(pila.size()-1));
        
        }
    }
}
