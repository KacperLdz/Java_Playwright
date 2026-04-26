package moje.Obiekty;

public class MathUtilsMain {
    public static void main(String[] args) {

        MathUtils math = new MathUtils();

        int wynik1 = math.multiply(3, 4);
        int wynik2 = math.subtract(10, 5);

        System.out.println("Multiply: " + wynik1);
        System.out.println("Subtract: " + wynik2);
    }
}