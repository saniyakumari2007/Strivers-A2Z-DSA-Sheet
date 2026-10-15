public class recursionNto1 {
    void printnum(int n ){
        if(n==0){
            return;
        }
        System.out.println(n);
        printnum(n-1);
    }
    public static void main(String [] args){
        recursionNto1 obj=new recursionNto1();
        obj.printnum(5);
    }
}
