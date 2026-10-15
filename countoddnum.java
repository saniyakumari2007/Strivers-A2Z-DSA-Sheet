class countoddnum {
    int countOddNumbers(int n){
        int count =0;
            while(n>0){
                int digit = n%10;
                if(digit %2 != 0){
                    count++;
                }
                n=n/10;
             }
        return count;
    }

public static void main(String [] args){
    countoddnum obj = new countoddnum();
    System.out.println(obj.countOddNumbers(12345));
 }
}