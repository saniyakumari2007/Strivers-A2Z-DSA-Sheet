public class divisorsmath {
    int [] divinum(int n ){
        int count =0;
       // int [] arr=new int[n];
        //int index=0;
        for(int i =1;i<=n;i++){
            
            if(n%i==0){
                count++;
             //  arr[index]=i;
               //index++;
            }
        }
        int [] arr = new int[count];
        int index=0;
        for(int i =1;i<=n;i++){
            if(n%i==0){
                arr[index]=i;
                index++;
            }
        }
        return arr;
    }
    public static void main(String [] args){
    divisorsmath obj = new divisorsmath();
    int [] result = obj.divinum(6);
    for(int i =0;i<result.length;i++){
     System.out.print(result[i]+" ");
    }
    }
}
