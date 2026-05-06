package Algorithms.Sortings.BubbleSort;

import java.util.Arrays;

public class BubbleSort {
    public static void bubbleSort(int[] arrays){
        for(int i= arrays.length-1;i>0;i--){
            for(int j=0;j<i;j++){
                if(arrays[j]>arrays[j+1]){
                    int temp = arrays[j];
                    arrays[j] = arrays[j+1];
                    arrays[j+1] = temp;
                }
            }
        }
    }

    public static void main(String[] args){
        int[] myArray = {4,2,6,3,1,5};

        bubbleSort(myArray);
        System.out.println(Arrays.toString(myArray));
    }
}
