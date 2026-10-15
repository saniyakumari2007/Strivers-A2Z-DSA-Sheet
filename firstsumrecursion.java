public class firstsumrecursion {
    int summm(int n){
        if(n==0){
            return 0;//stopping condition
        }
        return n + summm(n-1);
    }
    public static void main(String [] args){
        firstsumrecursion obj=new firstsumrecursion();
        System.out.println(obj.summm(2));//initialization of n
    }
}
