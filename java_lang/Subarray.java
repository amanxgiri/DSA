package java_lang;

public class Subarray {

    public static void main(String[] args) {
        int size = 5;
        int[] nums = new int[size];

        for (int i = 0; i < size; i++) {
            nums[i] = i + 1;
        }

        for (int i = 0; i < size; i++) {

            for (int j = i; j < size; j++) {

                int k = i;
                while (k <= j) {
                    System.out.print(k+1);
                    k += 1;
                }
                System.out.println("");

            }
        }

    }

}
