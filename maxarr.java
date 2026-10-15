import java.util.*;
public class maxarr {
    public static void main(String [] args){
        Scanner sc = new Scanner(System.in);
        int[]arr=new int[5];
        int i;
       
        for(i = 0;i<arr.length;i++){
         arr[i]=sc.nextInt();
        }
        for(int j = 0 ; j<arr.length;j++){
            System.out.println((arr[j]));
        } 
        int max=arr[0];
        for(int k = 1 ; k<arr.length;k++){
             if(arr[k]>max){
                max=arr[k];
            }

        }
        System.out.println("The largest element in this array is :"+max);
    
    }

}

 