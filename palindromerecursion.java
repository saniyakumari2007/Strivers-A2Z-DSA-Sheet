public class palindromerecursion {
    boolean palindrome(String str,int start,int end){
        if(start>=end){
            return true;
        }
        if(str.charAt(start)!=str.charAt(end)){
            return false;
        }
        return palindrome(str,start+1,end-1);   

    }
    public static void main(String [] args){
        palindromerecursion obj=new palindromerecursion();
        boolean result=obj.palindrome("madam",0,"madam".length()-1);
        System.out.println("The string is palindrome:"+result);
    }
}
