public class LinearSearch {
    public static void main(String[] args) {
        int[] array = {1,3,6,2,8,11,9};

        int to_Search = 12;
        boolean found = false;

        for(int i=0;i< array.length;i++){
            if(array[i]==to_Search){
                System.out.print("Element found at index: "+i);
                found = true;
                break;

            }
        }
        if(!found){
            System.out.println("Element "+to_Search+" not exist in the array");
        }
    }
}
