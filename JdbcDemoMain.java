package Module4;


	public class JdbcDemoMain {
	    public static void main(String[] args) {
	        // ✅ Create table and insert sample fine data
	        DatabaseConnector.createTable();
	        DatabaseConnector.insertFine("B101", "Akshitha", 10.0);
	        DatabaseConnector.insertFine("B102", "Ravi", 6.0);

	        // ✅ Display data from the database
	        System.out.println("\n📊 All Fine Records from Database:");
	        DatabaseConnector.displayFines();
	    }
	}

