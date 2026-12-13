package sorting;

import java.util.Arrays;

public class SelectionSort {

    public static void selectionSort(int[] arr){

        for(int i = 0; i < arr.length; i++){
            int smallest = i;
            for(int j = i + 1; j < arr.length; j++){
                if(arr[smallest] > arr[j]){
                    smallest = j;
                }
            }
            swap(arr, smallest, i);
        }
    }

    private static void swap(int[] arr, int i,int j){
        int temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }

    public static void main(String[] args){
        int arr[] =  {2, 5, 3, 7, 1, 9, 4};
        System.out.println("Before Sorting = "+ Arrays.toString(arr));

        selectionSort(arr);
        System.out.println("After Sorting = "+Arrays.toString(arr));
    }
}
