package ObjectOutPutSream;

import java.io.*;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) throws FileNotFoundException {


        try {
            User user1= new User("Jony","thiel ","2343240","3456");
            ObjectOutputStream test =new ObjectOutputStream(
                    new FileOutputStream("ObjectUser.txt"));
            test.writeObject(user1);

             ObjectInputStream User_read= new ObjectInputStream(
                     new FileInputStream("ObjectUser.txt"));

             User userRead= (User) User_read.readObject();
            String name = userRead.name;
            String surname=userRead.surname;
            System.out.println(name + " "+ surname);

        } catch (IOException | ClassNotFoundException e) {
            throw new RuntimeException(e);
        }


    }
}/* Serializasiya nədir?
•  user1 obyektinin sahələri götürülür
•  Java-nın serialization mexanizmi ilə obyekt byte stream-ə çevrilir
•  Fayla yazılır
.
 Faylın içində nə olur?
Faylın içində binary formatda aşağıdakı məlumatlar saxlanır:
•	Sinfin adı (User)
•	Sahələrin dəyərləri ("Jony", "thiel", "2343240", "3456")
•	Java-nın serialization header-i (magic number, version və s.)
Bu fayl insan oxunaqlı deyil, amma ObjectInputStream ilə oxunaraq yenidən User obyektinə çevrilə bilər.
*/