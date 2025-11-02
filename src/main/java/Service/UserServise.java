package Service;

import dao.UserRepository;
import madel.User;

import java.util.List;

public class UserServise {

    private UserRepository userRepository;

    public UserServise(UserRepository userRepository){
        this.userRepository=userRepository;

    }

    public void printUser(){

        List<User> users= userRepository.getUsers();
        users.forEach(System.out::println);

    }
}
