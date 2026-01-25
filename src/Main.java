public class Main {
    public static void main(String[] args) {

        Library library = new Library();

        Book b1 = new Book("Clean Code", "Robert Martin", "111", 3);
        Book b2 = new Book("Java Basics", "James Gosling", "222", 2);

        library.addBook(b1);
        library.addBook(b2);

        Reader r1 = new Reader("Aruzhan", 1);
        Reader r2 = new Reader("Dias", 2);

        library.registerReader(r1);
        library.registerReader(r2);

        library.issueBook("111");
        library.issueBook("111");
        library.returnBook("111");

        library.removeBook("222");
    }
}