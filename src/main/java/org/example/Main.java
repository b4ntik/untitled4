package org.example;

public class Main {
    public static int[] reverseArray(int[] array) {
        int[] newArray = new int[array.length];
        for (int i = 0; i < array.length; i++) {
            newArray[i] = array[array.length - 1 - i];
        }
        return newArray;
    }

    public static void main(String[] args) {
        int[] array = new int[]{2, 2, 3, 4, 5, 6, 7, 8, 8, 10};
        int[] reversedArray = reverseArray(array);
        for (int num : reversedArray) {
            System.out.println(num);
        }
    }
}

