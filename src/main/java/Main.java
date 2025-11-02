import Service.UserServise;
import dao.UserRepository;
import madel.User;

public class Main {
    public static void main(String[] args) {
        User user= new User();
        UserServise UserServise=new UserServise(new UserRepository());
        UserServise.printUser();
    }
}
