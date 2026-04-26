package moje;

public class WarunkiZadanie {
    public static void main(String[] args) {
        int liczba = 10;

        if (liczba > 0) {
            System.out.println("Liczba jest dodatnia");
        } else if (liczba < 0) {
            System.out.println("Liczba jest ujemna");
        } else {
            System.out.println("Liczba jest zerem");
        }
    }
}