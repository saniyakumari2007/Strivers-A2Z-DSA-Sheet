import java.util.*;
public class pattern16 {
    public static void main(String [] args){
       Scanner sc = new Scanner(System.in);
       int n  = sc.nextInt();
       char ch = 'A';//jab ch loop ke bhr define hoga 
       for(int i = 1;i<=n;i++){
        for(int j = 1 ; j <=i;j++){
            System.out.print(ch);
            //ch++ yaha hua toh har jgh line mein a se start hoga jb ch loop ke bhr define hogav
        } 
        ch++;//ch++ jab yha hoga har line meinalg alpha honge loop ke bhr ch define hogab
        System.out.println();
       }
    }
    
}
