package moje.PageObjectMindset;


public class LoginPage {


    // dane "z systemu"
    private String correctLogin = "admin";
    private String correctPassword = "1234";

    // metoda logowania
    public boolean login(String login, String password) {

        if (login.equals(correctLogin) && password.equals(correctPassword)) {
            return true;
        } else {
            return false;
        }
    }
}