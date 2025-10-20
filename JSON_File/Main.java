package JSON_File;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.DatabindException;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Stream;

public class Main {

    public static void main(String[] args)  {
        /*
        ilk once ilk User Liste-e elave etmek lazimdir ki, sonra xeta olmasin.
        Meqsed burada her defe yeni obyekt elave edildikde evvelki datanin uzerine gelsin.
        data itkisi bas vermesin .

        You need to add it to the first User List to avoid errors later.
        The goal here is to overwrite the previous data every time a new object is added.
        data loss will not stop.
         */
        List<User> List=new ArrayList<>();
        User user1 = new User("Jony", "Thile", "3454");
        List.add(user1);
        try {
            ObjectMapper mapper = new ObjectMapper();
            File File= new File("Eser.json");
            mapper.writeValue(File, List);
            System.out.println("User write successful");
            List= mapper.readValue(File, new TypeReference<List<User>>() {});
            List.add(new User("Napaleon","Hell","wr4er"));
            List.add(new User("CEK","Li","4565t"));

            mapper.writerWithDefaultPrettyPrinter().writeValue(File,List);
            List= mapper.readValue(File, new TypeReference<List<User>>() {});
            List<User> filteredUser = List.stream().
                    map(user -> user).filter((User user) -> user.getCardNumber().contains("4")).
                    toList();
            filteredUser.forEach(user -> System.out.println(user.getName()));

        } catch (Exception e) {
            e.printStackTrace();
        }
}}
