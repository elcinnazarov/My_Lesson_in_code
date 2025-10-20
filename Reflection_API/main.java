package Reflection_API;

import java.io.FileDescriptor;
import java.lang.reflect.Field;
import java.text.Format;
import java.util.ArrayList;
import java.util.List;

public class main {
    public static void main(String[] args) {
        // 1......
        User user=new User("yyyyy"," xxxxxx",5545);
        Class<? extends User> data = user.getClass();//Obyektin sinif referansını götürürsən
        try {
            Field name= data.getDeclaredField("name"); //name adlı sahəni əldə edirsən
            name.setAccessible(true);// Giriş icazəsi verirsən
            String publicValue=(String)name.get(user);// Dəyəri oxuyursan
            System.out.println(publicValue);

        // 2......

            var users = new ArrayList<>();
            users.add(new User("Elay","weferf45",5678));
            users.add(new User("JONY","wefc234",1234));
            users.add(new User("Azer","dfb456",7856));

            /* bize bir list gelir ve biz onun  daxilindeki class-in tipini bilmirik .
            Bu zaman istifade ede bileceyimiz code
             */
            int row =0;
            for (var referances : users){    //List daxilindeki Object-ler goturulur
                row++;
                System.out.println("User "+row);

                Class<?> classreferacnes= referances.getClass();      // Objectlerin Referancesi ele kecirilir
                Field[] fields=  classreferacnes.getDeclaredFields();  //Object daxilindeki butun feild-ler Array-e elave edilir
                for ( var field : fields) {
                    field.setAccessible(true);              // girise icaze ver
                    var value = field.get(referances);      //burada private olan value elde edilir
                    System.out.println(field.getName() +":"+value);

                }
                System.out.println(" ");

            }

        } catch (NoSuchFieldException e) {
            throw new RuntimeException(e);
        } catch (IllegalAccessException e) {
            throw new RuntimeException(e);
        }


    }
}
