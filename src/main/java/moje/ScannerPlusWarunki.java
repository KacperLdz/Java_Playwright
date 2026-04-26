package moje;

import java.util.Scanner;

import java.util.Scanner;

public class ScannerPlusWarunki {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("Podaj liczbe:");
            int liczba = scanner.nextInt();

            if (liczba == 0) {
                System.out.println("Koniec programu");
                break;
            }

            if (liczba > 0) {
                System.out.println("Liczba jest dodatnia");
            } else {
                System.out.println("Liczba jest ujemna");
            }
        }

        scanner.close();
    }
}