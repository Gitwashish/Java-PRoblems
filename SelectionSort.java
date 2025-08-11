
import java.util.Arrays;

public class SelectionSort {
    public static void main(String[] args) {
        int[] array = {1, 3, 2, 9, 7, 4, 5};
        Selection_Sort(array);


        //finding min value from array
    }
    static void Selection_Sort(int[] array){
        for(int j=0;j< array.length;j++) {
            int min=array[j];
            int minIndex=j;
            for (int i = j; i < array.length; i++) {
                if (array[i] < min) {
                    min = array[i];
                    minIndex = i;
                }
            }
            int temp = array[j];
            array[j] = min;
            array[minIndex] = temp;
        }
        System.out.print(Arrays.toString(array));

    }
}


