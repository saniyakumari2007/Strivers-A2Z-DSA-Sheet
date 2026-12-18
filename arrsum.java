import java.util.*;
public class arrsum {
    void total(){
        Scanner sc= new Scanner (System.in);
        int n = sc.nextInt();
        int[] arr=new int[n];
        for(int i =0;i<n;i++){
            arr[i]=sc.nextInt();
        }
         int sum=0;
        for(int i =0;i<=n;i++){
         sum+=i;
        }
       System.out.print("Sum:"+sum);

    }
     public static void main(String [] args){
      arrsum os = new arrsum();
        os.total();
     }

}
