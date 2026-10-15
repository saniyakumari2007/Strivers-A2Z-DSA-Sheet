public class fibonnacirecursion {
    int fib(int n){
    if(n==0){
        return 0;
    }
    if(n==1){
        return 1;
    }
    return fib(n-1)+fib(n-2);
    }
    public static void main(String [] args){
        fibonnacirecursion obj=new fibonnacirecursion();
        int result=obj.fib(3);
        System.out.println("The Fibonacci number is: " + result);
    }
}
