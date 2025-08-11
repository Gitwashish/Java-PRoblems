public class BinaraySearch {
    public static void main(String[] args) {

        //condition:array should be sorted in acending order.
        int[] array = {1, 4, 13, 56, 89, 172, 199}; //sorted in acending order

        System.out.println("Element found at index "+BinaraySrh(array));
    }
    static int BinaraySrh(int[] array){
        int min = 0;
        int max = array.length - 1;
        int mid = (max - min) / 2;
        int to_search = 56;

        if (array[mid] == to_search) {
            return mid;
        }
        else if(array[mid]>to_search){
            max=mid;
        }
        else{
            min=mid;
        }
        return -1;
    }


}

