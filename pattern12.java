import java.util.*;
public class pattern12 {
    public static void main(String [] args){
        System.out.println("Enter the number of lines(n):");
        Scanner sc = new Scanner (System.in);
        int n = sc.nextInt();
        //left side 
        for(int i =1 ; i<=n;i++){
            for(int j =1;j<=i;j++){
                System.out.print(j);
            }
                //space
            for(int k=1;k<=(n-i)*2+1;k++){
                  System.out.print(" ");
            }
            //right side 
            //for(int p = 1;p<=n;p++){
            for(int s = i;s>=1;s--){
                 System.out.print(s);
            }
            System.out.println();
            
        }
       
    }
}
    

