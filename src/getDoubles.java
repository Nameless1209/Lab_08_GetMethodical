import java.util.Scanner;

public class getDoubles {
    public static double getDou(Scanner pipe, String prompt){
        double retDouble = 0;

        System.out.print("\n" +prompt + ": ");
        if (pipe.hasNextDouble()) {

            retDouble = pipe.nextDouble();
        }

        return retDouble;
    }

}
