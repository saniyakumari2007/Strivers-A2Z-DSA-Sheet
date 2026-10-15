public class largestdigitnummath {
    int largedigit(int n){
        int max =0;
        while( n !=0){
        int digit=n%10;
        if (digit>max){
            max=digit;
        }
        n=n/10;
    }
     return max;
        

    }
    public static void main(String [] args){
        largestdigitnummath obj= new largestdigitnummath();
        int result= obj.largedigit(992);
        System.out.println("result "+ result);
    }
}
