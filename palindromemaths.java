import java.util.*;
public class palindromemaths {
    boolean palindrome(int n){
        int org = n;
        int rev=0;

        while(n!=0){
            int digit = n%10;
            rev=rev*10+digit;
            n=n/10;
        }
          if(org== rev){
            return true;// the return type is boolean so we made the method also as boolean 
          }else{
            return false;
          }
    }
    public static void main(String [] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number:");
        int n = sc.nextInt();
        System.out.println("Enter the number:");
        palindromemaths obj = new palindromemaths();
        boolean result = obj.palindrome(n);
        System.out.println("The number is palindrome:"+result);
    }
    }
