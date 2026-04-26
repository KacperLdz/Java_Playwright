package moje.PageObjectMindset;



public class LoginPage2 {

    private String correctLogin = "admin";
    private String correctPassword = "1234";

    public boolean login(String login, String password) {
        return login.equals(correctLogin) && password.equals(correctPassword);
    }
}
