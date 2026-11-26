/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package com.mycompany.pokedex_ejercicio;
import java.util.ArrayList;
import java.util.Scanner;

/**
 *
 * @author Auri
 */
public class Pokedex_Ejercicio_ArrayList {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        
        
        ArrayList<String> pokedex = new ArrayList<>();
        int opc=0;
        Scanner sc = new Scanner(System.in);
        boolean close = false;
        
        do {            
            
            System.out.println("-----------------");
            System.out.println("Pokedex Generation V");
            System.out.println("");
            System.out.println("1. Fill Pokedex Auto");
            System.out.println("2. Add Pokemon");
            System.out.println("3. Add Pokemon at position n");
            System.out.println("4. Delete Pokemon");
            System.out.println("5. Delete Pokemon at position n");
            System.out.println("6. Find Pokemon");
            System.out.println("7. Show all Pokemon");
            System.out.println("8. Get Pokemon at position n");
            System.out.println("9. Count Pokemon");
            System.out.println("10. Hack Pokedex");
            System.out.println("11. Erase Pokedex info");
            System.out.println("12. Exit");
            System.out.println("-----------------");
            
            opc=menu(sc);
                        switch (opc) {
                
                case 1:
                    autoPokedex (pokedex);
                    break;
                case 2:
                    addPokemon (pokedex, sc);
                    break;
                case 3:
                    addToPosition (pokedex, sc);
                    break;
                case 4:
                    deletePokemon (pokedex, sc);
                    break;
                case 5:
                    deleteToPosition (pokedex, sc);
                    break;
                case 6:
                    findPokemon (pokedex, sc);
                    break;
                case 7:
                    showPokemon (pokedex);
                    break;
                case 8:
                    findToPosition (pokedex, sc);
                    break;
                case 9:
                    countPokemon (pokedex);
                    break;
                case 10:
                    hackPokedex (pokedex);
                    break;
                case 11:
                    eraseData (pokedex);
                    break;
                case 12:
                    close = true;
                    break;
                    
                default:
                    System.out.println("Option not valid");
            }
        } while (!close);
        
        
    }
    public static int menu (Scanner sc){
        int op = sc.nextInt();
        
        return op;
    }
     public static void autoPokedex (ArrayList<String> pokedex) {
        pokedex.clear();
        ArrayList<String> defaultPokemon = new ArrayList<>();
        defaultPokemon.add("Victini");
        defaultPokemon.add("Snivy");
        defaultPokemon.add("Servine");
        defaultPokemon.add("Serperior");
        defaultPokemon.add("Tepig");
        
        
        for (int i=0; i<defaultPokemon.size();i++) {
            pokedex.add(defaultPokemon.get(i));
            int pokemonNum = i+1;
            System.out.println(pokemonNum + ": -" + pokedex.get(i));
        }
    }
    public static void addPokemon (ArrayList<String> pokedex, Scanner sc) {
        sc.nextLine();
        boolean found = false;
        
        System.out.println("Introduce the name of the Pokemon:");
        String pokemon = sc.nextLine();
        for (int i=0; i< pokedex.size(); i++) {
            if (pokedex.get(i).equalsIgnoreCase(pokemon)) {
                found = true;
                break;
            }
        }
        if (!found) {
                pokedex.add(pokemon);
        System.out.println("Pokemon " + pokemon + " has been added to the Pokedex");
    }  else System.out.println("The Pokemon is already in the Pokedex");   
    }    
    public static void addToPosition (ArrayList<String> pokedex, Scanner sc) {
        boolean found = false;
        sc.nextLine();
        System.out.println("Introduce the name of the Pokemon:");
        String pokemon = sc.nextLine();
        System.out.println("Choose the position for your Pokemon:");
        int position = sc.nextInt();
        if (position>=0 && position <= pokedex.size()) {
            pokedex.add(position, pokemon);
            System.out.println("Pokemon " + pokemon + "added at position" + position);
        }
        else System.out.println("This position is already occupied");
    }
    public static void deletePokemon (ArrayList<String> pokedex, Scanner sc) {
        
        System.out.println("Which Pokemon do you want do delete?:");
        String pokemon = sc.nextLine();
        boolean found = false;
        
        for (int i=0; i<pokedex.size();i++) {
            if (pokedex.get(i).equalsIgnoreCase(pokemon)) {
                pokedex.remove(i);
                found = true;
                break;
            }
        }
        if (found==false) {
            System.out.println("The Pokemon can't be found in the Pokedex");
        } 
    }
    public static void deleteToPosition (ArrayList<String> pokedex, Scanner sc) {
        
        System.out.println("Which Position do you want to delete?:");
        int position = sc.nextInt();
        
        if (position>=0 && position <= pokedex.size()) {
            pokedex.remove(position);
            System.out.println("Pokemon deleted");
        }
        else {
             System.out.println("No pokemon detected in the position");
        }
    }
    public static void findPokemon (ArrayList<String> pokedex, Scanner sc) {
        sc.nextLine();
        int pokemonCount = 0;
        boolean found = false;
        
        System.out.println("Which Pokemon are you searching?");
        String pokemon = sc.nextLine();
        
        for (int i=0; i<pokedex.size(); i++) {
            pokemonCount++;
            if(pokedex.get(i).equals(pokemon)) {
                found = true;
                break;
            }
        }
        if (found==true){
            System.out.println("The pokemon " + pokemon + " is at position " + pokemonCount);
        }
        else System.out.println("Pokemon not found");
    }
    public static void showPokemon (ArrayList<String> pokedex) {
            if (pokedex.isEmpty()) {
                System.out.println("Pokedex is empty");
                return;
            }
        int pokemonNum = 0;
        for (int i=0; i< pokedex.size(); i++) {
            pokemonNum++;

            System.out.println(pokemonNum + ": -" + pokedex.get(i));
        }
    }
    public static void findToPosition (ArrayList<String> pokedex, Scanner sc) {
        if (pokedex.isEmpty()) {
                System.out.println("Pokedex is empty");
                return;
        }
        System.out.println("Which position?");
        int position = sc.nextInt();
        
        if (position >=0 && position < pokedex.size()) {
            System.out.println("The Pokemon in the position " + position + " is " + pokedex.get(position));
        }
        else System.out.println("No Pokemon found in that position");
        
    }
    public static void countPokemon (ArrayList<String> pokedex) {
        System.out.println("Pokemon Count: " + pokedex.size());
    }
    public static void hackPokedex (ArrayList<String> pokedex) {
        pokedex.clear();
        for (int i=0; i<100; i++) {
            pokedex.add("Ditto");
        }
        System.out.println("Something weird has happened!");
    }
    public static void eraseData (ArrayList<String> pokedex) {
        pokedex.clear();
        System.out.println("All pokemons have been erased");
    }
    
}
