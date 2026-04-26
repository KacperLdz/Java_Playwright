package moje;

public class ZadanieLoginTest {
    public static void main(String[] args) {
        String correctLogin = "admin";
        String correctPassword = "1234";

        String inputLogin = "admin";
        String inputPassword = "1234";

        boolean loginCorrect = inputLogin.equals(correctLogin);
        boolean passwordCorrect = inputPassword.equals(correctPassword);

        if (loginCorrect && passwordCorrect) {
            System.out.println("Login successful");
        } else {
            System.out.println("Login failed");
        }
    }
}
