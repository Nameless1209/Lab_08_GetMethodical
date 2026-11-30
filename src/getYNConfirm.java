import java.util.Scanner;

public class getYNConfirm {
    public static boolean getYNCon(Scanner pipe, String prompt){
        boolean retBoo = false;
        String stringYN = "";
        boolean done = false;

        do
        {
            System.out.print("\n" +prompt + ": "); // show prompt add space
            stringYN = pipe.nextLine();

            if (stringYN.equalsIgnoreCase("y")) {
                retBoo = true;
                done = true;
            } else if (stringYN.equalsIgnoreCase("n")) {
                retBoo = false;
                done = true;
            }

        }while(!done) ;

        return retBoo;

    }
}
