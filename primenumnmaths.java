public class primenumnmaths {
    int primenum(int n ){
        int count=0;
        for(int i =2;i<n;i++){
            int fact=0;
            for(int j =1;j<=i;j++){

            
            if(i%j==0){
                fact++;
           
            }
            }
        if(fact==2){
         count++;
        }
    }
        return count;
    }

    public static void main(String [] args){
        primenumnmaths obj = new primenumnmaths();
        int result = obj.primenum(6);
        System.out.println(result);
    }
    
}
