import java.util.Scanner;

public class getRegExString {
    public static String getRegExStrings(Scanner pipe, String prompt, String regEx){
        String response = "";
        boolean done = false;

        do {
            System.out.print("\n" + prompt + ": ");
            response = pipe.nextLine();
            if (response.matches(regEx)) {
                done = true;
            }
        } while (!done);

        return response;
    }

}
