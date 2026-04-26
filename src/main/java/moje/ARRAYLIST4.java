package moje;

import java.util.ArrayList;

public class ARRAYLIST4 {
    public static void main(String[] args) {
        ArrayList<String> users = new ArrayList<>();
        users.add("Jan");
        users.add("Ola");
        users.add("Kasia");

        //wypisuje wszytskich urzytkownikow
        for (int i = 0; i < users.size();i++){
            System.out.println(users.get(i));
        }
        //sprawdzanie czy urzytkownik Ola istneje
        if (users.contains("Ola")) {
            System.out.println("User found");
            return;
        }
        System.out.println("User not found");
    }
}
