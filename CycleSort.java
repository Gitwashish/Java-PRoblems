import java.util.Arrays;

public class CycleSort  {
    public static void main(String[] args) {
        int arr[] = {4,1,3,2,5,0}; //Tip for Cycle sort,0:1--check:index = value-1 //0:0--check:index = value
        Cycle_sort(arr,true);

    }
    static void Cycle_sort(int arr[],boolean zeros){
        if(!zeros) {
            for (int i = 0; i < arr.length; i++) {
                if (arr[i] != i + 1) {
                    Swap(arr, i, arr[i] - 1);

                }
            }
        }
        else{
            for (int i = 0; i < arr.length; i++) {
                if (arr[i] != i) {
                    Swap(arr, i, arr[i]);
                }
            }
        }
        System.out.println(Arrays.toString(arr));
    }


    static void Swap(int arr[],int index1,int index2){
        int temp = arr[index2];
        arr[index2] = arr[index1];
        arr[index1] = temp;

    }

}
