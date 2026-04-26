package moje;

import java.util.ArrayList;

public class ARRAYLIST5 {
    public static void main(String[] args) {

        ArrayList<String> users = new ArrayList<>();
        users.add("Jan");
        users.add("Ola");
        users.add("Kasia");

        if (users.contains("Admin")) {
            System.out.println("Admin already exists");
        } else {
            System.out.println("Admin not found - adding user");
            users.add("Admin");
        }

        // zawsze wypisujemy listę
        for (int i = 0; i < users.size(); i++) {
            System.out.println(users.get(i));
        }
    }
}