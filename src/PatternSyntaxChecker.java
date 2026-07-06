import java.util.Scanner;
import java.util.regex.Pattern;
import java.util.regex.PatternSyntaxException;

public class PatternSyntaxChecker {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        String[] s = new String[n];
        for(int i = 0 ; i < n ; i++){
            s[i] = sc.nextLine();
        }
        for(int i = 0 ; i < n ; i++){
            try{
                Pattern.compile(s[i]);
                System.out.println("valid");
            }
            catch(PatternSyntaxException e){
                System.out.println("invalid");
            }

        }




    }
}
