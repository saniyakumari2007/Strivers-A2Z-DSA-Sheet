public class reversearrrecursion {
    int[] rev(int arr[],int i,int j){
        if(i>=j){//it will stop the conditon when both i amd j will come to middle or will try to exchange
            return arr;
        }
        int temp=arr[i];
        arr[i]=arr[j];
        arr[j]=temp;
        return rev(arr,i+1,j-1);//using loop with two pointer approach
        
    }
    public static void main(String [] args){
       int[] arr={1,2,3,4,5};
         reversearrrecursion obj=new reversearrrecursion();
        obj.rev(arr,0,arr.length-1);
        for(int num:arr){{
            System.out.print(num+" ");
        }
    }
    }
}
