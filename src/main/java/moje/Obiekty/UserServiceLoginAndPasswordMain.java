package moje.Obiekty;

public class UserServiceLoginAndPasswordMain {
    public static void main(String[] args) {
        UserServiceLoginAndPassword service = new UserServiceLoginAndPassword();
        boolean result1 = service.login("admin", "admin"); // ok
        boolean result2 = service.login("admin", "1234"); //zle haslo
        boolean result3 = service.login("user", "admin"); //zly login
        boolean result4 = service.login("", "");   // edge case

        System.out.println(result1 ? "Login successful" : "Login failed");
        System.out.println(result2 ? "Login successful" : "Login failed");
        System.out.println(result3 ? "Login successful" : "Login failed");
        System.out.println(result4 ? "Login successful" : "Login failed");

    }
}
