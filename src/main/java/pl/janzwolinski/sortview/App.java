package pl.janzwolinski.sortview;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.geometry.Rectangle2D;
import javafx.scene.Scene;
import javafx.scene.image.Image;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.stage.Screen;
import javafx.stage.Stage;

import java.awt.*;


public class App extends Application {

    private static double WIDTH;
    private static double HEIGTH;

    private static int[] data;
    private ViewData dataViewer;

    @Override
    public void start(Stage stage) {
        // stage (scene (scene-nodes) )
        stage.setTitle("Sorting Visualizer");
        stage.setResizable(false);
        setIcon("/icon.png", stage);

        Rectangle2D screenBounds = Screen.getPrimary().getVisualBounds();
        WIDTH = screenBounds.getWidth() - 400;
        HEIGTH = screenBounds.getHeight() - 200;

        data = Data.generateSequentialData(150);
        dataViewer = new ViewData(data);

        BorderPane root = new BorderPane();
        root.setCenter(dataViewer);

        Scene primaryScene = new Scene(root, WIDTH, HEIGTH);

        stage.setScene(primaryScene);
        stage.show();

        Animate(1);
    }

    @Override
    public void stop() throws Exception {
        Sort.SOUND_ENGINE.close();
        super.stop();
    }

    private void Animate(int option){
        switch(option) {
            case 1:
                Sort.selectionSort(data, dataViewer);
                break;
            case 2:
                Sort.bubbleSort(data, dataViewer);
        }
    }

    public void setIcon(String path, Stage stage) {
        if (Taskbar.getTaskbar().isSupported(Taskbar.Feature.ICON_IMAGE)) { // for macOS
            java.awt.Image awtImage = Toolkit.getDefaultToolkit().getImage(getClass().getResource(path));
            Taskbar.getTaskbar().setIconImage(awtImage);
        } else { //for the rest
            Image icon = new Image(getClass().getResourceAsStream(path));
            stage.getIcons().add(icon);
        }
    }

    public static double getWidth(){
        return WIDTH;
    }
    public static double getHeigth(){
        return HEIGTH;
    }
}
