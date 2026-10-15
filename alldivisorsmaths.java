import java.util.*;
public class alldivisorsmaths {
 int[] divi (int n){
   int arr[]=new int[n];
   int index=0;
//    int dii=1;
   for(int i = 1;i<=n;i++){
     if(n%i==0){
        arr[index]=i;//store divisor
        index++;
     }
    }
    // return Arrays.copyOf(arr,index); eitheer or
    int[] result = new int [index];
    for(int i =0;i<index;i++){
        result[i]= arr[i];
    }
    return result;

   }
   public static void main(String [] args){
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter the value of n:");
    int n= sc.nextInt();


    alldivisorsmaths obj = new alldivisorsmaths();
    int[] result = obj.divi(n);
    System.out.println("The result is :");
    for(int i : result){
        System.out.println(i+" ");
    }
   }
   

 }  

