/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.pokedex_ejercicio;
import java.util.Arrays;
import java.util.Scanner;

/**
 *
 * @author auristar
 */
public class Pokedex_Ejercicio {

    public static void main(String[] args) {
        String[] pokedex = new String[156];
        Arrays.fill(pokedex, "not defined");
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
            
        } while (close!=true);
    }
    
    public static int menu (Scanner sc){
        int op = sc.nextInt();
        
        return op;
    }
     public static void autoPokedex (String[] pokedex) {
        String[] defaultPokemon = {"Victini", "Snivy", "Servine", "Serperior", "Tepig"};
        
        for (int i=0; i<defaultPokemon.length;i++) {
            pokedex[i] = defaultPokemon[i];
            int pokemonNum = i+1;
            System.out.println(pokemonNum + ": -" + pokedex[i]);
        }
    }
    public static void addPokemon (String[] pokedex, Scanner sc) {
        sc.nextLine();
        boolean found = false;
        
        System.out.println("Introduce the name of the Pokemon:");
        String pokemon = sc.nextLine();
        for (int i=0; i< pokedex.length; i++) {
            if (pokedex[i].equalsIgnoreCase(pokemon)) {
                found = true;
                break;
            }
        }
        if (found == false) {
        for (int i=0; i< pokedex.length; i++) {
            if(pokedex[i].equals("not defined")) {
                pokedex[i] = pokemon;
                break;
            }
        }
        System.out.println("Pokemon " + pokemon + " has been added to the Pokedex");
        }
        else System.out.println("The Pokemon is already in the Pokedex");   
    }
    public static void addToPosition (String[] pokedex, Scanner sc) {
        boolean found = false;
        
        System.out.println("Introduce the name of the Pokemon:");
        String pokemon = sc.nextLine();
        System.out.println("Choose the position for your Pokemon:");
        int position = sc.nextInt();
        if (pokedex[position].equals("not defined")) {
            pokedex[position] = pokemon;
        }
        else System.out.println("This position is already occupied");
    }
    public static void deletePokemon (String[] pokedex, Scanner sc) {
        
        System.out.println("Which Pokemon do you want do delete?:");
        String pokemon = sc.nextLine();
        boolean found = false;
        
        for (int i=0; i<pokedex.length;i++) {
            if (pokedex[i].equalsIgnoreCase(pokemon)) {
                pokedex[i] = "not defined";
                found = true;
                break;
            }
        }
        if (found==false) {
            System.out.println("The Pokemon can't be found in the Pokedex");
        } 
    }
    public static void deleteToPosition (String[] pokedex, Scanner sc) {
        
        System.out.println("Which Position do you want to delete?:");
        int position = sc.nextInt();
        
        if (pokedex[position].equals("not defined")) {
            System.out.println("No pokemon detected in the position");
        }
        else {
            pokedex[position] = "not defined";
            System.out.println("Pokemon deleted");
        }
    }
    public static void findPokemon (String[] pokedex, Scanner sc) {
        sc.nextLine();
        int pokemonCount = 0;
        boolean found = false;
        
        System.out.println("Which Pokemon are you searching?");
        String pokemon = sc.nextLine();
        
        for (int i=0; i<pokedex.length; i++) {
            pokemonCount++;
            if(pokedex[i].equals(pokemon)) {
                found = true;
                break;
            }
        }
        if (found==true){
            System.out.println("The pokemon " + pokemon + " is at position " + pokemonCount);
        }
        else System.out.println("Pokemon not found");
    }
    public static void showPokemon (String[] pokedex) {
        int pokemonNum = 0;
        for (int i=0; i< pokedex.length; i++) {
            pokemonNum++;
            if (pokedex[i].equals("not defined")) {
                break;
            }
            else System.out.println(pokemonNum + ": -" + pokedex[i]);
        }
    }
    public static void findToPosition (String[] pokedex, Scanner sc) {
        
        System.out.println("Which position?");
        int position = sc.nextInt();
        
        if (!pokedex[position].equals("not defined")) {
            System.out.println("The Pokemon in the position " + position + " is " + pokedex[position]);
        }
        else System.out.println("No Pokemon found in that position");
        
    }
    public static void countPokemon (String[] pokedex) {
     
        int pokemonSum = 0;
        
        for (int i=0; i< pokedex.length; i++) {
            if (pokedex[i].equals("not defined")) {
                break;
            } else pokemonSum++;
        }
        System.out.println("Pokemon Count: " + pokemonSum);
    }
    public static void hackPokedex (String[] pokedex) {
        Arrays.fill(pokedex, "Ditto");
        System.out.println("Something weird has happened!");
    }
    public static void eraseData (String[] pokedex) {
        Arrays.fill(pokedex, "not defined");
        System.out.println("All pokemons have been erased");
    }
}
