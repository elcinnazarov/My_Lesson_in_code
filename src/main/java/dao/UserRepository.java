package dao;

import madel.User;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class UserRepository {                                   // data ile bagli isediyi ucun bele adlandirilir.

    public List<User> getUsers(){                                      // data BASE den user goturmek dir meqsed
                                                                  // Class burada reflection-dir.
                                                                 //forName- bize sadece lcassin adini demekle biz onu yukleye bilir.
        try {
                                                                   /*"org.postgresql.Driver"- bu lib sadece code yigimi kimi bir seydir */
            Class.forName("org.postgresql.Driver");
                                                                    //DriverManeger- bir basa SQL den gelir.
                                                                      //biz bu yolla DataBase baglaniriq.
            Connection connection = DriverManager.getConnection( //-----> bu hisse file -lardaki kimi try( yazilib) avtomatik close edile biler. atomatic-closable toremesidir.
                    "jdbc:postgresql://localhost:5432/postgres",
                    "postgres",
                    "postgres");

            Statement statement = connection.createStatement();
            ResultSet resultSet = statement.executeQuery("select *  from users");//Burada SQL sorğusu göndərilir və nəticə geri qaytarılır.


            List<User> Users= new ArrayList<>();

            while (resultSet.next()){

                User user=new User();
                user.setId(resultSet.getInt("id")); // "id"- dataBase de olan column adidir. eyni olmalidir
                user.setName(resultSet.getString("name"));
                user.setSurname(resultSet.getString("surname"));
                user.setAge(resultSet.getInt("age"));

                user.setCreat_date(Objects.isNull(resultSet.getString("creat_date"))
                        ? null : resultSet.getDate("creat_date").toLocalDate().atStartOfDay());// null deyer gelse
                Users.add(user);
            }
             connection.close();                               // DataBase ile elaqe qurulduqdan sonra baglanmalidir.Memory-de elave yer tutmasin
        return Users;

        } catch (ClassNotFoundException | SQLException e) {
            throw new RuntimeException(e);
        }

    }
}
