package Module3;

	import Module1.*;
	import java.time.LocalDate;

	public class GenericsMain {
	    public static void main(String[] args) {
	        // ✅ Create repositories for different object types
	        GenericsRepository<Book> bookRepo = new GenericsRepository<>();
	        GenericsRepository<Member> memberRepo = new GenericsRepository<>();
	        GenericsRepository<Transaction> transactionRepo = new GenericsRepository<>();

	        // ✅ Add books
	        Book b1 = new Book("B101", "Java Programming", "James Gosling");
	        Book b2 = new Book("B102", "Database Systems", "C.J. Date");
	        bookRepo.add(b1);
	        bookRepo.add(b2);

	        // ✅ Add members
	        Member m1 = new Member("M001", "Akshitha");
	        Member m2 = new Member("M002", "Ravi");
	        memberRepo.add(m1);
	        memberRepo.add(m2);

	        // ✅ Add transactions
	        Transaction t1 = new Transaction("B101", "M001", LocalDate.now().minusDays(20), LocalDate.now());
	        Transaction t2 = new Transaction("B102", "M002", LocalDate.now().minusDays(10), LocalDate.now());
	        transactionRepo.add(t1);
	        transactionRepo.add(t2);

	        // ✅ Display all collections
	        System.out.println("📚 All Books:");
	        bookRepo.displayAll();

	        System.out.println("\n👤 All Members:");
	        memberRepo.displayAll();

	        System.out.println("\n📄 All Transactions:");
	        transactionRepo.displayAll();

	        // ✅ Demonstrate type safety (uncommenting below line will cause compile-time error)
	        // bookRepo.add(new Member("M999", "Test")); // ❌ Invalid — generic type mismatch

	        System.out.println("\n✅ Generics Module executed successfully!");
	    }
	}


