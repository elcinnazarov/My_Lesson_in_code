package ObjectOutPutSream;

import java.io.Serializable;

public class User implements Serializable {
    private  static  final  int ID= 2343;
    public String name;
    public String surname;
    String CardNumber;
    transient String   Password;

    public User(String name,String surname,String CardNumber,String Password) {

       this.name=name;
       this.surname=surname;
       this.CardNumber=CardNumber;
       this.Password=Password;
    }
}
