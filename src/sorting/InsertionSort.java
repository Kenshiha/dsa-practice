package sorting;

import java.util.Arrays;

public class InsertionSort {

    public static void insertionSort(int[] arr){
      for(int i = 0; i < arr.length; i++){
          int curr = arr[i];
          int j = i - 1;
          while (j >= 0 && curr < arr[j]){
              swap(arr, j + 1, j);
              j--;
          }
      }
    }

    private static void swap(int[] arr, int i, int j){
        int temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }

    public static void main(String[] args){
        int arr[] = {1,2,5,4,5,7,6,9};
        System.out.println("Before Sorting = "+ Arrays.toString(arr));

        insertionSort(arr);
        System.out.println("After Sorting = "+ Arrays.toString(arr));
    }
}
