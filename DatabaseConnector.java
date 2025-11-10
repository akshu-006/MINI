package Module4;


	import java.sql.*;

	public class DatabaseConnector {
	    private static final String URL = "jdbc:mysql://localhost:3306/library_db";
	    private static final String USER = "root";
	    private static final String PASSWORD ="Akshi@123";

	    public static Connection connect() throws SQLException {
	        return DriverManager.getConnection(URL, USER, PASSWORD);
	    }

	    public static void createTable() {
	        String sql = "CREATE TABLE IF NOT EXISTS fines (" +
	                     "id INT AUTO_INCREMENT PRIMARY KEY, " +
	                     "book_id VARCHAR(20), " +
	                     "member_name VARCHAR(50), " +
	                     "fine_amount DOUBLE)";
	        try (Connection con = connect(); Statement st = con.createStatement()) {
	            st.execute(sql);
	            System.out.println("✅ Table 'fines' ready in database.");
	        } catch (SQLException e) {
	            e.printStackTrace();
	        }
	    }

	    public static void insertFine(String bookId, String memberName, double fineAmount) {
	        String sql = "INSERT INTO fines (book_id, member_name, fine_amount) VALUES (?, ?, ?)";
	        try (Connection con = connect(); PreparedStatement ps = con.prepareStatement(sql)) {
	            ps.setString(1, bookId);
	            ps.setString(2, memberName);
	            ps.setDouble(3, fineAmount);
	            ps.executeUpdate();
	            System.out.println("💾 Fine inserted successfully!");
	        } catch (SQLException e) {
	            e.printStackTrace();
	        }
	    }

	    public static void displayFines() {
	        String sql = "SELECT * FROM fines";
	        try (Connection con = connect(); Statement st = con.createStatement(); ResultSet rs = st.executeQuery(sql)) {
	            while (rs.next()) {
	                System.out.println("📚 " + rs.getString("book_id") +
	                                   " | 👤 " + rs.getString("member_name") +
	                                   " | 💰 " + rs.getDouble("fine_amount"));
	            }
	        } catch (SQLException e) {
	            e.printStackTrace();
	        }
	    }
	}


