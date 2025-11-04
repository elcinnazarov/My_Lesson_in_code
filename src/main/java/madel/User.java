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


    public User() {

    }

    public User(Integer id, String name, String surname, Integer age, LocalDateTime createdDate) {
        this.id = id;
        this.name = name;
        this.surname = surname;
        this.age = age;
        this.creat_date = createdDate;
    }

}
