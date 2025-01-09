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
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;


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

   */
public class Pokemoney extends Application
{

    Random rand = new Random();
// ******************************************
//                Variables
// ******************************************
    // Map Section Variables
    boolean villageSetting = true;
    boolean route1Setting = false;

    // Movement variables
    boolean moveLeft = false;
    boolean moveRight = false;
    boolean moveUp = false;
    boolean moveDown = false;

    int x = 64; // player x location
    int y = 64; // player y location
    double playerSpeed = 2;

    int cellSize = 32;
    String wasInVillage = "";

    //Player UI Variables - Free Roam
    boolean pokemonBagOpen = false;

    // battle sequence variables
    boolean battlePhase = false;
    boolean pokemonOption = false;
    boolean catchOption = false;
    int battle_opposingSideX = 480;
    int battle_opposingSideY = 180;

    // encounter sequence variables
    public int pokemonEncounterChance = 0;
    int waitingTimer = 0;
    String pokemonNameHolder = "";
    int previousX = x;
    int previousY = y;
    boolean catchMessageShown = false;

    // swapping within bag variables
    boolean swappingBagSlots = false;
    int selectedBagSlotA = -1; // First selected slot
    int selectedBagSlotB = -1;
    boolean waitingForSecondBagSlot = false; // Flag to indicate waiting for the second selection
    boolean bagNeedsUpdate = false;


    public void start(Stage primaryStage) {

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
        // duplicating pokemon if there are multiple // must run game from beyond here -- might have to add in the catching section
        for (int x = 0; x < pokeBag.length; x++) {
            for (int y = x + 1; y < pokeBag.length; y++) {
                if (pokeBag[y] != null && pokeBag[x].pokemonName.equals(pokeBag[y].pokemonName)) {
                    pokeBag[y] = pokeBag[x].deepCopy(); // Create a new copy of the duplicate Pokémon
                }
            }

        }

// ******************************************
//             Map Section Setup
// ******************************************
        // Village Scene Setup
        Group villageRoot = new Group();
        Scene village = new Scene(villageRoot, 672, 672);
        Image villageIMG = new Image("images/littleroot.png");
        ImageView villageBg = new ImageView(villageIMG);
        villageBg.setFitWidth(672);  // Set width to 200px
        villageBg.setFitHeight(672);

        // Village Map
        int[][] villageMap = {
                {5, 5, 5, 5, 5, 5, 5, 5, 3, 3, 0, 0, 0, 2 ,2 ,5 ,5 ,5 ,5 ,5 ,5},
                {3, 5, 5, 5, 5, 5, 5, 5, 5, 5, 0, 0, 0, 5 ,5 ,5 ,5 ,5 ,5 ,5 ,2},
                {3, 3, 5, 3, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0 ,0 ,0 ,0 ,0 ,2 ,2 ,2},
                {5, 3, 5, 3, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0 ,0 ,0 ,0 ,0 ,2 ,5 ,5},
                {3, 3, 0, 0, 4, 4, 4, 0, 0, 0, 0, 0, 0, 0 ,4 ,4 ,4 ,0 ,0 ,2 ,2},
                {3, 3, 0, 2, 2, 2, 4, 3, 0, 0, 0, 0, 0, 2 ,2 ,4 ,3 ,3 ,0 ,2 ,2},
                {3, 3, 0, 2, 2, 2, 4, 3, 0, 0, 0, 0, 0, 2 ,5 ,5 ,5 ,3 ,0 ,2 ,2},
                {0, 3, 0, 2, 5, 5, 5, 3, 0, 0, 0, 0, 0, 2 ,5 ,5 ,5 ,3 ,0 ,2 ,2},
                {0, 3, 0, 5, 5, 5, 5, 5, 0, 0, 0, 0, 0, 5 ,5 ,5 ,5 ,5 ,0 ,2 ,2},
                {0, 3, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0 ,0 ,0 ,0 ,0 ,0 ,2 ,2},
                {0, 3, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0 ,0 ,0 ,0 ,0 ,0 ,2 ,2},
                {0, 3, 0, 0, 4, 4, 4, 4, 4, 4, 0, 0, 0, 0 ,0 ,0 ,0 ,0 ,0 ,2 ,2},
                {0, 3, 0, 0, 4, 4, 4, 4, 4, 4, 0, 0, 0, 0 ,0 ,0 ,0 ,0 ,0 ,2 ,2},
                {3, 3, 0, 0, 2, 2, 3, 3, 3, 3, 0, 0, 0, 0 ,0 ,0 ,0 ,0 ,0 ,2 ,2},
                {3, 3, 0, 0, 2, 2, 3, 3, 3, 3, 0, 0, 0, 0 ,0 ,0 ,0 ,0 ,0 ,2 ,2},
                {3, 3, 0, 0, 5, 5, 5, 5, 5, 5, 0, 0, 0, 0 ,0 ,0 ,0 ,2 ,4 ,2 ,2},
                {3, 3, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0 ,0 ,0 ,0 ,2 ,4 ,2 ,2},
                {3, 3, 4, 3, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0 ,0 ,4 ,4 ,2 ,4 ,2 ,2},
                {3, 3, 4, 3, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0 ,0 ,2 ,2 ,2 ,4 ,2 ,2},
                {3, 3, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4 ,4 ,4 ,4 ,4 ,4 ,2 ,2},
                {4, 4, 4, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0 ,0 ,0 ,4 ,4 ,4 ,4, 2},
        };

        // Drawing the village map
        for (int row = 0; row < villageMap.length; row++) {
            for (int col = 0; col < villageMap[0].length; col++) {
                Rectangle r = new Rectangle(col * 32, row * 32, 32, 32);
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
        villageRoot.getChildren().add(villageBg);


        // Route 1 Map
        Group route1Root = new Group();
        Scene route1 = new Scene(route1Root, 672, 672);
        Image route1IMG = new Image("images/route1.png");
        ImageView route1BG = new ImageView(route1IMG);
        route1BG.setFitWidth(672);  // Set width to 200px
        route1BG.setFitHeight(672);

        int[][] route1Map = {
                {0, 0, 0, 0, 0, 0, 0, 3, 3, 3, 0, 0, 2, 2 ,2 ,2 ,0 ,0 ,0 ,0 ,0},
                {0, 3, 5, 5, 5, 5, 5, 5, 5, 5, 0, 0, 2, 5 ,5 ,5 ,5 ,5 ,5 ,2 ,0},
                {0, 3, 0, 0, 0, 3, 3, 3, 0, 0, 0, 0, 2, 5 ,5 ,5 ,5 ,5 ,0 ,2 ,0},
                {0, 3, 3, 5, 5, 5, 5, 5, 0, 0, 0, 0, 0, 5 ,5 ,5 ,2 ,5 ,0 ,2 ,0},
                {0, 3, 3, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0 ,0 ,2 ,2 ,5 ,5 ,2 ,0},
                {0, 3, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0 ,0 ,2 ,5 ,2 ,5 ,2 ,0},
                {0, 3, 3, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0 ,0 ,0 ,0 ,2 ,5 ,5 ,2},
                {0, 3, 3, 0, 0, 5, 5, 5, 5, 5, 5, 4, 4, 0 ,0 ,0 ,0 ,0 ,0 ,2 ,2},
                {0, 3, 3, 5, 5, 5, 5, 3, 0, 0, 5, 2, 4, 3 ,3 ,0 ,0 ,0 ,0 ,2 ,2},
                {0, 3, 3, 0, 0, 0, 0, 0, 0, 0, 0, 2, 5, 5 ,5 ,0 ,0 ,0 ,0 ,2 ,2},
                {0, 3, 4, 4, 4, 0, 0, 0, 0, 0, 0, 2, 3, 0 ,0 ,0 ,0 ,0 ,0 ,2 ,0},
                {0, 3, 0, 3, 3, 0, 0, 0, 0, 0, 0, 5, 5, 0 ,0 ,0 ,0 ,0 ,0 ,2 ,0},
                {0, 3, 5, 5, 3, 0, 0, 0, 0, 0, 0, 0, 0, 0 ,0 ,0 ,0 ,0 ,0 ,2 ,2},
                {0, 3, 5, 3, 5, 0, 0, 0, 0, 0, 0, 0, 0, 0 ,0 ,0 ,0 ,0 ,0 ,2 ,2},
                {0, 3, 5, 5, 0, 0, 0, 0, 5, 5, 5, 5, 5, 0 ,0 ,0 ,0 ,0 ,0 ,2 ,2},
                {0, 3, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 4, 4 ,0 ,0 ,0 ,2 ,4 ,4 ,2},
                {0, 3, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 2, 3 ,0 ,0 ,0 ,2 ,4 ,4 ,2},
                {0, 3, 4, 1, 1, 0, 0, 0, 0, 0, 0, 0, 2, 3 ,4 ,4 ,4 ,4 ,4 ,2 ,2},
                {0, 3, 3, 1, 1, 0, 0, 0, 0, 0, 0, 0, 2, 4 ,4 ,4 ,4 ,4 ,4 ,2 ,2},
                {0, 3, 4, 4, 4, 4, 4, 4, 4, 4, 0, 0, 2, 4 ,4 ,4 ,4 ,4 ,4 ,4 ,4},
                {0, 3, 4, 4, 4, 0, 0, 3, 3, 3, 0, 0, 2, 2 ,2 ,4 ,0 ,0 ,4 ,4 ,4},
        };

        // Drawing the route1 map
        for (int row = 0; row < route1Map.length; row++) {
            for (int col = 0; col < route1Map[0].length; col++) {
                Rectangle r = new Rectangle(col * 32, row * 32, 32, 32);
                if (route1Map[row][col] == 0) {
                    r.setFill(Color.GREEN); // walkable path
                } else if (route1Map[row][col] == 1) {
                    r.setFill(Color.BLUE); // grass
                } else if (route1Map[row][col] == 2) {
                    r.setFill(Color.RED); // right block
                } else if (route1Map[row][col] == 3){
                    r.setFill(Color.PURPLE); // left block
                } else if (route1Map[row][col] == 4){
                    r.setFill(Color.DARKCYAN); // down block
                } else if (route1Map[row][col] == 5){
                    r.setFill(Color.CORNFLOWERBLUE); // up block
                }
                route1Root.getChildren().add(r);
            }
        }
//        route1Root.getChildren().add(route1BG);

// ******************************************
//                Pokemon Bag
// ******************************************
// Pokemon Bag Scene Setup
        Group pokeBagRoot = new Group();
        Scene pokemonBagScene = new Scene(pokeBagRoot, 672, 672);
        Image pokeBagIMG = new Image("images/pokemonBag.png");
        ImageView pokeBagBG = new ImageView(pokeBagIMG);
        pokeBagBG.setFitWidth(672);  // Set width to 200px
        pokeBagBG.setFitHeight(672);
        pokeBagRoot.getChildren().add(pokeBagBG);

        // Open Pokebag - Village
        Button pokemonBagOpenButton = new Button();
        pokemonBagOpenButton.setLayoutX(600);
        pokemonBagOpenButton.setLayoutY(600);
        pokemonBagOpenButton.setText("Bag");
        pokemonBagOpenButton.setPrefWidth(70);
        pokemonBagOpenButton.setPrefHeight(50);
        pokemonBagOpenButton.setOnAction(e -> {

            pokemonBagOpen = true;

        });
        villageRoot.getChildren().add(pokemonBagOpenButton);

        // Open Pokebag - Route 101
        Button pokemonBagOpenButton2 = new Button();
        pokemonBagOpenButton2.setLayoutX(600);
        pokemonBagOpenButton2.setLayoutY(600);
        pokemonBagOpenButton2.setText("Bag");
        pokemonBagOpenButton2.setPrefWidth(70);
        pokemonBagOpenButton2.setPrefHeight(50);
        pokemonBagOpenButton2.setOnAction(e -> {

            pokemonBagOpen = true;

        });
        route1Root.getChildren().add(pokemonBagOpenButton2);

        // closing the pokemon bag in all routes.
        Button pokemonBagCloseButton = new Button();
        pokemonBagCloseButton.setLayoutX(600);
        pokemonBagCloseButton.setLayoutY(600);
        pokemonBagCloseButton.setText("Exit");
        pokemonBagCloseButton.setTextFill(Color.RED);
        pokemonBagCloseButton.setPrefWidth(70);  // Set preferred width to 150 pixels
        pokemonBagCloseButton.setPrefHeight(50);

        pokemonBagCloseButton.setOnAction(e -> {
            // Set the bag to closed
            pokemonBagOpen = false;
            swappingBagSlots = false;
//            pokemonOption = false;

            playerSpeed = 3.0;

            if (wasInVillage.equals("village")) {
                primaryStage.setScene(village);
            } else if (wasInVillage.equals("route1")) {
                primaryStage.setScene(route1);
            }
            // add all other map locations here

        });
        pokeBagRoot.getChildren().add(pokemonBagCloseButton);

        // swapping buttons
        for (int i = 0; i < pokeBag.length; i++) {
            // Create a button for each slot in the bag
            Button pokeSlotButton = new Button();
            pokeSlotButton.setLayoutX(500);  // X position (adjust as needed)
            pokeSlotButton.setLayoutY(50 + (i * 70));  // Y position for each slot (spacing between slots)
            pokeSlotButton.setPrefWidth(100);  // Set preferred width
            pokeSlotButton.setPrefHeight(50);  // Set preferred height

            // Button action for selecting Pokémon slot for swap
            int finalI = i;  // To use inside lambda expression
            pokeSlotButton.setOnAction(e -> {
                if (waitingForSecondBagSlot) {
                    selectedBagSlotB = finalI;
                    PokemonClass.swapPokemon(pokeBag, selectedBagSlotA, selectedBagSlotB);
                    waitingForSecondBagSlot = false;
                    bagNeedsUpdate = true;  // Set flag to update display
                } else {
                    selectedBagSlotA = finalI;
                    waitingForSecondBagSlot = true;
                }
            });

            // Add slot button to the bag scene (pokeBagRoot)
            pokeBagRoot.getChildren().add(pokeSlotButton);
        }

// ******************************************
//           Fighting/Battlemode
// ******************************************
        Group battleRoot = new Group();
        Scene battle = new Scene(battleRoot, 672, 672);

        // catch button option
        Button catchingButton = new Button();
        catchingButton.setLayoutX(500);
        catchingButton.setLayoutY(570);
        catchingButton.setText("Catch");
        catchingButton.setPrefWidth(100);
        catchingButton.setPrefHeight(50);
        catchingButton.setOnAction(e -> catchOption = true);
        battleRoot.getChildren().add(catchingButton);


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

                    // add here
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
        Rectangle player = new Rectangle(x, y, 32, 32);
        villageRoot.getChildren().add(player);


        AnimationTimer runner = new AnimationTimer() // game loop
        {
            @Override
            public void handle(long now)
            {
//                // duplicating pokemon if there are multiple // must run game from beyond here -- might have to add in the catching section
//                for (int x = 0; x < pokeBag.length; x++) {
//                    for (int y = x + 1; y < pokeBag.length; y++) {
//                        if (pokeBag[y] != null && pokeBag[x].pokemonName.equals(pokeBag[y].pokemonName)) {
//                            pokeBag[y] = pokeBag[x].duplicatePokemon(); // Create a new copy of the duplicate Pokémon
//                        }
//                    }
//
//                }

              pokeBag[1].pokemonLevel = 2;

                System.out.println(waitingTimer);
                System.out.println("POkemon 1 lvl " + pokeBag[0].pokemonLevel);
                System.out.println("Current Scene: " + primaryStage.getScene());
                System.out.println("Waiting Timer: " + waitingTimer);
                System.out.println(catchOption);

                // Player movement logic
                if (moveLeft) x -= playerSpeed;
                if (moveRight) x += playerSpeed;
                if (moveUp) y -= playerSpeed;
                if (moveDown) y += playerSpeed;

                // Update player position
                player.setX(x);
                player.setY(y);

                int col = x / cellSize;
                int row = y / cellSize;

                // ******************************************
                //        Setup for Map Tiles
                // ******************************************
                // Village
                if (villageSetting)
                {
                    primaryStage.setTitle("Littleroot Town");
                    if (row >= 0 && row < villageMap.length && col >= 0 && col < villageMap[0].length) {
                        int tileValue = villageMap[row][col];

                        // Determine the color
                        if (tileValue != 2 && tileValue != 3 && tileValue != 4 && tileValue != 5)
                        {
                            playerSpeed = 3.0;

                            if (tileValue == 0)
                            {
                                wasInVillage = "village";
//                                System.out.println("Player is standing on a GREEN tile.");
                            }
                            else if (tileValue == 1) // add catching rng here
                            {
                                wasInVillage = "village";
                            }
                            else
                            {
                                wasInVillage = "village";
                            }
                        }
                        else if (tileValue == 2){ // red
                            x = x - 32;
                        }
                        else if (tileValue == 3){ // purple
                            x = x + 3;
                        }
                        else if (tileValue == 4){ // aquamarine
                            y = y - 32;
                        }
                        else if (tileValue == 5){ // lightblue
                            y = y + 3;
                        }
                    }
                }

                // route 101
                else if (route1Setting)
                {
                    primaryStage.setTitle("Route 101");
                    if (row >= 0 && row < route1Map.length && col >= 0 && col < route1Map[0].length) {
                        int tileValue = route1Map[row][col];

                        // Determine the color
                        if (tileValue != 2 && tileValue != 3 && tileValue != 4 && tileValue != 5)
                        {
                            playerSpeed = 3.0;

                            if (tileValue == 0)
                            {
                                wasInVillage = "route1";
//                                System.out.println("Player is standing on a GREEN tile.");
                            }
                            else if (tileValue == 1) // add catching rng here -- copy and paste in every single route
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

                                // bulbasaur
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
                        }
                        else if (tileValue == 2){ // red
                            x = x - 32;
                        }
                        else if (tileValue == 3){ // purple
                            x = x + 3;
                        }
                        else if (tileValue == 4){ // aquamarine
                            y = y - 32;
                        }
                        else if (tileValue == 5){ // lightblue
                            y = y + 3;
                        }
                    }
                }
                // add here

                // ******************************************
                //         Map Transitioning
                // ******************************************

//                 village to route 1
                if (y < 0 && villageSetting) {
                    villageSetting = false;
                    route1Setting = true;
                    primaryStage.setScene(route1);
                    y = 670;
                    route1Root.getChildren().add(player);
                }

                else if ((y > 670) && route1Setting) {
                    villageSetting = true;
                    route1Setting = false;
                    primaryStage.setScene(village);
                    x = 416;
                    y = 10;
                    villageRoot.getChildren().add(player);
                }

                // ******************************************
                //                 Bag
                // ******************************************


                if (pokemonBagOpen || swappingBagSlots)
                {
                    if (!primaryStage.getScene().equals(pokemonBagScene)) {
                        primaryStage.setScene(pokemonBagScene);
                        bagNeedsUpdate = true;
                    }

                    if (bagNeedsUpdate)
                    {
                        int sloty = 50;

                        for (int i = 0; i < pokeBag.length; i++) {

                            if (pokeBag[i] == null) {
                                Rectangle backgroundHolder = new Rectangle(50, sloty, 500, 50);
                                backgroundHolder.setFill(Color.WHITE);
                                pokeBagRoot.getChildren().add(backgroundHolder);

                                Rectangle spriteHolder = new Rectangle(70, sloty + 10, 32, 32);
                                spriteHolder.setFill(Color.BLACK); // Default color for empty slot
                                pokeBagRoot.getChildren().add(spriteHolder);


                                Text emptyText = new Text("Empty Slot");
                                emptyText.setFont(Font.font("Arial", 20));
                                emptyText.setFill(Color.BLACK);
                                emptyText.setX(120);
                                emptyText.setY(sloty + 30);
                                pokeBagRoot.getChildren().add(emptyText);

                                sloty += 70;  // Move down for the next slot

                            }
                            else
                            {

                                Rectangle backgroundHolder = new Rectangle(50, sloty, 500, 50);
                                backgroundHolder.setFill(Color.WHITE);
                                pokeBagRoot.getChildren().add(backgroundHolder);

                                Text pokemonTextStats = new Text("Name: " + pokeBag[i].pokemonName +
                                        "   Level: " + pokeBag[i].pokemonLevel +
                                        "   Health: " + pokeBag[i].pokemonHealth);

                                pokemonTextStats.setFont(Font.font("Arial", 20));
                                pokemonTextStats.setFill(Color.BLACK);
                                pokemonTextStats.setX(120);
                                pokemonTextStats.setY(sloty + 30);
                                pokeBagRoot.getChildren().add(pokemonTextStats);


                                Rectangle pokemonSprite = new Rectangle(70, sloty + 10, 32, 32);
                                switch (pokeBag[i].pokemonName) {
                                    case "Bulbasaur":
                                        pokemonSprite.setFill(Color.GREEN);
                                        break;
                                    case "Charmander":
                                        pokemonSprite.setFill(Color.RED);
                                        break;
                                    // add more pokemon here


                                    default:
                                        pokemonSprite.setFill(Color.GRAY);  // default color for unknown Pokemon
                                        break;
                                }
                                pokeBagRoot.getChildren().add(pokemonSprite);

                                sloty += 70;
                            }
                        }
                    }


                }
                if (!pokemonBagOpen) {
                    pokeBagRoot.getChildren().removeIf(node -> !(node instanceof Button || node instanceof ImageView));
                }

                // ******************************************
                //               Battling
                // ******************************************

                if (battlePhase) {
                    pokemonEncounterChance = 0;
                    playerSpeed = 0;

                    if (!primaryStage.getScene().equals(battle)) {
                        primaryStage.setScene(battle);
                    }

                    if (catchOption)
                    {
                        pokemonEncounterChance = 0;
                        battleRoot.getChildren().removeIf(node -> node instanceof Text);

                        // if catchOption is true check the pokemonNameHolder to determine which pokemon is being caught
                        switch (pokemonNameHolder) {
                            case "bulbasaur":
                                if (rand.nextInt(100) < 75) {  // 50% chance success
                                    PokemonClass.catchPokemon(pokeBox, pokeBag, pokemonList, 0);
                                    waitingTimer = 1;
                                    catchOption = false;
                                    break;
                                } else {

                                    catchOption = false;
                                    battlePhase = false;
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
                                    } else if (wasInVillage.equals("route1")) {
                                        if (!primaryStage.getScene().equals(route1)) {
                                            primaryStage.setScene(route1);
                                        }
                                        x = previousX;
                                        y = previousY;
                                    }
                                    break;
                                }

                            case "charmander":
                                if (rand.nextInt(100) < 75) {  // 50% chance of success

                                    PokemonClass.catchPokemon(pokeBox, pokeBag, pokemonList, 1);
                                    // Prevent further input during waiting time
                                    catchOption = false;
                                    waitingTimer = 1;  // Initialize it to 1 so it starts counting
                                    // Show the message only after a delay (we will do that in the waitingTimer check)
                                    break;
                                } else {

                                    catchOption = false;
                                    battlePhase = false;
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

//                         After the attempt (whether successful or not), reset catchOption and exit battle phase
//                        catchOption = false;
//                        battlePhase = false;
                    }

                    if (waitingTimer > 0) {
                        pokemonEncounterChance = 0;
                        // Increment waitingTimer*
                        waitingTimer++;
                        // After a short delay (e.g., 10 ticks), show the message
                        if (waitingTimer == 10 && !catchMessageShown)
                        {
                            // Show the catch message after the delay
                            Text catchMessage = new Text(500, 500, "You caught " + pokemonNameHolder + "!");
                            battleRoot.getChildren().add(catchMessage);
                            catchMessageShown = true;
                        }

                        // After the full waiting time (e.g., 20 ticks), end the battle and transition
                        else if (waitingTimer > 200)
                        {
                            pokemonEncounterChance = 0;
                            catchOption = false;
                            battlePhase = false;
                            playerSpeed = 3.0;
                            waitingTimer = 0;
                            catchMessageShown = false;

                            // Restore the player's movement speed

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
                            waitingTimer = 0; // Reset the waitingTimer
                        }
                        else if (waitingTimer < 1)
                        {
                            waitingTimer = 0;
                            catchOption = false;
                            battlePhase = false;
                            playerSpeed = 3.0;
                        }
                    }

                }

                if (!battlePhase)
                {
                    battleRoot.getChildren().removeIf(node -> !(node instanceof Button || node instanceof ImageView));
                }



                // add here


            }
        };














        runner.start();

        // Set initial scene and show stage
        primaryStage.setTitle("Graphics Testing");
        primaryStage.setScene(village);
        primaryStage.show();


    }

    // add methods here ig
}


