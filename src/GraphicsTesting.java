//import javafx.application.Application;
//import javafx.event.EventHandler;
//import javafx.scene.Group;
//import javafx.scene.Scene;
//import javafx.scene.input.KeyCode;
//import javafx.scene.input.KeyEvent;
//import javafx.scene.paint.Color;
//import javafx.scene.shape.Circle;
//import javafx.scene.shape.Rectangle;
//import javafx.stage.Stage;
//import javafx.animation.AnimationTimer;
//
//public class GraphicsTesting extends Application {
//    int x = 64; // user x location
//    int y = 64;
//    int playerSpeed = 1;
//
//    int cellSize = 64;
//
//    boolean moveLeft = false;
//    boolean moveRight = false;
//    boolean moveUp = false;
//    boolean moveDown = false;
//
//
//    // map: use cell size to detect the pixel/location of the character, if a certain pixel is hit, such as 2 for grass, then it would run a certain code.
//    @Override
//    public void start(Stage primaryStage) {
//
//        Group root = new Group();
//
//
//        int[][] map = {{0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0},
//                {0, 1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0},
//                {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0},
//                {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0},
//                {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0},
//                {0, 0, 0, 0, 0, 0, 0, 0, 2, 0, 0, 0, 0},
//                {0, 0, 0, 0, 0, 0, 0, 0, 2, 0, 0, 0, 0},
//                {0, 0, 0, 0, 0, 0, 0, 0, 2, 0, 0, 0, 0},
//                {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0},
//                {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0},
//                {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0},
//                {0, 0, 0, 0, 1, 0, 0, 0, 0, 0, 0, 0, 0},
//                {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0}};
//
//        for (int row = 0; row < map.length; row++) {
//            for (int col = 0; col < map[0].length; col++) {
//                Rectangle r = new Rectangle(col * 64, row * 64, 64, 64);
//                if (map[row][col] == 0) {
//                    r.setFill(Color.GREEN);
//                } else if (map[row][col] == 1) {
//                    r.setFill(Color.BLUE);
//                } else if (map[row][col] == 2) {
//                    r.setFill(Color.RED);
//                }
//                root.getChildren().add(r);
//            }
//        }
//
//        Rectangle rectangle = new Rectangle(x, y, 64, 64);
//        root.getChildren().add(rectangle);
//        System.out.println("gaasdasdy");
//
//        Scene scene = new Scene(root, 832, 832);
//
//        AnimationTimer runner = new AnimationTimer() // use this for animating sprites
//        {
//            @Override
//            public void handle(long now) {
//                int playerX = x;
//                int playerY = y;
//
//                if (moveLeft) {
//                    x = x - playerSpeed;
//                    rectangle.setX(x);
//                }
//                if (moveRight) {
//                    x = x + playerSpeed;
//                    rectangle.setX(x);
//                }
//                if (moveUp) {
//                    y = y - playerSpeed;
//                    rectangle.setY(y);
//                }
//                if (moveDown) {
//                    y = y + playerSpeed;
//                    rectangle.setY(y);
//                }
//
//                // Calculate the tile the player is standing on
//                int col = x / cellSize;
//                int row = y / cellSize;
//
//
//                // this is where to initiliize the specific mechanics
//                // Ensure indices are within bounds
//                if (row >= 0 && row < map.length && col >= 0 && col < map[0].length) {
//                    int tileValue = map[row][col];
//
//                    // Determine the color
//                    if (tileValue != 2) {
//                        x = playerX;
//                        y = playerY;
//                        rectangle.setX(x);
//                        rectangle.setY(y);
//
//                        if (tileValue == 0) {
//                            System.out.println("Player is standing on a GREEN tile.");
//                        } else if (tileValue == 1) {
//                            System.out.println("Player is standing on a BLUE tile.");
//                        } else if (tileValue == 2) {
//                            System.out.println("Player is standing on a RED tile.");
//                        } else {
//                            System.out.println("Player is on an UNKNOWN tile.");
//                        }
//
//                    } else {
//                        System.out.println("Player is out of bounds.");
//                    }
//
//
//                }
//            }
//        };
//
//        EventHandler<KeyEvent> keyPressHandler = new EventHandler<KeyEvent>() {
//
//            @Override
//            public void handle(KeyEvent event) {
//                switch (event.getCode()) {
//                    case LEFT:
//                    case A:
//                        moveLeft = true;
//                        break;
//                    case RIGHT:
//                    case D:
//                        moveRight = true;
//                        break;
//                    case UP:
//                    case W:
//                        moveUp = true;
//                        break;
//                    case DOWN:
//                    case S:
//                        moveDown = true;
//                        break;
//
//                }
//d
//            }
//        };
//        scene.setOnKeyPressed(keyPressHandler);
//
//        EventHandler<KeyEvent> keyReleaseHandler = new EventHandler<KeyEvent>() {
//            @Override
//            public void handle(KeyEvent event) {
//                switch (event.getCode()) {
//                    case LEFT:
//                    case A:
//                        moveLeft = false;
//                        break;
//                    case RIGHT:
//                    case D:
//                        moveRight = false;
//                        break;
//                    case UP:
//                    case W:
//                        moveUp = false;
//                        break;
//                    case DOWN:
//                    case S:
//                        moveDown = false;
//                        break;
//
//                }
//            }
//        };
//        scene.setOnKeyReleased(keyReleaseHandler);
//
//
//        runner.start();
//
//        primaryStage.setTitle("Graphics Testing");
//        primaryStage.setScene(scene);
//        primaryStage.show();
//        }
//    }
