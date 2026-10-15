import java.util.Scanner;
// armstrong number is  a number which is equal to the sum of the digits of the number or not, return true if it ia an armstring number , otherwise return false;
public class armstrongmaths {
    boolean arms(int n ){
        int count = 0 ;
        int org = n;
        int temp = n;
        while(temp!=0){
        temp = temp/10;
        count++;
        } 
        int sum =0;
        temp = n;
        while(temp!=0){
            int digit = temp%10;
            sum+=Math.pow(digit,count);
            temp=temp/10;
        }
        return sum == org;
    }
    public static void main(String [] args){
        System.out.println("Enter the number:");
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        armstrongmaths obj = new armstrongmaths();
        boolean result = obj.arms(n);
        System.out.println("It this arsmstrong:"+result);
        
    }
}
