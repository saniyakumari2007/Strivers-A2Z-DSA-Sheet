import java.util.*;

public class pattern13 {
    public static void main(String [] args){
        System.out.println("Enter the number of lines(n):");
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int num =0;
        for(int i = 1;i<=n;i++){
            for(int j = 1;j<=i;j++){
                System.out.print(num+1+" ");
                num++;
            }
            System.out.println();
        }
    }
}
