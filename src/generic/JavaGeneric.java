package generic;

public class JavaGeneric {
    public static void main(String[] args){
      Printer<Integer> intprinter = new Printer<>();
      Printer<String> stringprinter = new Printer<>();
      Integer[] intArray = {1,2,3};
      String[] stringArray = {"hello" , "world"};

        intprinter.printArray(intArray);
        stringprinter.printArray(stringArray);



    }



}

