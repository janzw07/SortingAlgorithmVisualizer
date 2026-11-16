package pl.janzwolinski.sortview;

import javafx.scene.paint.Color;

public class Sort {
    private static final int SPEED = 1;
    public static final Sound SOUND_ENGINE = new Sound();

    public static void selectionSort(int[] data, ViewData view) {
        view.resetStats();

        //creating new thread dedicated to sorting
        Thread TSort = new Thread(() -> {
            try {
                int maxVal = view.getMaxVal(data);

                for (int i = 0; i < data.length; i++) {
                    int minIndex = i;

                    for (int j = i + 1; j < data.length; j++) {
                        view.highlight(j, Color.RED);
                        view.highlight(minIndex, Color.RED);

                        SOUND_ENGINE.makeSound(data[j], maxVal);

                        Thread.sleep(SPEED); //so that we can see the highlight

                        view.addComparison();
                        if (data[j] < data[minIndex]) {
                            view.highlight(minIndex, Color.BLACK);
                            minIndex = j;
                        } else {
                            view.highlight(j, Color.BLACK);
                        }
                    }
                    //swap logic
                    int temp = data[i];
                    data[i] = data[minIndex];
                    data[minIndex] = temp;

                    view.updateRect(i, data[i], maxVal);
                    view.updateRect(minIndex, data[minIndex], maxVal);

                    view.addSwap();

                    //highlighting after swap
                    view.highlight(i, Color.GREEN);

                    Thread.sleep(SPEED);

                    view.highlight(minIndex, Color.BLACK);
                }
                endAnimation(data, view);
            } catch (InterruptedException e) {
                System.out.println(e.getMessage());
            } finally {
                SOUND_ENGINE.mute();
            }
        });
        TSort.setDaemon(true);
        TSort.start();
    }

    public static void bubbleSort(int[] data, ViewData view) {
        view.resetStats();

        Thread TSort = new Thread(() -> {
            boolean swapped;
            try {
                int maxVal = view.getMaxVal(data);

                for (int i = 0; i < data.length-1; i++) {
                    swapped = false;
                    for (int j = 0; j < data.length - 1 - i; j++) {

                        view.highlight(j, Color.RED);
                        view.highlight(j+1, Color.RED);

                        SOUND_ENGINE.makeSound(data[j], maxVal);

                        Thread.sleep(SPEED);

                        view.addComparison();
                        if (data[j] > data[j+1]) {
                            //swap
                            int temp = data[j];
                            data[j] = data[j+1];
                            data[j+1] = temp;
                            swapped = true;

                            view.addSwap();

                            view.updateRect(j, data[j], maxVal);
                            view.updateRect(j+1, data[j+1], maxVal);

                            Thread.sleep(SPEED);
                        }
                        view.highlight(j, Color.BLACK);
                        view.highlight(j+1, Color.BLACK);
                    }
                    view.highlight(data.length-1-i, Color.GREEN);
                    if (!swapped) {
                        break;
                    }
                }
                view.highlight(0, Color.GREEN);

                endAnimation(data, view);
            } catch (InterruptedException e) {
                System.out.println(e.getMessage());
            } finally {
                SOUND_ENGINE.mute();
            }
        });
        TSort.setDaemon(true);
        TSort.start();
    }

    public static void endAnimation(int[] data, ViewData view) {
        int maxVal = view.getMaxVal(data);

        for (int i = 0; i < data.length; i++) {
            view.highlight(i, Color.RED);

            SOUND_ENGINE.makeSound(data[i], maxVal);

            try {
                Thread.sleep(6);
            } catch (InterruptedException e) {
                System.out.println(e.getMessage());
            }

            view.highlight(i, Color.GREEN);
        }
        SOUND_ENGINE.mute();
    }
}
