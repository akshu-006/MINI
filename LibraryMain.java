package Module1;

public class LibraryMain {
    public static void main(String[] args) {
        Library library = new Library();

        Book b1 = new Book("B101", "Java Programming", "James Gosling");
        Book b2 = new Book("B102", "Database Systems", "C.J. Date");
        library.addBook(b1);
        library.addBook(b2);

        Member m1 = new Member("M001", "Akshitha");
        Member m2 = new Member("M002", "Ravi");
        library.addMember(m1);
        library.addMember(m2);

        library.issueBook("B101", "M001");
        library.returnBook("B101", "M001");
    }
}
