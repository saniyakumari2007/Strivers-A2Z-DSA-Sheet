public class perfectnumbermaths {
    boolean perfectnum(int n ){
        int sum =0;
        for(int i =1;i<n;i++){
            if(n%i==0){
                sum+=i;
            }
        }
        if(sum==n){
            return true;
        }
        return false;

    }
    public static void main(String [] args){
    perfectnumbermaths obj  = new perfectnumbermaths();
    boolean result= obj.perfectnum(6);
    System.out.println("result: "+result);
    }
}
