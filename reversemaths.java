import java.util.*;
public class reversemaths {
    int reverse(int n ){
        int rev = 0;// the varible where we will store the value

        while(n!=0){
            int digit = n%10;//gets the last digit
            rev=rev*10+digit;//this reverse as it first multiplies the diit with 10 and then add the digit to ones place 
            n=n/10;// removes the last digit so we can  move to the second last one 
        }
        return rev;// return the output
    }
    public static void main(String [] args){
        System.out.println("Enter the digit:");
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        reversemaths obj =new reversemaths();
        int result=obj.reverse(n);
        System.out.println("The reversed number is:"+result);

    }
}
