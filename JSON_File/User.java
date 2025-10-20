package JSON_File;



public class User {

     private String name;
     private String surname;
     private String CardNumber;

    public User(){

    }

    public User(String name,String surname,String CardNumber) {

        this.name=name;
        this.surname=surname;
        this.CardNumber=CardNumber;
    }

    public String getCardNumber() {
        return CardNumber;
    }

    public void setCardNumber(String cardNumber) {
        CardNumber = cardNumber;
    }

    public String getSurname() {
        return surname;
    }



    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}

