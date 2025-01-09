// Imports
import javafx.application.Application;
import javafx.event.EventHandler;
import javafx.scene.Group;
import javafx.scene.Scene;
import javafx.scene.input.KeyEvent;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import javafx.stage.Stage;
import javafx.animation.AnimationTimer;
import java.util.Random;
import javafx.scene.paint.Color;
import javafx.scene.control.Button;
import javafx.scene.layout.StackPane;
import javafx.scene.text.Font;
import javafx.scene.text.Text;

public class testing extends Application {

    /*
    TODO:
     - Finish Drawing Map - Today *
     - Add a Box - Today/Thursday*
     - Add pokemon swapping - Thursday
     - Add fighting with trainers
     - Add pokemon stats - Friday/Saturday
     - Add fighting moveset - Friday/Saturday
     - Add pokecentre
     - Player spritesheet animations - Thursday
     - Add all menu and ui graphics - Thursday
     - Add dialouge and gyms
     - Add failed to catch pokemon message with delay - Today *


     */

// ******************************************
//                Variables
// ******************************************

    // Map Section Variables
    boolean villageSetting = true;
    boolean route1Setting = false;

    // Scene Transitions
    boolean battlePhase = false;

    // Pokemon Encounter Variables
    public int pokemonEncounterChance = 0;
    int battle_opposingSideX = 550;
    int battle_opposingSideY = 230;
    boolean catchOption = false;
    boolean pokemonOption = false;
    boolean pokemonBagOpen = false;
    int waitingTimer = 0;
    String pokemonNameHolder = "";

    // Movement variables
    boolean moveLeft = false;
    boolean moveRight = false;
    boolean moveUp = false;
    boolean moveDown = false;

    int x = 64; // player x location
    int y = 64; // player y location
    double playerSpeed = 3;

    int cellSize = 64;

    // Player Location Tracking Variables
    int previousX = x;
    int previousY = y;
    String wasInVillage = "";

    public void start(Stage primaryStage) {
        Random rand = new Random();

// ******************************************
//              Pokemon Class
// ******************************************
        // Pokemon Stats and Value Set up
        PokemonClass[] pokeBag = new PokemonClass[6];  // max 6 pokemon
        PokemonClass[] pokeBox = new PokemonClass[10]; // max 10 pokemon in bag.

        PokemonClass[] pokemonList = new PokemonClass[2];

        // This is a list to set up all pokemon and their beginner stats
        pokemonList[0] = new BulbasaurTest("Bulbasaur", 100, 1, 10);
        pokemonList[1] = new CharmanderTest("Charmander", 100, 1, 10);

        // Storing Bulbasaur in the first slot bag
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

        }

// ******************************************
//             Screens & Buttons
// ******************************************

        // Encounter Screen Setup -- just catching and bag for now
        Group battleRoot = new Group();
        Scene battle = new Scene(battleRoot, 832, 832);
        Rectangle uiBox = new Rectangle(416, 555, 416, 277);
        uiBox.setFill(Color.ROSYBROWN);
        battleRoot.getChildren().add(uiBox);


        // bag button option
        Button pokemonButton = new Button();
        pokemonButton.setLayoutX(424);
        pokemonButton.setLayoutY(570);
        pokemonButton.setText("Pokemon");
        pokemonButton.setPrefWidth(200);  // Set preferred width to 150 pixels
        pokemonButton.setPrefHeight(100);
        pokemonButton.setOnAction(e -> pokemonOption = true);
        battleRoot.getChildren().add(pokemonButton);

        // bag close button option
//        Button pokemonCloseButton = new Button();
//        pokemonCloseButton.setLayoutX(604);
//        pokemonCloseButton.setLayoutY(650);
//        pokemonCloseButton.setText("Pokemon");
//        pokemonCloseButton.setPrefWidth(100);  // Set preferred width to 150 pixels
//        pokemonCloseButton.setPrefHeight(50);
//        pokemonCloseButton.setOnAction(e -> pokemonOption = false);



        // Pokemon Bag Screen Setup
        Group pokemonRoot = new Group();
        Scene pokemonBag = new Scene(pokemonRoot, 832, 832);
        Rectangle pokemonBagBorder = new Rectangle(208, 208, 800, 800);
        pokemonBagBorder.setFill(Color.TEAL);
        pokemonRoot.getChildren().add(pokemonBagBorder);

        Group pokeBagRoot = new Group();
        Scene pokemonBagScene = new Scene(pokeBagRoot, 832, 832);
//        Rectangle pokemonBagBorder = new Rectangle(208, 208, 800, 800);
//        pokemonBagBorder.setFill(Color.TEAL);
//        pokemonRoot.getChildren().add(pokemonBagBorder);

// ******************************************
//             Map Section Setup
// ******************************************
        // Village Scene Setup
        Group villageRoot = new Group();
        Scene village = new Scene(villageRoot, 832, 832);

        // Village Map
        int[][] villageMap = {
                {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0},
                {3, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 0, 0},
                {3, 0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 0},
                {3, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 0, 0},
                {0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 0, 0},
                {0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 0, 0, 0},
                {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0},
                {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0},
                {0, 2, 0, 0, 0, 0, 0, 0, 0, 5, 5, 5, 0},
                {0, 2, 2, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0},
                {0, 2, 2, 2, 0, 0, 0, 0, 0, 0, 0, 0, 0},
                {0, 2, 2, 2, 1, 0, 0, 4, 4, 4, 4, 0, 0},
                {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0}
        };

        // Drawing the village map
        for (int row = 0; row < villageMap.length; row++) {
            for (int col = 0; col < villageMap[0].length; col++) {
                Rectangle r = new Rectangle(col * 64, row * 64, 64, 64);
                if (villageMap[row][col] == 0) {
                    r.setFill(Color.GREEN); // walkable path
                } else if (villageMap[row][col] == 1) {
                    r.setFill(Color.BLUE); // grass
                } else if (villageMap[row][col] == 2) {
                    r.setFill(Color.RED); // right block
                } else if (villageMap[row][col] == 3){
                    r.setFill(Color.PURPLE); // left block
                } else if (villageMap[row][col] == 4){
                    r.setFill(Color.DARKCYAN); // down block
                } else if (villageMap[row][col] == 5){
                    r.setFill(Color.CORNFLOWERBLUE); // up block
                }
                villageRoot.getChildren().add(r);
            }
        }

        // Route 1 Scene Setup
        Group route1Root = new Group();
        Scene route1 = new Scene(route1Root, 832, 832);

        // Map for Route 1
        int[][] route1Map = {
                {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0},
                {0, 1, 1, 0, 0, 0, 0, 0, 0, 0, 1, 0, 0},
                {0, 1, 1, 1, 0, 0, 0, 0, 0, 1, 1, 1, 0},
                {0, 1, 1, 1, 0, 0, 0, 0, 1, 1, 1, 0, 0},
                {0, 0, 1, 1, 0, 0, 0, 0, 0, 1, 1, 0, 0},
                {0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 0, 0, 0},
                {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0},
                {0, 0, 0, 0, 0, 2, 2, 0, 0, 0, 0, 0, 0},
                {0, 2, 0, 0, 0, 2, 2, 2, 0, 0, 0, 0, 0},
                {0, 2, 2, 0, 0, 0, 2, 0, 0, 0, 0, 0, 0},
                {0, 2, 2, 2, 0, 0, 0, 0, 0, 0, 0, 0, 0},
                {0, 2, 2, 2, 1, 0, 0, 0, 0, 0, 0, 0, 0},
                {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0}
        };

        // Drawing the route1 map
        for (int row = 0; row < route1Map.length; row++) {
            for (int col = 0; col < route1Map[0].length; col++) {
                Rectangle r = new Rectangle(col * 64, row * 64, 64, 64);
                if (route1Map[row][col] == 0) {
                    r.setFill(Color.GREEN);
                } else if (route1Map[row][col] == 1) {
                    r.setFill(Color.BLUE);
                } else if (route1Map[row][col] == 2) {
                    r.setFill(Color.RED);
                }
                route1Root.getChildren().add(r);
            }
        }

// ******************************************
//         Walking Phase Objects - Overlay
// ******************************************
        // bag button menu option - village
        Button pokemonBagOpenButton1 = new Button();
        pokemonBagOpenButton1.setLayoutX(604);
        pokemonBagOpenButton1.setLayoutY(650);
        pokemonBagOpenButton1.setText("Pokemon");
        pokemonBagOpenButton1.setPrefWidth(100);  // Set preferred width to 150 pixels
        pokemonBagOpenButton1.setPrefHeight(50);
        pokemonBagOpenButton1.setOnAction(e -> {

            pokemonBagOpen = true;
//            x = previousX;
//            y = previousY;

        });
        villageRoot.getChildren().add(pokemonBagOpenButton1);


        // bag button menu option - route1
        Button pokemonBagOpenButton2 = new Button();
        pokemonBagOpenButton2.setLayoutX(604);
        pokemonBagOpenButton2.setLayoutY(650);
        pokemonBagOpenButton2.setText("Pokemon");
        pokemonBagOpenButton2.setPrefWidth(100);  // Set preferred width to 150 pixels
        pokemonBagOpenButton2.setPrefHeight(50);
        pokemonBagOpenButton2.setOnAction(e -> {

            pokemonBagOpen = true;
//            x = previousX;
//            y = previousY;

        });
        route1Root.getChildren().add(pokemonBagOpenButton2);

        // Create and add the Exit button first
        Button pokemonBagCloseButton1 = new Button();
        pokemonBagCloseButton1.setLayoutX(604);
        pokemonBagCloseButton1.setLayoutY(650);
        pokemonBagCloseButton1.setText("Exit");
        pokemonBagCloseButton1.setTextFill(Color.RED);
        pokemonBagCloseButton1.setPrefWidth(100);  // Set preferred width to 150 pixels
        pokemonBagCloseButton1.setPrefHeight(50);

        pokemonBagCloseButton1.setOnAction(e -> {
            // Set the bag to closed
            pokemonBagOpen = false;
            pokemonOption = false;
            // Restore player movement speed
            playerSpeed = 3.0;
            // Transition to the previous scene based on where the player was
            if (wasInVillage.equals("village")) {
                primaryStage.setScene(village);
//                x = previousX;  // Restore player position
//                y = previousY;
            } else if (wasInVillage.equals("route1")) {
                primaryStage.setScene(route1);
//                x = previousX;  // Restore player position
//                y = previousY;
            }
            // add all other map locations here

            // Reset flags related to battle and options

//            pokemonOption = false;
        });

// ******************************************
//        Events (Movement & Clicks)
// ******************************************
        // Key event handlers
        EventHandler<KeyEvent> keyPressHandler = new EventHandler<KeyEvent>() {
            @Override
            public void handle(KeyEvent event) {
                switch (event.getCode()) {
                    case LEFT:
                    case A:
                        moveLeft = true;
                        break;
                    case RIGHT:
                    case D:
                        moveRight = true;
                        break;
                    case UP:
                    case W:
                        moveUp = true;
                        break;
                    case DOWN:
                    case S:
                        moveDown = true;
                        break;
                    case R:  // for running away -- change r key to collision with runaway button, and case enter once buttons are added
                        battlePhase = false;
                        pokemonOption = false;
                        pokemonBagOpen  = false;
                        playerSpeed = 3.0;  // restore the player movement speed
                        if (wasInVillage.equals("village")) {
                            primaryStage.setScene(village);
                            x = previousX;
                            y = previousY;
                        }
                        else if (wasInVillage.equals("route1"))
                        {
                            primaryStage.setScene(route1);
                            x = previousX;
                            y = previousY;
                        }
                        break;
                }
            }
        };

        EventHandler<KeyEvent> keyReleaseHandler = new EventHandler<KeyEvent>() {
            @Override
            public void handle(KeyEvent event) {
                switch (event.getCode()) {
                    case LEFT:
                    case A:
                        moveLeft = false;
                        break;
                    case RIGHT:
                    case D:
                        moveRight = false;
                        break;
                    case UP:
                    case W:
                        moveUp = false;
                        break;
                    case DOWN:
                    case S:
                        moveDown = false;
                        break;
                }
            }
        };

        // Registering key event handlers
        primaryStage.addEventHandler(KeyEvent.KEY_PRESSED, keyPressHandler);
        primaryStage.addEventHandler(KeyEvent.KEY_RELEASED, keyReleaseHandler);

        // Player Hitbox Setup
        Rectangle player = new Rectangle(x, y, 64, 64);
        villageRoot.getChildren().add(player);

        // Animation timer to update player movement
        AnimationTimer runner = new AnimationTimer() // game loop
        {
            @Override
            public void handle(long now) {
                System.out.println("POkemonBag: " + pokemonBagOpen);
                System.out.println("pokemonoption]: " + pokemonOption);
// ******************************************
//    Player Movement & Graphic Overlay
// ******************************************
                // Player movement logic
                if (moveLeft) x -= playerSpeed;
                if (moveRight) x += playerSpeed;
                if (moveUp) y -= playerSpeed;
                if (moveDown) y += playerSpeed;

                System.out.println(waitingTimer);
                // Update player position
                player.setX(x);
                player.setY(y);

// ******************************************
//         Battle Screen & Options
// ******************************************
                // Handling battle phase and catch logic
                if (battlePhase) {
                    pokemonEncounterChance = 0;

                    if (!primaryStage.getScene().equals(battle))
                    {
                        primaryStage.setScene(battle);
                    }

// ******************************************
//                Catching
// ******************************************
                    // Catch logic inside the battle phase check
                    if (catchOption) {
                        pokemonEncounterChance = 0;
                        battleRoot.getChildren().removeIf(node -> node instanceof Text);
                        // draw pokeball placeholder -- animate throwing here

                        // If catchOption is true, check the pokemonNameHolder to determine which pokemon is being caught
                        switch (pokemonNameHolder) {
                            case "bulbasaur": // copy and paste each pokemon case and change values
                                // If the player is trying to catch Bulbasaur
                                if (rand.nextInt(100) < 75) {  // 75% chance success
                                    Text bulbasaurCatchMessage = new Text(500, 500, "You caught Bulbasaur!");
                                    battleRoot.getChildren().add(bulbasaurCatchMessage);

                                    // catching the Pokemon and moving it to the pokeBag
                                    PokemonClass.catchPokemon(pokeBox, pokeBag, pokemonList, 0);
// Debugging
//                                    System.out.println(waitingTimer);
//                                    System.out.println("Battle Phase: " + battlePhase);
//                                    System.out.println("Current Scene: " + primaryStage.getScene());
//                                    System.out.println("Waiting Timer: " + waitingTimer);

                                    waitingTimer = 1;
                                    catchOption = false;
                                    break;
                                }

                                else
                                {
                                    catchOption = false;
                                    battlePhase = false;
                                    System.out.println("You did not catch the Bulbasaur.");
                                    playerSpeed = 3.0;

                                    // reset waitingTimer if the catch failed
                                    waitingTimer = 0;

                                    // return to the previous location
                                    if (wasInVillage.equals("village")) {
                                        if (!primaryStage.getScene().equals(village)) {
                                            primaryStage.setScene(village);
                                        }
                                        x = previousX;
                                        y = previousY;
                                    }
                                    else if (wasInVillage.equals("route1"))
                                    {
                                        if (!primaryStage.getScene().equals(route1))
                                        {
                                            primaryStage.setScene(route1);
                                        }
                                        x = previousX;
                                        y = previousY;
                                    }
                                    break;
                                }

                            case "charmander":
                                if (rand.nextInt(100) < 50) {  // 50% chance of success
                                    waitingTimer = 1;  // Initialize it to 1 so it starts counting

                                    Text charmanderCatchMessage = new Text(500, 500, "You caught Charmander!");
                                    battleRoot.getChildren().add(charmanderCatchMessage);

                                    PokemonClass.catchPokemon(pokeBox, pokeBag, pokemonList, 1);
                                    // Prevent further input during waiting time
                                    catchOption = false;

                                    // Show the message only after a delay (we will do that in the waitingTimer check)
                                    break;
                                } else {
                                    catchOption = false;
                                    battlePhase = false;
                                    System.out.println("You did not catch Charmander.");
                                    playerSpeed = 3.0;  // Restore the player's movement speed

                                    // Reset waitingTimer if the catch failed
                                    waitingTimer = 0;

                                    // Return to the previous location
                                    if (wasInVillage.equals("village")) {
                                        primaryStage.setScene(village);
                                        x = previousX;
                                        y = previousY;
                                    } else if (wasInVillage.equals("route1")) {
                                        primaryStage.setScene(route1);
                                        x = previousX;
                                        y = previousY;
                                    }

                                    break;
                                }


                            // add more cases here for other pokemon


                            default:
                                System.out.println("Unknown Pokémon.");
                                break;
                        }

                        // After the attempt (whether successful or not), reset catchOption and exit battle phase
                        catchOption = false;
                        battlePhase = false;
                    }

// ******************************************
//    Waiting Timer after Pokemon is Caught
// ******************************************
                    if (waitingTimer > 0) {
                        pokemonEncounterChance = 0;
                        // Increment waitingTimer*
                        waitingTimer++;
                        System.out.println("Waiting Timer: " + waitingTimer);
                        System.out.println("Waiting Timer: " + waitingTimer);

                        // After a short delay (e.g., 10 ticks), show the message
                        if (waitingTimer == 1) {
                            // Show the catch message after the delay
                            Text catchMessage = new Text(500, 500, "You caught " + pokemonNameHolder + "!");
                            battleRoot.getChildren().add(catchMessage);
                        }

                        // After the full waiting time (e.g., 20 ticks), end the battle and transition
                        if (waitingTimer > 200) {
                            catchOption = false;
                            battlePhase = false;
                            playerSpeed = 3.0;  // Restore the player's movement speed

                            // Transition to the previous scene (village or route1)
                            if (wasInVillage.equals("village")) {
                                if (!primaryStage.getScene().equals(village)) {
                                    primaryStage.setScene(village);
                                }
                                x = previousX;
                                y = previousY;
                            } else if (wasInVillage.equals("route1")) {
                                if (!primaryStage.getScene().equals(route1)) {
                                    primaryStage.setScene(route1);
                                }
                                x = previousX;
                                y = previousY;
                            }
                            battleRoot.getChildren().removeIf(node -> node instanceof Text);
                            battleRoot.getChildren().removeIf(node -> node instanceof Rectangle);
                            waitingTimer = 0;  // Reset the waitingTimer
                        }
                    }

// ******************************************
//        Displaying Pokemon Bag
// ******************************************
                    if (pokemonOption)
                    {
                        pokemonEncounterChance = 0;
                        if (!primaryStage.getScene().equals(pokemonBag)) {
                            primaryStage.setScene(pokemonBag);
                        }

                        pokemonRoot.getChildren().clear();
                        battleRoot.getChildren().add(pokemonBagCloseButton1);
                        // Re-add the exit button after clearing the root container

//                        pokemonRoot.getChildren().add(pokemonBagCloseButton1);

                        int slotx = 50;

                        for(int i = 0; i < pokeBag.length; i++)
                        {
                            if (pokeBag[i] == null)
                            {
                                Rectangle spriteHolder = new Rectangle(slotx, 300, 64, 64);
                                spriteHolder.setFill(Color.BLACK);
                                pokemonRoot.getChildren().add(spriteHolder);
                                slotx += 70;

                            }
//                            System.out.println("Slot " + i + " " + pokeBag[i].pokemonName);
                            else
                            {
                                switch(pokeBag[i].pokemonName)
                                {
                                    case "Bulbasaur":
                                        Rectangle bulbasaurHolder = new Rectangle(slotx, 300, 64, 64);
                                        bulbasaurHolder.setFill(Color.GREEN);
                                        pokemonRoot.getChildren().add(bulbasaurHolder);
                                        slotx += 70;
                                        break;

                                    case "Charmander":
                                        Rectangle charmanderHolder = new Rectangle(slotx, 300, 64, 64);
                                        charmanderHolder.setFill(Color.RED);
                                        pokemonRoot.getChildren().add(charmanderHolder);
                                        slotx += 70;
                                        break;

                                    default:
                                        break;


                                }
                            }

                        }

                    }
//                    if (!pokemonOption) {
//                        // Clear the root after the bag is closed
//                        pokemonRoot.getChildren().clear();
//
//                        // If battlePhase is true, we want to go back to the battle
//                        if (battlePhase) {
//                            // Transition back to battle phase (ensure battleRoot is updated)
//                            if (!primaryStage.getScene().equals(battle)) {
//                                primaryStage.setScene(battle);
//                            }
//
//                            // If you want to reset or reinitialize battle parameters, do it here.
//                            // e.g., reset some flags or ensure the correct battle screen is shown.
//                        }
//                    }
//                    if (!pokemonOption && battlePhase) {
//                        // Ensure battle continues as intended
//                        battlePhase = true;
//                        // Transition to the battle screen again if not already there
//                        if (!primaryStage.getScene().equals(battle)) {
//                            primaryStage.setScene(battle);
//                        }
//                    }

                    // add fighting option here
                    // add run option here
                }

// ******************************************
//    Opening Pokemon Bag Outside of Battle
// ******************************************
                if (pokemonBagOpen) {
                    pokemonEncounterChance = 0;
                    battlePhase = false;
                    pokemonOption = false;
                    // Clear previous content from pokemonRoot after the scene is set

                    // Set the scene to the Pokemon bag if it's not already the active scene
                    if (!primaryStage.getScene().equals(pokemonBagScene)) {
                        primaryStage.setScene(pokemonBagScene);
                    }
//
                    pokeBagRoot.getChildren().add(pokemonBagCloseButton1);

                    pokeBagRoot.getChildren().clear();
                    // Re-add the exit button after clearing the root container

                    pokeBagRoot.getChildren().add(pokemonBagCloseButton1);


                    int slotx = 50;

                    for (int i = 0; i < pokeBag.length; i++) {
                        if (pokeBag[i] == null) {
                            Rectangle spriteHolder = new Rectangle(slotx, 300, 64, 64);
                            spriteHolder.setFill(Color.BLACK);
                            pokeBagRoot.getChildren().add(spriteHolder);
                            slotx += 70;
                        } else {
                            switch (pokeBag[i].pokemonName) {
                                case "Bulbasaur":
                                    Rectangle bulbasaurHolder = new Rectangle(slotx, 300, 64, 64);
                                    bulbasaurHolder.setFill(Color.GREEN);
                                    pokeBagRoot.getChildren().add(bulbasaurHolder);
                                    slotx += 70;
                                    break;
                                case "Charmander":
                                    Rectangle charmanderHolder = new Rectangle(slotx, 300, 64, 64);
                                    charmanderHolder.setFill(Color.RED);
                                    pokeBagRoot.getChildren().add(charmanderHolder);
                                    slotx += 70;
                                    break;
                                // add more pokemon cases here
                                default:
                                    break;
                            }
                        }
                    }
                }
                if (!pokemonBagOpen) {
                    // Clear the root after the bag is closed
                    pokeBagRoot.getChildren().clear();
                }

// ******************************************
//    Transitioning Between Map Sections
// ******************************************
                 // Scene transition logic: If the player reaches the bottom edge
                if (y > 800) {
                    villageSetting = false;
                    route1Setting = true;
                    primaryStage.setScene(route1);
                    x = 64; // Reset player position
                    y = 16;
                    route1Root.getChildren().add(player);
                }

                else if ((y < 0) && route1Setting) {
                    villageSetting = true;
                    route1Setting = false;
                    primaryStage.setScene(village);
                    x = 64; // Reset player position
                    y = 736;
                    villageRoot.getChildren().add(player);
                }

                int col = x / cellSize;
                int row = y / cellSize;

                // village setup
                if (villageSetting)
                {
                    if (row >= 0 && row < villageMap.length && col >= 0 && col < villageMap[0].length) {
                        int tileValue = villageMap[row][col];

                        // Determine the color
                        if (tileValue != 2 && tileValue != 3 && tileValue != 4 && tileValue != 5) {
                            playerSpeed = 3.0;

                            if (tileValue == 0) {
                                wasInVillage = "village";
                                System.out.println("Player is standing on a GREEN tile.");
                            } else if (tileValue == 1) {
                                wasInVillage = "village";
                                System.out.println("Player is standing on a BLUE tile."); // catching rng -- must be for all maps
                            }
                            else
                            {
                                wasInVillage = "village";
                                System.out.println("Player is on an UNKNOWN tile.");
                            }
                        }
                        else if (tileValue == 2){ // red
                            x = x - 70;
                        }
                        else if (tileValue == 3){ // purple
                            x = x + 3;
                        }
                        else if (tileValue == 4){ // aquamarine
                            y = y - 70;
                        }
                        else if (tileValue == 5){ // lightblue
                            y = y + 3;
                        }

                    }

                }
                // red tile = unable to move right
                // purple tile = unable to move left

                // route 1 setup & catching -- copy and paste this for every catchable route
                else if (route1Setting)
                {
                    if (row >= 0 && row < route1Map.length && col >= 0 && col < route1Map[0].length) {
                        int tileValue = route1Map[row][col];

                        // Determine the color
                        if (tileValue != 3) {

                            if (tileValue == 0) { // grass
                                pokemonEncounterChance = 0;
                                wasInVillage = "route1";
//                                System.out.println("Player is standing on a GREEN tile.");
                            }
                            else if (tileValue == 1) // blue
                            {
                                // encountering a pokemon in the wild
                                pokemonEncounterChance = rand.nextInt(1000);

                                // charmander encounter probability
                                if (pokemonEncounterChance > 998 && !battlePhase)
                                {
                                    // placeholder
                                    Rectangle charmanderHolder = new Rectangle(battle_opposingSideX, battle_opposingSideY, 100, 150);
                                    charmanderHolder.setFill(Color.RED);
                                    battleRoot.getChildren().add(charmanderHolder);

                                    battlePhase = true;
                                    wasInVillage = "route1";
                                    previousX = x;
                                    previousY = y;
                                    System.out.println("battlephase active: charmander");
                                    playerSpeed = 0;
                                    pokemonNameHolder = "charmander";
                                }

                                // add more pokemon
                                else if (pokemonEncounterChance < 3 && !battlePhase)
                                {
                                    // placeholder
                                    Rectangle bulbasaurHolder = new Rectangle(battle_opposingSideX, battle_opposingSideY, 100, 150);
                                    bulbasaurHolder.setFill(Color.GREEN);
                                    battleRoot.getChildren().add(bulbasaurHolder);


                                    battlePhase = true;
                                    wasInVillage = "route1";
                                    previousX = x;
                                    previousY = y;
                                    System.out.println("battlephase active: bulbasaur");
                                    playerSpeed = 0;
                                    pokemonNameHolder = "bulbasaur";
                                }

                                // add more pokemon below here

                            }

                            else if (tileValue == 2) {
                                pokemonEncounterChance = 0;
                                wasInVillage = "route1";
//                                System.out.println("Player is standing on a RED tile.");
                            } else {
                                System.out.println("Player is on an UNKNOWN tile.");
                            }

                        } else {
                            System.out.println("Player is out of bounds.");
                        }

                    }

                }


            }

        };





        runner.start();

        // Set initial scene and show stage
        primaryStage.setTitle("Graphics Testing");
        primaryStage.setScene(village);
        primaryStage.show();
    }
}

