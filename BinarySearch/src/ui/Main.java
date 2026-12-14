package ui;

import bo.BinarySearch;
import entity.Array;
import utils.Validator;

public class Main {

    public static void main(String[] args) {
        int number = Validator.getInt(
                "Enter number of array: ",
                "Just be > 0",
                "Invalid!",
                1,
                Integer.MAX_VALUE
        );

        Array array = new Array(number);
        BinarySearch binary = new BinarySearch(array);
        binary.displayArrays();

        int key = Validator.getInt(
                "Enter search value: ",
                "Error range!",
                "Invalid!",
                Integer.MIN_VALUE,
                Integer.MAX_VALUE
        );

        binary.displaySearchResult(key);
    }
}
