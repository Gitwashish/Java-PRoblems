import java.util.Arrays;
//Arrarys.toString(arr);----> only way to print array,otherthan for loop


import java.util.Scanner;

public class BubbleSort {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        int[] array = {8,2,1,30,42,59,7};
        for(int i =1;i<array.length;i++){
            for (int j =0;j< array.length-1;j++) {
                int i_ = i;
                if (array[j] > array[i_]) {

                    int temp = array[j];
                    array[j] = array[i_];
                    array[i_] = temp;
                    i_++;
                }
                i_++;
            }
        }
        System.out.println(Arrays.toString(array));
    }
}
