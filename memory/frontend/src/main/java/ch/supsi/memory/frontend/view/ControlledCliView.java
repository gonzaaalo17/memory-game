package ch.supsi.memory.frontend.view;

import java.util.Scanner;

/**
 * CLI version of ControlledView.
 * Adds the methods needed to handle text-based interaction:
 * reading input from the user, printing the menu, and injecting the Scanner.
 */

public interface ControlledCliView extends ControlledView {
    void setScanner(Scanner scanner);

    boolean input(String input);

    void show();
}
