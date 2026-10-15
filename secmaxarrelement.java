public class secmaxarrelement{
    public int secondLargest(int [] nums){
      int largest = -1;
      int secondlargest=-1;
      for(int i =0;i<nums.length;i++){
        if(nums[i]>largest){
            secondlargest=largest;
            largest=nums[i];
        }
        else if(nums[i]>secondlargest && nums[i]!=largest){
            secondlargest=nums[i];
        }
      }
      return secondlargest;
    }
    public static void main(String [] args){
        secmaxarrelement obj = new secmaxarrelement();
        int nums[]={8,8,7,6,5};
        System.out.println(obj.secondLargest(nums));
    }
}