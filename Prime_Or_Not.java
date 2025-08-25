import java.util.*;
public class Prime_Or_Not {
    // very very important!

    public static boolean isPrime(int n) {
        if(n == 2){
            return true;
        }
        for(int i = 2; i<=(n-1); i++){
           if(n % i == 0) {
                return false;
           }
        }
        return true;
    }
    
    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        System.out.println(isPrime(a));

        sc.close();

    }
}