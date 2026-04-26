package moje;

import java.util.ArrayList;

public class ARRAYLIST2 {
    public static void main(String[] args) {
        ArrayList<String> users = new ArrayList<>();
        users.add("Ala");
        users.add("Ola");
        users.add("Jan");
        users.add("Kasia");

        for (int i = 0; i < users.size(); i++) {
            System.out.println(users.get(i));
        }

    }
}
