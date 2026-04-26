package moje;

import java.util.Scanner;

public class ScannerPlusWarunki2 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Podaj liczbe");
        int liczba = scanner.nextInt();

        if (liczba > 100){
            System.out.println("Liczba jest wieksza od 100");
        } else if (liczba < 100) {
            System.out.println("Liczba jest mniejsza od 100");
        } else {
            System.out.println("Liczba jest rowna 100");

        }
        scanner.close();

    }
}
