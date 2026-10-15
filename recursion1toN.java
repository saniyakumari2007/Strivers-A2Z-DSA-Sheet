public class recursion1toN {
    void printnum(int n){//initialization of n
        if(n>1){
            return;//stop condition
        }
        System.out.println(n);
        printnum(n+1);//increment or decrement the value of n
    }
    public static void main(String[] args){
        recursion1toN obj=new recursion1toN();
        obj.printnum(1);
    }
    
}
