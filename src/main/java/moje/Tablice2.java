package moje;

public class Tablice2 {
    public static void main(String[] args) {
        int[] liczby = {3, 2, 2, 9, 5};

        for (int i = 0; i < liczby.length; i++) {
            System.out.println(liczby[i]);
        }
        //Max
        int max = liczby[0];
        for (int i = 0; i < liczby.length; i++) { //i++ = i+1
            if (liczby[i] > max) {
                max = liczby[i];
            }
        }
        System.out.println("Max: " + max);
        //Min
        int min = liczby[0];
        for (int i = 1; i < liczby.length; i++){
            if (liczby[i] < min)
                min = liczby[i];
        }
        System.out.println("Min: " + min);
    }
}
