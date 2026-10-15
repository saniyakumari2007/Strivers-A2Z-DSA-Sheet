public class factrecursion {
    int fact(int n){
        if(n==0){
            return 1;
        }
        return n * fact(n-1);
    }
    public static void main(String[] args){
        factrecursion obj=new factrecursion();
        System.out.println(obj.fact(5));
    }
}
