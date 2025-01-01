import javafx.application.Application;
import javafx.event.EventHandler;
import javafx.scene.Group;
import javafx.scene.Scene;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.scene.shape.Rectangle;
import javafx.stage.Stage;

public class GraphicsTesting extends Application
{
    int x = 64; // user x location
    int y = 64;

    int cellSize = 64;


    // map: use cell size to detect the pixel/location of the character, if a certain pixel is hit, such as 2 for grass, then it would run a certain code.
    @Override
    public void start(Stage primaryStage)
    {

        Group root = new Group();


        int[][] map = { {0,0,0,0,0,0,0,0,0,0,0,0,0},
                {0,1,0,0,0,0,0,0,0,0,0,0,0},
                {0,0,0,0,0,0,0,0,0,0,0,0,0},
                {0,0,0,0,0,0,0,0,0,0,0,0,0},
                {0,0,0,0,0,0,0,0,0,0,0,0,0},
                {0,0,0,0,0,0,0,0,0,0,0,0,0},
                {0,0,0,0,0,0,0,0,0,0,0,0,0},
                {0,0,0,0,0,0,0,0,0,0,0,0,0},
                {0,0,0,0,0,0,0,0,0,0,0,0,0},
                {0,0,0,0,0,0,0,0,0,0,0,0,0},
                {0,0,0,0,0,0,0,0,0,0,0,0,0},
                {0,0,0,0,1,0,0,0,0,0,0,0,0},
                {0,0,0,0,0,0,0,0,0,0,0,0,0} };

        for(int row = 0; row < map.length; row++)
        {
            for(int col = 0; col< map[0].length; col++)
            {
                Rectangle r = new Rectangle(col * 64, row * 64, 64, 64);
                if (map[row][col] == 0)
                {
                    r.setFill(Color.GREEN);
                }
                else if (map[row][col] == 1)
                {
                    r.setFill(Color.BLUE);
                }
                root.getChildren().add(r);
            }
        }

        Rectangle rectangle = new Rectangle(x, y, 64, 64);
        root.getChildren().add(rectangle);
        System.out.println("gaasdasdy");


        Scene scene = new Scene(root, 832, 832);
        EventHandler<KeyEvent> keyPressHandler = new EventHandler<KeyEvent>()
        {
            @Override
            public void handle(KeyEvent event)
            {
                switch(event.getCode())
                {
                    case LEFT:
                    case A:
                        x = x - 64;
                        rectangle.setX(x);
                        break;
                    case RIGHT:
                    case D:
                        x = x + 64;
                        rectangle.setX(x);
                        break;
                    case UP:
                    case W:
                        y = y - 64;
                        rectangle.setY(y);
                        break;
                    case DOWN:
                    case S:
                        y = y + 64;
                        rectangle.setY(y);
                        break;

                }
                // Calculate the tile the player is standing on
                int col = x / cellSize;
                int row = y / cellSize;

                // this is where to initiliize the specific mechanics
                // Ensure indices are within bounds
                if (row >= 0 && row < map.length && col >= 0 && col < map[0].length) {
                    int tileValue = map[row][col];

                    // Determine the color
                    if (tileValue == 0) {
                        System.out.println("Player is standing on a GREEN tile.");
                    } else if (tileValue == 1) {
                        System.out.println("Player is standing on a BLUE tile.");
                    } else {
                        System.out.println("Player is on an UNKNOWN tile.");
                    }
                } else {
                    System.out.println("Player is out of bounds.");
                }

            }
        };
        scene.setOnKeyPressed(keyPressHandler);





        primaryStage.setTitle("Graphics Testing");
        primaryStage.setScene(scene);
        primaryStage.show();
    }
}