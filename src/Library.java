import java.util.ArrayList;

public class Library {
    private ArrayList<Book> books = new ArrayList<>();
    private ArrayList<Reader> readers = new ArrayList<>();

    public void addBook(Book book) {
        books.add(book);
        System.out.println("Book added: " + book);
    }

    public void removeBook(String isbn) {
        books.removeIf(book -> book.getIsbn().equals(isbn));
        System.out.println("Book removed (ISBN: " + isbn + ")");
    }

    public void registerReader(Reader reader) {
        readers.add(reader);
        System.out.println("Reader registered: " + reader);
    }

    public void issueBook(String isbn) {
        for (Book book : books) {
            if (book.getIsbn().equals(isbn) && book.getCopies() > 0) {
                book.borrowBook();
                System.out.println("Book issued: " + isbn);
                return;
            }
        }
        System.out.println("Book not available");
    }

    public void returnBook(String isbn) {
        for (Book book : books) {
            if (book.getIsbn().equals(isbn)) {
                book.returnBook();
                System.out.println("Book returned: " + isbn);
                return;
            }
        }
    }
}