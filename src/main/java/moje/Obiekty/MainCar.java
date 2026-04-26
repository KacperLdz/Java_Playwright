package moje.Obiekty;

public class MainCar {
    public static void main(String[] args) {

        Car car1 = new Car();
        car1.marka = "Fiat";
        car1.model = "126p";
        car1.rok = 1980;

        Car car2 = new Car();
        car2.marka = "BMW";
        car2.model = "X5";
        car2.rok = 2020;

        System.out.println(car1.marka + " " + car1.model + " " + car1.rok);
        System.out.println(car2.marka + " " + car2.model + " " + car2.rok);
    }
}