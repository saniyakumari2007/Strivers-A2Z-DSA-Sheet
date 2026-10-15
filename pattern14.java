import java.util.*;
public class pattern14 {
    public static void main(String [] args){
        System.out.println("Enter n :");
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        for(int i =1;i<=n;i++ ){
                char a = 'A'; //Start from a for each row 
                for(int j = 1;j<=i;j++){
                    System.out.print(a+" ");
                    a++;
                }
                System.out.println();
            }
        }
    }
    

