package entity;

import java.util.Arrays;
import java.util.Random;

public class Array {

    private final int[] array;

    public Array(int number) {
        this.array = new int[number];
        generateRandomArray();
    }

    public Array(int[] array) {
        this.array = Arrays.copyOf(array, array.length);
    }

    private void generateRandomArray() {
        Random random = new Random();
        for (int i = 0; i < array.length; i++) {
            array[i] = random.nextInt(array.length);
        }
    }

    public int[] getCopiedArray() {
        return Arrays.copyOf(array, array.length);
    }

    @Override
    public String toString() {
        String str = "[";
        for (int i = 0; i < array.length; i++) {
            str += array[i];
            if (i == array.length - 1) {
                str += "]";
            } else {
                str += ", ";
            }
        }
        return str;
    }
}
