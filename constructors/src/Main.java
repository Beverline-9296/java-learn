public class Main {

    public static void main(String[] args){
/* // constructor
        Student student1 = new Student("Sherine", 21,35.5);
        Student student2 = new Student("Beverline", 31,3.5);
        Student student3 = new Student("Debra",18,4.5);
       System.out.println(student1.name);
        System.out.println(student1.age);
        System.out.println(student1.gpa);
        System.out.println(student1.isEnrolled);
        System.out.println(student2.name);
        System.out.println(student2.age);
        System.out.println(student2.gpa);
        System.out.println(student2.isEnrolled);
        System.out.println(student3.name);
        System.out.println(student3.age);
        System.out.println(student3.gpa);
        System.out.println(student3.isEnrolled);

        student1.study();
        student2.study();
        student3.study();
*/
        // constructor overloaded

        User user1 = new User("Janet");
        User user2 = new User("patrick","patric.gmail.com");
        User user3 = new User("Molly","molly@gmail.com",34);
        User user4 = new User("Janet", "john@gmail.com", 23,"@12568hfjo");
        User user5 = new User();
        System.out.println(user1.username);
        System.out.println(user1.email);
        System.out.println(user1.age);
        System.out.println(user1.password);
        System.out.println(user2.username);
        System.out.println(user2.email);
        System.out.println(user2.age);
        System.out.println(user2.password);
        System.out.println(user3.username);
        System.out.println(user3.email);
        System.out.println(user3.age);
        System.out.println(user3.password);
        System.out.println(user4.username);
        System.out.println(user4.email);
        System.out.println(user4.age);
        System.out.println(user4.password);

        System.out.println(user5.username);
        System.out.println(user5.email);
        System.out.println(user5.age);
        System.out.println(user5.password);
    }
}
