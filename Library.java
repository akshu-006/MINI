
package Module1;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Library {
    private List<Book> books;
    private List<Member> members;
    private List<Transaction> transactions;

    public Library() {
        books = new ArrayList<>();
        members = new ArrayList<>();
        transactions = new ArrayList<>();
    }

    public void addBook(Book book) {
        books.add(book);
    }

    public void addMember(Member member) {
        members.add(member);
    }

    public Transaction issueBook(String bookId, String memberId) {
        Book book = findBook(bookId);
        Member member = findMember(memberId);

        if (book == null) {
            System.out.println("❌ Book not found!");
            return null;
        }
        if (member == null) {
            System.out.println("❌ Member not found!");
            return null;
        }
        if (!book.isAvailable()) {
            System.out.println("⚠️ Book already issued!");
            return null;
        }

        book.setAvailable(false);
        Transaction t = new Transaction(bookId, memberId, LocalDate.now(), null);
        transactions.add(t);
        System.out.println("✅ Book '" + book.getTitle() + "' issued to " + member.getName());
        return t;
    }

    public void returnBook(String bookId, String memberId) {
        for (Transaction t : transactions) {
            if (t.getBookId().equals(bookId) && 
                t.getMemberId().equals(memberId) && 
                t.getReturnDate() == null) {

                t.setReturnDate(LocalDate.now());
                Book b = findBook(bookId);
                if (b != null) b.setAvailable(true);

                System.out.println("📘 Book returned successfully on " + LocalDate.now());
                return;
            }
        }
        System.out.println("⚠️ No matching transaction found for return.");
    }

    private Book findBook(String bookId) {
        for (Book b : books) {
            if (b.getBookId().equals(bookId))
                return b;
        }
        return null;
    }

    private Member findMember(String memberId) {
        for (Member m : members) {
            if (m.getMemberId().equals(memberId))
                return m;
        }
        return null;
    }

    public List<Transaction> getTransactions() {
        return transactions;
    }
}
