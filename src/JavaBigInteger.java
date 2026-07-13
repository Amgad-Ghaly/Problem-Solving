import java.util.Scanner;
import java.math.BigInteger;
public class JavaBigInteger {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        BigInteger number = new BigInteger(sc.next());
        BigInteger number1 = new BigInteger(sc.next());

        System.out.println(number.add(number1));

        System.out.println(number.multiply(number1));



    }

}
