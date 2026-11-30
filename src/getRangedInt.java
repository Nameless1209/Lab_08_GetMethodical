import java.util.Scanner;

public class getRangedInt {
    public static int getRanInt(Scanner pipe, String prompt, int low, int high) {
        int retInt = 0; // Set this to zero length. Loop runs until it isn't
        boolean good = false;


        do {

            System.out.print("\n" + prompt + ": "); // show prompt add space
            retInt = pipe.nextInt();
            if (retInt <= high && retInt >= low) {
                good = true;
            }
        }while (!good);

        return retInt;
    }
}
