import java.util.Scanner;
import java.math.BigInteger;

public class JavaPrimalityTest {
    public static void main(String[] agrs){
        Scanner sc = new Scanner(System.in);
        String input = sc.nextLine();
        BigInteger bigInt = new BigInteger(input);
        if(bigInt.isProbablePrime(100)){
            System.out.println("Prime");
        }
        else {
            System.out.println("Not Prime");
        }


    }
}
