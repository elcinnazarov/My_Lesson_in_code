package Service;

import dao.UserRepository;
import madel.User;

import java.util.List;

public class UserServise {

    private UserRepository userRepository;

    public UserServise(UserRepository userRepository){
        this.userRepository=userRepository;

    }

    public void printUser(User user){

        List<User> users= userRepository.getUsers();
        users.forEach(System.out::println);

    }

    public void addUser(User user){

        userRepository.addUser(user);

    }

    public User printIdUser(int id){

         return userRepository.userId(id);
    }


}
