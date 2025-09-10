public class Main {
    public static void main(String[] args) {

         // Aggregation Represents a "Has-a" relationship between objects.
        //one object contain another object as part of irs structure,
        // but the contained object can exist independently

        Book book1 = new Book("Blossoms of the Savannah",302);
        Book book2 = new Book("Kigogo",51);
        Book book3 = new Book("Chozi la Heri",172);

        Book[] books = {book1,book2,book3};
      /* System.out.println(book1.displayInfo());
        System.out.println(book2.displayInfo());
        System.out.println(book3.displayInfo());

        for(Book book: books){
            System.out.println(book.displayInfo());

        }*/

        Library  library = new Library("KNLL",1956,books);
        library.displayInfo();



    }
}