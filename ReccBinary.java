public class ReccBinary {
    public static void main(String[] args) {
        int[] array = {1,3,4,22,43,55,75,89};

        System.out.println((RecBin(array,75,0,7)));

    }
    static int RecBin(int arr[],int val,int low,int high){
        int mid = (high + low)/2;

        if(low>high){
            return -1;
        }
        if(arr[mid]==val){
            return mid;
        }

        if(val>arr[mid]){
            return RecBin(arr,val,mid+1,high);
        }
        else{

            return RecBin(arr,val,low,mid-1);
        }

    }

}
