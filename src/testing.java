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

public class testing extends Application {

    // map player location tracking
    String location = "";

    boolean villageSetting = true;
    boolean route1Setting = false;
    boolean battlePhase = false;

    // Movement variables
    boolean moveLeft = false;
    boolean moveRight = false;
    boolean moveUp = false;
    boolean moveDown = false;

    int x = 64; // Player's x location
    int y = 64; // Player's y location
    int playerSpeed = 3;

    int cellSize = 64;

    int previousX = x;
    int previousY = y;
    String wasInVillage = "";

    int battle_opposingSideX = 550;
    int battle_opposingSideY = 230;


    public void start(Stage primaryStage) {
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
                    pokeBag[y] = pokeBag[x].duplicatePokemon(); // Create a new copy of the duplicate Pokémon
                }
            }

//        // making each pokemon unique must occur after pokemon objects are duplicated
//        pokeBag[1].pokemonLevel = 3;
        }


        // Encounter Screen Setup -- just catching and bag for now
        Group battleRoot = new Group();
        Scene battle = new Scene(battleRoot, 832, 832);
        Rectangle uiBox = new Rectangle(416, 555, 416, 277);
        uiBox.setFill(Color.ROSYBROWN);
        battleRoot.getChildren().add(uiBox);

        // pokemon placeholders
//        Rectangle pikachuHolder = new Rectangle(battle_opposingSideX, battle_opposingSideY, 50, 50);
//        pikachuHolder.setFill(Color.YELLOW);


        // add ui buttons/objects for each option


        // finish the main map all settings, and battle screen

        // Village Scene Setup
        Group villageRoot = new Group();
        Scene village = new Scene(villageRoot, 832, 832);

        // Village Map
        int[][] villageMap = {
                {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0},
                {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 0, 0},
                {0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 0},
                {0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 0, 0},
                {0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 0, 0},
                {0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 0, 0, 0},
                {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0},
                {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0},
                {0, 2, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0},
                {0, 2, 2, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0},
                {0, 2, 2, 2, 0, 0, 0, 0, 0, 0, 0, 0, 0},
                {0, 2, 2, 2, 1, 0, 0, 0, 0, 0, 0, 0, 0},
                {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0}
        };

        // Drawing the village map
        for (int row = 0; row < villageMap.length; row++) {
            for (int col = 0; col < villageMap[0].length; col++) {
                Rectangle r = new Rectangle(col * 64, row * 64, 64, 64);
                if (villageMap[row][col] == 0) {
                    r.setFill(Color.GREEN);
                } else if (villageMap[row][col] == 1) {
                    r.setFill(Color.BLUE);
                } else if (villageMap[row][col] == 2) {
                    r.setFill(Color.RED);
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
//                    case P:
//                        battlePhase = false;
                    case R:  // Assuming R key for running away -- change r key to collision with runaway button, and case enter once buttons are added
                        battlePhase = false;
                        playerSpeed = 3;  // Restore the player's movement speed
                        if (wasInVillage.equals("village")) {
                            primaryStage.setScene(village);
                            x = previousX;
                            y = previousY;
//                            villageRoot.getChildren().add(player);
                        }
                        else if (wasInVillage.equals("route1"))
                        {
                            primaryStage.setScene(route1);
                            x = previousX;
                            y = previousY;
//                            route1Root.getChildren().add(player);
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

        Rectangle player = new Rectangle(x, y, 64, 64);
        villageRoot.getChildren().add(player);

        // Registering key event handlers
        primaryStage.addEventHandler(KeyEvent.KEY_PRESSED, keyPressHandler);
        primaryStage.addEventHandler(KeyEvent.KEY_RELEASED, keyReleaseHandler);

        // Animation timer to update player movement
        AnimationTimer runner = new AnimationTimer() // game loop
        {
            @Override
            public void handle(long now) {


                // Player movement logic
                if (moveLeft) x -= playerSpeed;
                if (moveRight) x += playerSpeed;
                if (moveUp) y -= playerSpeed;
                if (moveDown) y += playerSpeed;


                // Update player position
                player.setX(x);
                player.setY(y);

                if (battlePhase)
                {

                    primaryStage.setScene(battle);

                }


                // Scene transition logic: If the player reaches the bottom edge
                else if (y > 800) {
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

                if (villageSetting)
                {
                    if (row >= 0 && row < villageMap.length && col >= 0 && col < villageMap[0].length) {
                        int tileValue = villageMap[row][col];

                        // Determine the color
                        if (tileValue != 3) {

                            if (tileValue == 0) {
                                System.out.println("Player is standing on a GREEN tile.");
                            } else if (tileValue == 1) {
                                System.out.println("Player is standing on a BLUE tile."); // catching rng -- must be for all maps

                            } else if (tileValue == 2) {
                                System.out.println("Player is standing on a RED tile.");
                            } else {
                                System.out.println("Player is on an UNKNOWN tile.");
                            }

                        } else {
                            System.out.println("Player is out of bounds.");
                        }

                    }

                }

                // adding the catching thing, if rng is rolled then a completely different scene will show up
                else if (route1Setting)
                {
                    if (row >= 0 && row < route1Map.length && col >= 0 && col < route1Map[0].length) {
                        int tileValue = route1Map[row][col];

                        // Determine the color
                        if (tileValue != 3) {

                            if (tileValue == 0) {
                                System.out.println("Player is standing on a GREEN tile.");
                            }
                            else if (tileValue == 1)
                            {
                                // encountering a pokemon in the wild
                                int pokemonEncounterChance = rand.nextInt(1000);

                                // pikachu encounter
                                if (pokemonEncounterChance > 990 && !battlePhase)
                                {
                                    // placeholder
                                    Rectangle pikachuHolder = new Rectangle(battle_opposingSideX, battle_opposingSideY, 100, 150);
                                    pikachuHolder.setFill(Color.YELLOW);
                                    battleRoot.getChildren().add(pikachuHolder);


                                    battlePhase = true;
                                    wasInVillage = "route1";
                                    previousX = x;
                                    previousY = y;
                                    System.out.println("battlephase active: pikachu");
                                    playerSpeed = 0;
                                }

                                // add more pokemon
                                else if (pokemonEncounterChance < 10 && !battlePhase)
                                {
                                    // placeholder
                                    Rectangle bulbasaurHolder = new Rectangle(battle_opposingSideX, battle_opposingSideY, 100, 150);
                                    bulbasaurHolder.setFill(Color.GREEN);
                                    battleRoot.getChildren().add(bulbasaurHolder);


                                    battlePhase = true;
                                    wasInVillage = "route1";
                                    previousX = x;
                                    previousY = y;
                                    System.out.println("battlephase active: pikachu");
                                    playerSpeed = 0;
                                }

                                // add more pokemon below here


                                System.out.println("Player is standing on a BLUE tile."); // catching rng -- if yes, switch to a new screen
                            }

                            else if (tileValue == 2) {
                                System.out.println("Player is standing on a RED tile.");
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