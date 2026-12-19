public class MergeSort {

    public static void mergeSorting(int[] array, int left, int right){
        if(left == right){
            return ;
        }
        int mid = left +( right - left) / 2;
        mergeSorting(array, left, mid);
        mergeSorting(array, mid+1, right);

    }
    public static void main(String[] args) {

    }

}
