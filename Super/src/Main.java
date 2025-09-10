public class Main {
     public static void main (String[] args){
        // super = refers to the parent class
          //       used in the constructors and method overriding
         //calls the parent constructors to initialize attribute

         Person person = new Person("Beverline","Omondi");
         Student student = new Student("Jane","Kamau",5.6);
         Employee employee = new Employee("Peter","Kanui",200000);
         //person
         person.showName();
         //student
         student.showName();
         System.out.println(student.gpa);
         student.showGPA();
         //employee
         employee.showSalary();


     }
}
