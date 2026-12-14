package bo;

import entity.Array;
import java.util.Arrays;


public class BinarySearch {

    public static final int NOT_FOUND = -1;
    private final int[] originArray;
    private final int[] sortedArray;


    public BinarySearch(Array array) {
        this(array.getCopiedArray());
    }

    public BinarySearch(int[] array) {
        this.originArray = Arrays.copyOf(array, array.length);
        this.sortedArray = Arrays.copyOf(array, array.length);
        Arrays.sort(this.sortedArray);
    }

    public int[] getSortedArray() {
        return Arrays.copyOf(sortedArray, sortedArray.length);
    }

    public int searchFirstIndex(int key) {
        int left = 0;
        int right = sortedArray.length - 1;
        int firstIndex = NOT_FOUND;

        while (left <= right) {
            int mid = left + (right - left) / 2;
            if (sortedArray[mid] == key) {
                firstIndex = mid;
                right = mid - 1;
            } else if (sortedArray[mid] > key) {
                right = mid - 1;
            } else {
                left = mid + 1;
            }
        }
        return firstIndex;
    }


    public void display(String message) {
        System.out.println(message);
    }


    public void displayArrays() {
        display("Unsorted array: " + Arrays.toString(originArray));
        display("Sorted array: " + Arrays.toString(sortedArray));
    }


    public void displaySearchResult(int key) {
        int index = searchFirstIndex(key);

        if (index == NOT_FOUND) {
            display("Can not found");
        } else {
            display("Found key " + key + " at index: " + index);
        }
    }
}