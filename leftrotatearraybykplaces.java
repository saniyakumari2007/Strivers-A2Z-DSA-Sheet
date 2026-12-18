import java.util.Arrays;

public class leftrotatearraybykplaces {

    public static void rotateArray(int[] nums, int k) {

        int n = nums.length;

        k = k % n;

        // Reverse first k elements
        reverse(nums, 0, k - 1);

        // Reverse remaining elements
        reverse(nums, k, n - 1);

        // Reverse entire array
        reverse(nums, 0, n - 1);
    }

    public static void reverse(int[] nums, int start, int end) {

        while (start < end) {

            int temp = nums[start];

            nums[start] = nums[end];

            nums[end] = temp;

            start++;
            end--;
        }
    }

    public static void main(String[] args) {

        int[] nums = {1, 2, 3, 4, 5, 6};

        int k = 2;

        rotateArray(nums, k);

        System.out.println(Arrays.toString(nums));
    }
}