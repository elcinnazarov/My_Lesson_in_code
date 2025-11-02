package madel;

import lombok.Data;

import java.time.LocalDateTime;
@Data
public class User {
    private int id;
    private String name;
    private String surname;
    private  int age;
    private LocalDateTime creat_date;


}
