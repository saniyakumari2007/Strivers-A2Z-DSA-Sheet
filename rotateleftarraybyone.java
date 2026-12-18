import java.util.Arrays;

public class rotateleftarraybyone {
    public static void rotatedarray(int[]nums){
        int first=nums[0];
        for(int i =0;i<nums.length-1;i++){
            nums[i]=nums[i+1];
        }
        nums[nums.length-1]=first;
    }
    public static void main (String[] args) {
        int[] nums={1,2,3,4,5};
        rotatedarray(nums);
        System.out.println(Arrays.toString(nums));
    }
}
