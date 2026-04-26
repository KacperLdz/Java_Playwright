package moje;

public class ZadanieListy {
    public static void main(String[] args) {

        int[] liczby = {3, 7, 2, 9, 5};

        // wypisanie tablicy
        for (int i = 0; i < liczby.length; i++) {
            System.out.println("Index: " + i + " : " + liczby[i]);
        }

        // MAX
        int max = liczby[0];
        for (int i = 1; i < liczby.length; i++) {
            if (liczby[i] > max) {
                max = liczby[i];
            }
        }
        System.out.println("Najwieksza liczba to: " + max);

        // MIN
        int min = liczby[0];
        for (int i = 1; i < liczby.length; i++) {
            if (liczby[i] < min) {
                min = liczby[i];
            }
        }
        System.out.println("Najmniejsza liczba to: " + min);
    }
}