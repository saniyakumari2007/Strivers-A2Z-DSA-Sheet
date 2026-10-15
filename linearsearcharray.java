public class linearsearcharray {
    int linearnumsarray (int []nums , int target){
        for (int i =0;i<nums.length;i++){
             if(nums[i]==target){
                return i;
             }
        }
           return -1;
        }
 
    public static void main(String [] args){
        linearsearcharray obj = new linearsearcharray();
        int [] nums = {2,-4,4,0,10};
        System.out.println(obj.linearnumsarray(nums,-4));
    }

}
