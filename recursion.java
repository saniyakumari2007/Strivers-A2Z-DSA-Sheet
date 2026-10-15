public class recursion{
     void printname(String name,int n){
        if(n==0){
            return;
        }
        System.out.println(name);
        printname(name,n-1);
        }
    public static void main(String []args){
        recursion obj=new recursion();
        obj.printname("Ashish",5);
    }
 }
