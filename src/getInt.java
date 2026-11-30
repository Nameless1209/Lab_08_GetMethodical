import java.util.Scanner;

public class getInt {
    public static int getInteger(Scanner pipe, String prompt){
        int retInt = 0; // Set this to zero length. Loop runs until it isn't

        System.out.print("\n" +prompt + ": "); // show prompt add space
        if (pipe.hasNextInt()) {

            retInt = pipe.nextInt();
        }

        return retInt;
    }

}
