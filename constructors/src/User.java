public class User {

    String username;
    String email;
    int age;
    String password;

    User(){
        this.username="Guest";
        this.email ="Not provided";
        this.age = 0;
        this.password="None";
    }
    User(String username){
        this.username = username;
        this.email = "Not provided";
        this.age = 0;
        this.password = "None";
    }
    User(String username,String email){
        this.username = username;
        this.email = email;
        this.age = 0;
        this.password = "None";
    }
    User(String username,String email,int age){
        this.username = username;
        this.email = email;
        this.age = age;
        this.password = "None";
    }
    User(String username,String email,int age, String password){
        this.username = username;
        this.email = email;
        this.age = age;
        this.password = password;
    }
}
