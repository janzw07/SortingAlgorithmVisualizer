package pl.janzwolinski.sortview;

import java.util.Random;

public class Data {
    public static int[] generateRandomData(int size){
        int[] array = new int[size];
        for (int i = 0; i < array.length; i++) {
            array[i] = (int)(Math.random() * 501);
        }
        return array;
    }

    public static int[] generateSequentialData(int size){
        int[] array = new int[size];

        for (int i = 0; i < array.length; i++) {
            array[i] = i+1;
        }

        //shuffle
        Random rand = new Random();
        for (int i = array.length - 1; i > 0; i--){
            int index = rand.nextInt(i+1);

            //swap
            int temp = array[index];
            array[index] = array[i];
            array[i] = temp;
        }

        return array;
    }
}
