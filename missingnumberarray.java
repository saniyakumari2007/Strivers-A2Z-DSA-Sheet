class missingnumberarray{
    public int missingnumber(int[] nums){
        int n =nums.length;
        int ActualSum=0;
        for(int i =0;i<n;i++){
            ActualSum+=nums[i];
        }
        int ExpectedSum=0;
        ExpectedSum=(n*(n+1))/2;

        int MissingNumber;
        MissingNumber=ExpectedSum-ActualSum;
        
        return MissingNumber;
    }
    public static void main(String[] args){
        int [] nums = {3,0,1};
        missingnumberarray mn = new missingnumberarray();
        int result=mn.missingnumber(nums);
        System.out.println("Missingnumber:"+result);
    }
}