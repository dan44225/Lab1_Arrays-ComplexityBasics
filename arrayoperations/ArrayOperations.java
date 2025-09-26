/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package arrayoperations;

/**
 *
 * @author User
 */
public class ArrayOperations {

    // Task 1: Insert at Position
    public static int[] insertAtPosition(int[] array, int position, int value) {
        if (position < 0 || position > array.length) {
            throw new IndexOutOfBoundsException("Invalid position!");
        }

        int[] newArray = new int[array.length + 1];

        // Copy elements before position
        for (int i = 0; i < position; i++) {
            newArray[i] = array[i];
        }

        // Insert new value
        newArray[position] = value;

        // Copy the rest
        for (int i = position; i < array.length; i++) {
            newArray[i + 1] = array[i];
        }

        return newArray;
    }

    // Task 2: Delete at Position
    public static int[] deleteAtPosition(int[] array, int position) {
        if (position < 0 || position >= array.length) {
            throw new IndexOutOfBoundsException("Invalid position!");
        }

        int[] newArray = new int[array.length - 1];

        // Copy elements before position
        for (int i = 0; i < position; i++) {
            newArray[i] = array[i];
        }

        // Copy elements after position
        for (int i = position; i < newArray.length; i++) {
            newArray[i] = array[i + 1];
        }

        return newArray;
    }

    // Task 3: Find Maximum and Minimum
    public static int[] findMaxMin(int[] array) {
        int max = array[0];
        int min = array[0];

        for (int i = 1; i < array.length; i++) {
            if (array[i] > max) {
                max = array[i];
            }
            if (array[i] < min) {
                min = array[i];
            }
        }

        return new int[]{max, min};
    }

    // Main method to test
    public static void main(String[] args) {
        int[] arr = {10, 20, 30, 40, 50};

        // Insert at position
        int[] arrInserted = insertAtPosition(arr, 2, 99);
        System.out.print("After insertion: ");
        for (int n : arrInserted) System.out.print(n + " ");
        System.out.println();

        // Delete at position
        int[] arrDeleted = deleteAtPosition(arrInserted, 3);
        System.out.print("After deletion: ");
        for (int n : arrDeleted) System.out.print(n + " ");
        System.out.println();

        // Find max and min
        int[] maxMin = findMaxMin(arrDeleted);
        System.out.println("Max: " + maxMin[0] + ", Min: " + maxMin[1]);
    }
}

