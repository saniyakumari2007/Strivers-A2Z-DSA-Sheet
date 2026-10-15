public class arraypdf {
    public static void main(String[] args) {
        //intitialize an array of int 8
        int[] arr=new int[8];
        System.out.println("Array before adding data");
        display(arr);
        //operation insertion
        for(int i = 0 ; i <arr.length;i++){
            System.out.println("Adding "+i+ " at index"+i);
            arr[i]=i;
        }
        System.out.println("Array after adding data");
        display(arr);
        //updation operation
            int index=5;
            arr[index]=111;
            System.out.println("Array after updating element at index"+index);
            display(arr);
            //operation searching
            int searchIndex=3;
            for(int i=0;i<arr.length;i++){
                if(arr[i]==searchIndex){
                    System.out.println("Element found at index"+i);
                    break;
                }
            }
        }
        public static void display(int[]arr){
            System.out.print("Array:[");
            for(int i =0;i<arr.length;i++){
                System.out.print(" "+arr[i]);
            }
            System.out.println("]");
            System.out.println();
        }
     }
    