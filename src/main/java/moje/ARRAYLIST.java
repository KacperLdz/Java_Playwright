package moje;

import java.util.ArrayList;

public class ARRAYLIST {
    public static void main(String[] args) {
        ArrayList<String> users = new ArrayList<>();
        users.add("Jan");
        users.add("Ola");

        for (int i = 0; i < users.size(); i++) {
            System.out.println(users.get(i));
        }
    }
}
