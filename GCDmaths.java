import java.util.Scanner;

public class GCDmaths {
    int divisor(int n1,int n2){
        if(n1==0 || n2==0){
            return -1;
        }
        
        int gcd=1;
        for(int i = 1 ;i<=n1 && i<=n2;i++)
        //while(n1!=0 && n2!=0){
        if(n1% i ==0 && n2% i ==0){
            gcd=i ;
        }
        return gcd;
       } 
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the value of n1 , n2 , n:");
        //int n = sc.nextInt();
        int n1=sc.nextInt();
        int n2 = sc.nextInt();
        

        GCDmaths obj = new GCDmaths();
        int result = obj.divisor(n1,n2);
        System.out.println("The largest divisor is:"+result);

    }
        
    }
    

