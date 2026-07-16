package ui;

import java.util.Scanner;

public class InputHelper {

    public static int readInt(Scanner input, String message) {
        while (true) {
            System.out.println(message);

            try {
                return Integer.parseInt(input.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Wrong input! Input number");
                e.printStackTrace();
            }
        }
    }

}
