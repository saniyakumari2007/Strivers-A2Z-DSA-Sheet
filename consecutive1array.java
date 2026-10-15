public class consecutive1array {
    int countconsecutive(int [] nums){
        int count=0;
        int maxcount=0;
        for(int i =0;i<nums.length;i++){
            if(nums[i]==1){
                count++;
                if(count>maxcount){
                    maxcount=count;
                }
            }
            else{
                count=0;
            }
        }
        return maxcount;
    }
    public static void main(String [] args){
        consecutive1array obj = new consecutive1array();
        int [] nums = {1,1,0,1,1,1,0,1};
        System.out.println(obj.countconsecutive(nums));
    }
    
}
