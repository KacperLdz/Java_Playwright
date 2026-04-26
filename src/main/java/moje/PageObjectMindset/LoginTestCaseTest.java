package moje.PageObjectMindset;

import java.util.ArrayList;

public class LoginTestCaseTest {
    public static void main(String[] args) {

        LoginPage2 loginPage = new LoginPage2();

        ArrayList<LoginTestCase> testCases = new ArrayList<>();

        LoginTestCase tc1 = new LoginTestCase();
        tc1.login = "admin";
        tc1.password = "1234";
        tc1.expectedResult = true;
        testCases.add(tc1);

        LoginTestCase tc2 = new LoginTestCase();
        tc2.login = "admin";
        tc2.password = "wrong";
        tc2.expectedResult = false;
        testCases.add(tc2);

        LoginTestCase tc3 = new LoginTestCase();
        tc3.login = "user";
        tc3.password = "1234";
        tc3.expectedResult = false;
        testCases.add(tc3);

        int passed = 0;
        int failed = 0;

        for (LoginTestCase tc : testCases) {

            boolean result = loginPage.login(tc.login, tc.password);

            System.out.println(
                    tc.login + " / " + tc.password +
                            " | expected: " + tc.expectedResult +
                            " | actual: " + result
            );

            if (result == tc.expectedResult) {
                System.out.println("→ PASS\n");
                passed++;
            } else {
                System.out.println("→ FAIL\n");
                failed++;
            }
        }

        System.out.println("=== SUMMARY ===");
        System.out.println("PASSED: " + passed);
        System.out.println("FAILED: " + failed);
    }
}