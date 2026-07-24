import java.util.Scanner;
public class Java1DArray {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);


        int n ;
        n=sc.nextInt();
        int[] MyNumber=new int[n];
        for(int i = 0 ; i < n ; i++){
            MyNumber[i]=sc.nextInt();
        }
        for(int i = 0 ; i < n ; i++){
            System.out.println(MyNumber[i]);
        }
    }

}
