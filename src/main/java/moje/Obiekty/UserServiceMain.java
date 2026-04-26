package moje.Obiekty;

public class UserServiceMain {
    public static void main(String[] args) {
        UserService service = new UserService();
        boolean result1 = service.isValidUser("admin");
        boolean result2 = service.isValidUser("Jan");

        if (result1){
            System.out.println("User Valid");
        }else {
            System.out.println("User not Valid");
        }
        if (result2){
            System.out.println("User Valid");
        }else {
            System.out.println("User not Valid");
        }

    }

}
