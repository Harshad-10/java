// prime number check
//break statement
//step 1 : check if a number is prime 
//step 2 : optemize the prime check by btreaking out of the loop
//step 3 handle edge cases
// step 4 test the program with various inputs

import java.util.*;

public class Prime{
    public static void main(String[] args)
    Scanner sc = new Scanner(System.in);
    System.out.println("enter the number:");
    int n = sc.nextInt();
    boolean isPrime = true;

    if (n<=1) {
        isPrime = false;
    } else {
        for(Int i = 2;i<=n/2;i++ ){
            if (n%i==0){
                isPrime=false;
                break;
                }
                }
    }if (isPrime){
           System.out.println("prime");
           }else{
                System.out.println("not prime");
            }
}