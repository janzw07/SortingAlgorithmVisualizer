package pl.janzwolinski.sortview;

import javafx.application.Platform;
import javafx.scene.control.Label;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;

public class ViewData extends Pane {
    private static final double MARGIN = 1;
    private static Rectangle[] rectangles;

    //for statistics
    private Label Stats;
    private long comparisons = 0;
    private long swaps = 0;

    public ViewData(int[] data){
        rectangles = new Rectangle[data.length];
        render(data);
    }

    public void render(int[] data){

        this.getChildren().clear();

        //Label:
        Stats = new Label("Comparisions: 0" + "\n" + "Swaps: 0"); //base text
        Stats.setStyle("-fx-font-size: 20px; -fx-text-fill: black");
        Stats.setLayoutX(10);
        Stats.setLayoutY(10);

        this.getChildren().add(Stats);

        double rectWidth = ( ((App.getWidth()) / data.length) - MARGIN );

        int maxVal = getMaxVal(data);
        for (int i = 0; i < data.length; i++) {
            double rectHeight = ((double)data[i] / maxVal) * (App.getHeigth()-100);

            Rectangle rect = new Rectangle();

            rect.setWidth(rectWidth);
            rect.setHeight(rectHeight);

            rect.setFill(Color.BLACK);
            //rect.setStroke(Color.BLACK);

            double x =  i * (rectWidth + MARGIN);
            rect.setX(x);

            double y = App.getHeigth() - rectHeight;
            rect.setY(y);

            this.getChildren().add(rect); //adding rect to the pane

            rectangles[i] = rect;
        }
    }

    public void addComparison(){
        comparisons++;
        updateStats();
    }
    public void addSwap(){
        swaps++;
        updateStats();
    }

    private void updateStats() {
        Platform.runLater(() -> {
            Stats.setText("Comparisons: " + comparisons + "\n" + "Swaps: " + swaps);
        });
    }
    public void resetStats(){
        comparisons = 0;
        swaps = 0;
        updateStats();
    }

    public void highlight(int i, Color color) {
        //delegating setFill to other thread
        Platform.runLater(() -> {
            rectangles[i].setFill(color);
        });
    }
    public void updateRect (int i, int val, int maxVal) {
        Platform.runLater(() -> {
            double rectHeight = ((double)val / maxVal) * (App.getHeigth()-100);

            rectangles[i].setHeight(rectHeight);
            rectangles[i].setY(App.getHeigth() - rectHeight);
        });
    }

    public static int getMaxVal(int[] data) {
        int max = 0;
        for (int i = 0; i < data.length; i++) {
            if (data[i] > max) {
                max = data[i];
            }
        }
        return max;
    }
}
