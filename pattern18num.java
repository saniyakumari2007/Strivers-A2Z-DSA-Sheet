import java.util.*;
public class pattern18num {
    public static void main(String []args){
        Scanner sc = new Scanner (System.in);
        int n = sc.nextInt();
        System.out.println("Printing pattern:");
        for(int i = n;i>0;i--){
            for(int j = i;j<=n;j++){
                System.out.print(j);
            }
            System.out.println();
        }
    }
}
