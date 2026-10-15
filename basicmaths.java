// import java.util.*;
// public class basicmaths {
//          static int countDigit(int  n){
//              int count = 0 ;
//              // here n i s a local variable and nujm b=value is given to n as in main num is used wheres here n is passed as a variable place 
//             if(n==0){
//                return 1 ;
//             }  

//             while (n !=0){
//                n=n/10;
//                count++;
//             }
//             return count;
            
//          }
//          public static void main(String [] args){
//             Scanner sc = new Scanner(System.in);
//             System.out.println("Enter a number:");
//             int num = sc.nextInt();

//             int result = countDigit(num);
//             System.out.println("Number of Digits :"+ result);
//          }
// }


import java.util.*;
public class basicmaths{
     // instance method
     int countDigit(int n){
      int count =0;

      if(n==0){
         return 1;
      }

      while(n!=0){
         n=n/10;//use loops 
         count++;
      }
      return count;


     }
     public static void main(String [] args){
       Scanner sc = new Scanner(System.in);
       System.out.println("Enter the digit:");
       int num = sc.nextInt();

       basicmaths obj = new basicmaths(); // here we use class name 
       int result = obj.countDigit(num);// and we create an obj becuase we used instatnce method and since main is a static v=method we need method too as static to not create and obj and directly use it
       System.out.println("The result is :"+result);
     }
     }
