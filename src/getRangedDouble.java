import java.util.Scanner;

public class getRangedDouble {
    public static double getRanDuo(Scanner pipe, String prompt, double low, double high) {
        double retDouble = 0; // Set this to zero length. Loop runs until it isn't
        boolean good = false;


        do {

            System.out.print("\n" + prompt + ": "); // show prompt add space
            retDouble = pipe.nextDouble();
            if (retDouble <= high && retDouble >= low) {
                good = true;
            }
        }while (!good);

        return retDouble;
    }
}
