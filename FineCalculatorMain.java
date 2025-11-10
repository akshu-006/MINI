package Module2;
	import Module1.*;
	import java.util.List;

	public class FineCalculatorMain {
	    public static void main(String[] args) {
	        // ✅ Setup a library system (from Module 1)
	        Library library = new Library();

	        Book b1 = new Book("B101", "Java Programming", "James Gosling");
	        Member m1 = new Member("M001", "Akshitha");
	        library.addBook(b1);
	        library.addMember(m1);

	        // Simulate issue & return
	        library.issueBook("B101", "M001");

	        // manually set a return date after 20 days (6 days late)
	        Transaction t = library.getTransactions().get(0);
	        t.setReturnDate(t.getIssueDate().plusDays(20));

	        // ✅ Calculate fines
	        FineCalculator fineCalculator = new DefaultFineCalculator();
	        FileHandler fileHandler = new FileHandler();

	        List<Transaction> transactions = library.getTransactions();
	        fileHandler.saveFines(transactions, fineCalculator);
	        fileHandler.readFines();
	    }
	}


