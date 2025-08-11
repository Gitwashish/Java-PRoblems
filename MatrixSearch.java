import java.util.Arrays;

public class MatrixSearch {
    //or 2d array
    public static void main(String[] args) {

        //if found print index, else print [-1,-1];

        int[][] sorted_array = {{1, 5, 6}, {7, 9, 11}, {13, 14, 17}};
        int to_search = 19;
//        Matrix_Search(sorted_array, to_search);

        System.out.println(Arrays.toString(matrixSearch(sorted_array, to_search)));


    }
//    static int Matrix_Search(int[][] sorted_array, int to_search) {
//
//        for (int row = 0; row < sorted_array.length; row++) {
//            int last_col_index = sorted_array.length - 1;
//            if (sorted_array[row][last_col_index] >= to_search) {
//                int j = 0;
//                while (j < sorted_array.length) {
//                    if (sorted_array[row][j] == to_search) {
//                        System.out.println("[" + row + "," + j + "]");
//                        return 0;
//                    }
//                    j++;
//
//                }
//                System.out.println("[" + -1 + "," + -1 + "]");
//                return 0;
//            }
//
//        }
//        return 0;

//    }
//-----------------OR----------------------------------------

    static int[] matrixSearch(int[][] sortedArray, int toSearch) {
        if (sortedArray == null || sortedArray.length == 0) {
            return new int[]{-1, -1}; // Handle null or empty array
        }

        for (int row = 0; row < sortedArray.length; row++) {

            int left = 0;
            int right = sortedArray[row].length - 1;

            while (left <= right) {
                int mid = left + (right - left) / 2;
                if (sortedArray[row][mid] == toSearch) {
                    return new int[]{row, mid}; // Return the found position
                } else if (sortedArray[row][mid] < toSearch) {
                    left = mid + 1;
                } else {
                    right = mid - 1;
                }
            }
        }
        return new int[]{-1, -1}; // Element not found
    }

}
