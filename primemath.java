import java.util.*;
public class primemath {
    boolean prime(int n ){
         for(int i =2;i<n;i++){
            if(n%i==0){
                return false;
            }
         }
         return true;



            }

        
        public static void main(String [] args){
            System.out.println("Enter the value of n:");
            Scanner sc = new Scanner(System.in);
            int n = sc.nextInt();
            primemath obj = new primemath();
            boolean result=obj.prime(n);
            System.out.println("The number is prime:"+result);
            }
        }

