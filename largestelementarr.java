public class largestelementarr {
    int element(int arr[],int n){
        int max=arr[0];
        for(int i=0;i<arr.length;i++){
            if(arr[i]>max){
                max=arr[i];
            }
        }
        return max;
    }
    public static void main(String [] args){
        //int[] arr={8,5,2,9,10};
        largestelementarr obj=new largestelementarr();
        System.out.println(obj.element(new int[]{2,9,4,5,6},5));
    }
    
}
