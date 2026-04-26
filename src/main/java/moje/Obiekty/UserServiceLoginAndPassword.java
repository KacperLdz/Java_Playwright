package moje.Obiekty;

public class UserServiceLoginAndPassword {
    public boolean login(String login, String password) {
        return login.equals("admin") && password.equals("admin");
    }
}
