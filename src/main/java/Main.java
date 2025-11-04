import Service.UserServise;
import dao.UserRepository;
import madel.User;

import java.time.LocalDateTime;

public class Main {
    public static void main(String[] args) {
        User user= new User();

        UserServise UserServise=new UserServise(new UserRepository());
        //UserServise.addUser(new User(26,"Elcin","Nezerov",23,LocalDateTime.now()));
        //UserServise.addUser(new User(998,"ELnaaa","BABAyev",43,LocalDateTime.now()));
        User data= UserServise.printIdUser(1);
        System.out.println(data.toString());

    }
}
