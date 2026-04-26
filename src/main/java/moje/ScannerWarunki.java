package moje;
import java.util.Scanner;

public class ScannerWarunki {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Podaj liczbe");
        int liczba = scanner.nextInt();

        if (liczba > 0) {
            System.out.println("Liczba jest dodatnia");
        } else if (liczba < 0) {
            System.out.println("Liczba jest ujemna");
        } else {
            System.out.println("Liczba jest zerem");
        }

        scanner.close();
    }
}