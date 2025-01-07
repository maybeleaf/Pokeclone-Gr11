import java.sql.SQLOutput;
import java.util.Scanner;
import java.util.Random;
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
import javafx.animation.AnimationTimer;

public class pokemon extends Application {
    // variables
    boolean villageMap = true;


    @Override
    public void start(Stage primaryStage) {
        Group root = new Group();


        if (villageMap) {
            Group villageRoot = new Group();
            Scene village = new Scene(villageRoot, 832, 832);

            // map
            int[][] map = {
                    {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0},
                    {0, 1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0},
                    {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0},
                    {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0},
                    {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0},
                    {0, 0, 0, 0, 0, 0, 0, 0, 2, 0, 0, 0, 0},
                    {0, 0, 0, 0, 0, 0, 0, 0, 2, 0, 0, 0, 0},
                    {0, 0, 0, 0, 0, 0, 0, 0, 2, 0, 0, 0, 0},
                    {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0},
                    {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0},
                    {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0},
                    {0, 0, 0, 0, 1, 0, 0, 0, 0, 0, 0, 0, 0},
                    {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0}
            };

            // Add rectangles based on the map
            for (int row = 0; row < map.length; row++) {
                for (int col = 0; col < map[0].length; col++) {
                    Rectangle r = new Rectangle(col * 64, row * 64, 64, 64);
                    if (map[row][col] == 0) {
                        r.setFill(Color.GREEN);
                    } else if (map[row][col] == 1) {
                        r.setFill(Color.BLUE);
                    } else if (map[row][col] == 2) {
                        r.setFill(Color.RED);
                    }
                    root.getChildren().add(r);
                }
            }

            // Initially set the scene to village scene
            primaryStage.setTitle("Graphics Testing");
            primaryStage.setScene(village);
            primaryStage.show();
        }


    }
}
