package interfaces;

import java.util.Scanner;

public interface KeyPressingContinue {

    static void pressAnyKeyToContinue(Scanner scanner) {
        System.out.println();
        System.out.print("Нажмите Enter для продолжения...");
        scanner.nextLine();
    }

}
