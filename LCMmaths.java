public class LCMmaths {
    int lcmnum(int n1,int n2){
        int i = Math.max(n1,n2);
        while(true){
            if(i%n1 ==0 && i%n2==0){
                return i;
            }
            i++;
        }
    }
    public static void main(String [] args){
        LCMmaths obj = new LCMmaths();
       int result=obj.lcmnum(4,6);
        System.out.println(result);
    }
}
