package dao;

import madel.User;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class UserRepository {                                   // data ile bagli isediyi ucun bele adlandirilir.

    public List<User> getUsers(){  //-->Bu method vasitesiyle dataBasedeki datalarv oxunur

           loadDriver();
           try(
                Connection connection = DriverManager.getConnection( //-----> bu hisse file -lardaki kimi try( yazilib) avtomatik close edile biler. atomatic-closable toremesidir.
                        "jdbc:postgresql://localhost:5432/postgres",
                        "postgres",
                        "postgres")
           )
           {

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

        return Users;

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

    }


  public void addUser(User user){
         loadDriver();


      try(Connection connection = DriverManager.getConnection( //-----> bu hisse file -lardaki kimi try( yazilib) avtomatik close edile biler. atomatic-closable toremesidir.
                      "jdbc:postgresql://localhost:5432/postgres",
                      "postgres",
                      "postgres");                             //User-dan data gelir ve dataBase yazilir


      ) {
          connection.setAutoCommit(false);
          PreparedStatement preparedStatement=connection.prepareStatement(  // SQL yazdigimiz INSERT INTO  fuksiyasini yerine yetir
                  "INSERT INTO users(name,surname,age)"+    //DataBase -de id ,datatime default teyin edilir ona ogre onlari vermirik.
                          "VALUES (?,?,?)");

          preparedStatement.setString(1, user.getName());
          preparedStatement.setString(2, user.getSurname());
          preparedStatement.setInt(3, user.getAge());


           preparedStatement.execute();

           connection.commit();


      }catch (SQLException e) {
          throw new RuntimeException(e);
      }

  }
// ID ile data elde etmek
  public User userId(int id){

        loadDriver();

        try( Connection connection = DriverManager.getConnection( //-----> bu hisse file -lardaki kimi try( yazilib) avtomatik close edile biler. atomatic-closable toremesidir.
                "jdbc:postgresql://localhost:5432/postgres",
                "postgres",
                "postgres")
        ) {

            PreparedStatement preparedStatement=connection.
                    prepareStatement("SELECT *FROM users Where id=?"); // SQL sorgusu
            preparedStatement.setInt(1,id);

            ResultSet resultSet = preparedStatement.executeQuery();  //execute icra et yeni sorgunu icra et


            if (resultSet.next()) {
                User user = new User();
                user.setId(resultSet.getInt("id"));
                user.setName(resultSet.getString("name"));
                user.setSurname(resultSet.getString("surname"));
                user.setAge(resultSet.getInt("age"));
                user.setCreat_date(Objects.isNull(resultSet.getString("creat_date"))
                        ? null : resultSet.getDate("creat_date").toLocalDate().atStartOfDay());// null deyer gelse

                return user;
            }



        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

     return null;
  }



     private static void loadDriver() {  //--> bu method bir nov java ile SQL arasinda tercume rolu oynayir.  Drive baglantisi olmadan diger menvelerle is gorule bilmez
        try {
            Class.forName("org.postgresql.Driver");
        } catch (ClassNotFoundException e) {
            throw new RuntimeException(e);
        }
    }

}
