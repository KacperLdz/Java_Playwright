package moje.PageObjectMindset;

public class TestLoginTest {
    public static void main(String[] args) {

        LoginPage loginPage = new LoginPage();

        String[] logins = {"admin", "admin", "user"};
        String[] passwords = {"1234", "wrong", "1234"};

        int passed = 0;
        int failed = 0;

        for (int i = 0; i < logins.length; i++) {

            boolean result = loginPage.login(logins[i], passwords[i]);

            if (result) {
                System.out.println(logins[i] + " → PASS");
                passed++;
            } else {
                System.out.println(logins[i] + " → FAIL");
                failed++;
            }
        }

        System.out.println("TOTAL: " + logins.length);
        System.out.println("PASSED: " + passed);
        System.out.println("FAILED: " + failed);
    }
}