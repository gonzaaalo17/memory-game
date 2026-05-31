package ch.supsi.memory.frontend.model.utility;

import java.util.Scanner;

public class ScannerWrapper implements AutoCloseable{
    private Scanner scanner;

    public ScannerWrapper(){
        scanner = new Scanner(System.in);
    }

    public Scanner getScanner(){
        return scanner;
    }

    @Override
    public void close() throws Exception {
        if (scanner != null)
            scanner.close();
    }
}
