import java.sql.SQLOutput;
import java.util.Scanner;
import java.util.Random;

// catching, pokemon box and bag (swapping and storing pokemon stats properly)

public class PokemonTestFile {
    // Main Method
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        Random rand = new Random();
        PokemonClass[] pokeBag = new PokemonClass[6]; // creating an object array to store pokeBag
        PokemonClass[] pokeBox = new PokemonClass[10];
        // Create an array to store all possible pokemon and their base stats in the beginning,
        // and if they are caught, extract the stats from the array
        PokemonClass[] pokemonList = new PokemonClass[2];

        // Initialize Bulbasaur and Charmander
        pokemonList[0] = new BulbasaurTest("Bulbasaur", 100, 2, 10);
        pokemonList[1] = new CharmanderTest("Charmander", 130, 1, 10);

        // Storing Bulbasaur in the first slot
        pokeBag[0] = pokemonList[0]; // original
        pokeBag[1] = pokemonList[0]; // duplicate
        pokeBag[2] = pokemonList[1]; // charmander

        // Storing Charmander in the first slot box
        pokeBox[0] = pokemonList[1]; // original
        pokeBox[1] = pokemonList[1]; // duplicate


        // duplicating pokemon if there are multiple // must run game from beyond here
        for (int x = 0; x < pokeBag.length; x++) {
            for (int y = x + 1; y < pokeBag.length; y++) {
                if (pokeBag[y] != null && pokeBag[x].pokemonName.equals(pokeBag[y].pokemonName)) {
                    pokeBag[y] = pokeBag[x].deepCopy(); // Create a new copy of the duplicate Pokémon
                }
            }

//        // making each pokemon unique must occur after pokemon objects are duplicated
//        pokeBag[1].pokemonLevel = 3;
        }



        String swapChoice = "";
        String swapOption = "";
        String search = "";
        String catchChoice = "";
        int optionA = 0;
        int optionB = 0;
        boolean gameRunning = true;
        while (gameRunning)
        {
            System.out.println("What would you like to do?");
            System.out.println("1. Open Bag");
            System.out.println("2. Open Box");
            System.out.println("3. Catch Pokemon");
            System.out.println("4. Quit");

            int choice = Integer.parseInt(scan.nextLine());

            switch(choice)
            {
                case 1:
                    // printing out all pokemon in Bag
                    System.out.println("************************\n");
                    for(int i = 0; i < pokeBag.length; i++)
                    {
                        if (pokeBag[i] == null)
                        {
                            break;
                        }
                        System.out.println("Slot " + i + " " + pokeBag[i].pokemonName);

                    }
                    System.out.println("************************\n");
                    System.out.println("Would you like to swap pokemon?");
                    swapChoice = scan.nextLine();

                    if (swapChoice.equals("yes"))
                    {
                        System.out.println("Would you like to swap within the bag or bag to box?");
                        swapOption = scan.nextLine();
                        switch(swapOption)
                        {
                            case "bag":
                                // pokemon swap testing
                                System.out.println("Which Pokemon would you Like to Swap?");
                                optionA = Integer.parseInt(scan.nextLine());
                                System.out.println("Which Pokemon would you Like to Swap? x2");
                                optionB = Integer.parseInt(scan.nextLine());

                                PokemonClass.swapPokemon(pokeBag, optionA, optionB);

                                for(int i = 0; i < pokeBag.length; i++)
                                {
                                    if (pokeBag[i] == null)
                                    {
                                        break;
                                    }
                                    System.out.println("Slot " + i + " " + pokeBag[i].pokemonName);
                                }
                                System.out.println("************************\n");

                                System.out.println("option ended");
                                break;

                            case "bag to box":
                                // pokemon swap testing
                                // printing out all pokemon in Bag
                                for(int i = 0; i < pokeBox.length; i++)
                                {
                                    if (pokeBox[i] == null)
                                    {
                                        break;
                                    }
                                    System.out.println("Slot " + i + " " + pokeBox[i].pokemonName);
                                }

                                System.out.println("Which Pokemon would you Like to Swap?");
                                optionA = Integer.parseInt(scan.nextLine());
                                System.out.println("Which Pokemon would you Like to Swap? x2");
                                optionB = Integer.parseInt(scan.nextLine());

                                PokemonClass.swapBagBoxPokemon(pokeBox, pokeBag, optionA, optionB);
                                System.out.println("Slot " + optionA + ":" + pokeBag[optionA].pokemonName);
                                System.out.println("Slot " + optionB + ":" + pokeBox[optionB].pokemonName);
                                break;

                            default:
                                System.out.println("You did not pick a valid option");
                                break;
                        }
                        break;
                    }
                    else
                    {
                        System.out.println("You did not swap pokemon");
                        break;
                    }

                case 2:
                    // printing out all pokemon in Box
                    System.out.println("************************\n");
                    for(int i = 0; i < pokeBox.length; i++)
                    {
                        if (pokeBox[i] == null)
                        {
                            break;
                        }
                        System.out.println("Slot " + i + " " + pokeBox[i].pokemonName);
                    }
                    System.out.println("************************\n");
                    System.out.println("Would you like to swap pokemon?");
                    swapChoice = scan.nextLine();

                    if (swapChoice.equals("yes"))
                    {
                        System.out.println("Would you like to swap within the box or box to bag?");
                        swapOption = scan.nextLine();
                        switch(swapOption)
                        {
                            case "box":
                                // pokemon swap testing
                                System.out.println("Which Pokemon would you Like to Swap?");
                                optionA = Integer.parseInt(scan.nextLine());
                                System.out.println("Which Pokemon would you Like to Swap? x2");
                                optionB = Integer.parseInt(scan.nextLine());

                                PokemonClass.swapBoxPokemon(pokeBag, optionA, optionB);
                                for(int i = 0; i < pokeBox.length; i++)
                                {
                                    if (pokeBox[i] == null)
                                    {
                                        break;
                                    }
                                    System.out.println("Slot " + i + " " + pokeBox[i].pokemonName);
                                }
                                System.out.println("************************\n");

                                System.out.println("option ended");
                                break;

                            case "box to bag":
                                // pokemon swap testing
                                // printing out all pokemon in box
                                for(int i = 0; i < pokeBag.length; i++)
                                {
                                    if (pokeBag[i] == null)
                                    {
                                        break;
                                    }
                                    System.out.println("Slot " + i + " " + pokeBag[i].pokemonName);
                                }

                                System.out.println("Which Pokemon would you Like to Swap?");
                                optionA = Integer.parseInt(scan.nextLine());
                                System.out.println("Which Pokemon would you Like to Swap? x2");
                                optionB = Integer.parseInt(scan.nextLine());

                                PokemonClass.swapBagBoxPokemon(pokeBox, pokeBag, optionA, optionB);
                                System.out.println("Slot " + optionA + ":" + pokeBag[optionA].pokemonName);
                                System.out.println("Slot " + optionB + ":" + pokeBox[optionB].pokemonName);
                                break;

                            default:
                                System.out.println("You did not pick a valid option");
                                break;
                        }
                        break;
                    }
                    else
                    {
                        System.out.println("You did not swap pokemon");
                        break;
                    }

                case 3: // catching
                    // add rng for catching using a t/f
                    // catching phase
                    // include catching probability
                    // add to bag
                    // open bag and box option
                    System.out.println("Would you like to search for pokemon?");
                    search = scan.nextLine();
                    if (search.equals("yes"))
                    {
                        int pokemonEncounterChance = rand.nextInt(100);
                        {
                            switch (pokemonEncounterChance)
                            {
                                case 1: // make this an if statement (<45 example)
                                case 2:
                                case 3:
                                case 4:
                                case 5:
                                case 6:
                                case 7:
                                case 8:
                                case 9:
                                case 10: // bulbasaur encounter
                                    System.out.println("A wild Bulbasaur appeared! Pokemon HP: " + pokemonList[0].pokemonHealth);
                                    System.out.println("Would you like to catch it?");
                                    catchChoice = scan.nextLine();
                                    if (catchChoice.equals("yes"))
                                    {
                                        if (rand.nextInt(100) < 75)
                                        {
                                            System.out.println("You caught the Bulbasaur!");
                                            PokemonClass.catchPokemon(pokeBox, pokeBag, pokemonList, 0);
                                            break;
                                        }
                                        else
                                        {
                                            System.out.println("You did not catch it.");
                                            break;
                                        }
                                    }

                                case 11:
                                case 12:
                                case 13:
                                case 14:
                                case 15:
                                case 16:
                                case 17:
                                case 18:
                                case 19:
                                case 20: // charmander encounter
                                    System.out.println("A wild Charmander appeared! Pokemon HP: " + pokemonList[1].pokemonHealth);
                                    System.out.println("Would you like to catch it?");
                                    catchChoice = scan.nextLine();
                                    if (catchChoice.equals("yes"))
                                    {
                                        if (rand.nextInt(100) < 75)
                                        {
                                            System.out.println("You caught the Charmander!");
                                            PokemonClass.catchPokemon(pokeBox, pokeBag, pokemonList, 1);
                                            break;
                                        }
                                        else
                                        {
                                            System.out.println("You did not catch it.");
                                            break;
                                        }
                                    }
                                default:
                                    System.out.println("You did not find anything.");
                                    break;

                            }
                        }
                    }

                case 4:
                    System.out.println("goodbye");
                    gameRunning = false;

            }
        }


    }
}

// Class pokemon, which oversees the pokemon types and other pokemon.
// The class pokemon will store all primary pokemon mechanics
// the type classes will store all pokemon movesets of that type
// the pokemon class will store all pokemon stats
class PokemonClass {
    String pokemonName;
    int pokemonHealth;
    int pokemonLevel;
    int pokemonEXP;
    int pokemonMaxEXP = 100;

    // Constructor
    PokemonClass(String pokemonName, int pokemonHealth, int pokemonLevel, int pokemonEXP) {
        this.pokemonName = pokemonName;
        this.pokemonHealth = pokemonHealth;
        this.pokemonLevel = pokemonLevel;
        this.pokemonEXP = pokemonEXP;

        if (pokemonEXP > pokemonMaxEXP) {
            levelUp();
        }
    }


    public void levelUp() {
        this.pokemonEXP = 0;
        this.pokemonMaxEXP += 20;
        this.pokemonLevel++;
        System.out.println(pokemonName + " Leveled up!");
    }


    public PokemonClass deepCopy() {

        PokemonClass copy;
        switch (this.pokemonName) {
            case "Bulbasaur":
                copy = new BulbasaurTest(this.pokemonName, this.pokemonHealth, this.pokemonLevel, this.pokemonEXP);
                break;
            case "Charmander":
                copy = new CharmanderTest(this.pokemonName, this.pokemonHealth, this.pokemonLevel, this.pokemonEXP);
                break;
            // add all other pokemon here
            default:

                throw new IllegalArgumentException("Unknown pokemon type: " + this.pokemonName);
        }


        copy.pokemonName = this.pokemonName;
        copy.pokemonHealth = this.pokemonHealth;
        copy.pokemonLevel = this.pokemonLevel;
        copy.pokemonEXP = this.pokemonEXP;
        // add any other properties to be copied

        return copy;
    }


    // swapping pokemon in slots in pokeBag
    public static void swapPokemon(PokemonClass[] pokeBag, int slotA, int slotB) {
        if (slotA < 0 || slotA >= pokeBag.length || slotB < 0 || slotB >= pokeBag.length) {
            return;
        }

        PokemonClass tempA = null;
        PokemonClass tempB = null;


        if (pokeBag[slotA] != null) {
            tempA = pokeBag[slotA].deepCopy();
        }
        if (pokeBag[slotB] != null) {
            tempB = pokeBag[slotB].deepCopy();
        }


        pokeBag[slotA].pokemonLevel = tempB.pokemonLevel;
        pokeBag[slotA].pokemonHealth = tempB.pokemonHealth;
        pokeBag[slotA].pokemonEXP = tempB.pokemonEXP;
        pokeBag[slotA].pokemonName = tempB.pokemonName;

        pokeBag[slotB].pokemonLevel = tempA.pokemonLevel;
        pokeBag[slotB].pokemonHealth = tempA.pokemonHealth;
        pokeBag[slotB].pokemonEXP = tempA.pokemonEXP;
        pokeBag[slotB].pokemonName = tempA.pokemonName;
    }


    // swapping pokemon in slots within pokeBag
    public static void swapBoxPokemon(PokemonClass[] pokeBox, int a, int b) {
        if (a < 0 || a >= pokeBox.length || b < 0 || b >= pokeBox.length) {
            return; // Invalid slots
        }

        PokemonClass tempA = null;
        PokemonClass tempB = null;

        // Create deep copies if the slots aren't null
        if (pokeBox[a] != null) {
            tempA = pokeBox[a].deepCopy();
        }
        if (pokeBox[b] != null) {
            tempB = pokeBox[b].deepCopy();
        }

        // Perform the swap with the copies
        pokeBox[a] = tempB;
        pokeBox[b] = tempA;
    }

    // swapping pokemon from the bag to box
    public static void swapBagBoxPokemon(PokemonClass[] pokeBox, PokemonClass[] pokeBag, int bagIndex, int boxIndex) {
        if (bagIndex < 0 || bagIndex >= pokeBag.length || boxIndex < 0 || boxIndex >= pokeBox.length) {
            return; // Invalid slots
        }

        PokemonClass tempBag = null;
        PokemonClass tempBox = null;

        // Create deep copies if the slots aren't null
        if (pokeBag[bagIndex] != null) {
            tempBag = pokeBag[bagIndex].deepCopy();
        }
        if (pokeBox[boxIndex] != null) {
            tempBox = pokeBox[boxIndex].deepCopy();
        }

        // Perform the swap with the copies
        pokeBag[bagIndex] = tempBox;
        pokeBox[boxIndex] = tempBag;
    }

    // add catching -0 make a method in pokemon class -- this weekend
//
    public static void catchPokemon(PokemonClass[] pokeBox, PokemonClass[] pokeBag, PokemonClass[] pokemonList, int pokemonIndex) {
        // Create a deep copy of the caught pokemon
        PokemonClass caughtPokemon = pokemonList[pokemonIndex].deepCopy();

        // First try to add to the bag
        boolean addedToBag = false;
        for (int i = 0; i < pokeBag.length; i++) {
            if (pokeBag[i] == null) {
                pokeBag[i] = caughtPokemon;
                addedToBag = true;
                break;
            }
        }

        // If bag is full, add to box
        if (!addedToBag) {
            for (int i = 0; i < pokeBox.length; i++) {
                if (pokeBox[i] == null) {
                    pokeBox[i] = caughtPokemon;
                    break;
                }
            }
        }
    }

    // start graphics and finish home village, route 1 map
    // finish encounter graphics when encountering a pokemon during break;
    // add pokemon moves and attack calculations
    // start battling mechanics

}


class BulbasaurTest extends PokemonClass {
    BulbasaurTest(String pokemonName, int pokemonHealth, int pokemonLevel, int pokemonEXP) {
        super(pokemonName, pokemonHealth, pokemonLevel, pokemonEXP);
    }
}

class CharmanderTest extends PokemonClass {
    CharmanderTest(String pokemonName, int pokemonHealth, int pokemonLevel, int pokemonEXP) {
        super(pokemonName, pokemonHealth, pokemonLevel, pokemonEXP);
    }
}