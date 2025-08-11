import java.util.Arrays;

public class InsertionSort {
    public static void main(String[] args) {
        int[] array = {1,3,12,6,2,9,1,0};

        for(int i = 0;i< array.length-1;i++){
            int i_ = i;
            int key = array[i_+1];
            while(i_!=-1){
                if(key<array[i_]){
                    int temp = array[i_];
                    array[i_] = key;
                    array[i_+1] = temp;
                }
                i_--;
            }
        }

        System.out.print(Arrays.toString(array));
    }
}
