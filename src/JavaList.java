import java.util.*;

public class JavaList {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        List<Integer> numbers = new ArrayList<>();

        // Read the initial size of the list
        int size = input.nextInt();

        // Read the elements
        for (int i = 0; i < size; i++) {
            numbers.add(input.nextInt());
        }

        // Read the number of queries
        int numOfQueries = input.nextInt();

        // Process each query
        while (numOfQueries-- > 0) {

            String command = input.next();

            if (command.equals("Insert")) {

                int index = input.nextInt();
                int value = input.nextInt();

                numbers.add(index, value);

            }
            else if (command.equals("Delete")) {

                int index = input.nextInt();

                numbers.remove(index);
            }
        }

        // Print the final list
        for (int number : numbers) {
            System.out.print(number + " ");
        }


    }
}