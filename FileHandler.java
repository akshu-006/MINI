package Module2;


import java.io.*;
import java.util.List;
import Module1.Transaction;

public class FileHandler {
    private static final String FILE_NAME = "fines.txt";

    public void saveFines(List<Transaction> transactions, FineCalculator fineCalculator) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(FILE_NAME))) {
            for (Transaction t : transactions) {
                try {
                    double fine = fineCalculator.calculateFine(t);
                    writer.write(t.toString() + " | Fine: Rs." + fine);
                    writer.newLine();
                } catch (FineCalculatorException e) {
                    writer.write(t.toString() + " | " + e.getMessage());
                    writer.newLine();
                }
            }
            System.out.println("✅ Fine details saved to " + FILE_NAME);
        } catch (IOException e) {
            System.out.println("❌ Error saving fines: " + e.getMessage());
        }
    }

    public void readFines() {
        System.out.println("\n📂 Reading Fine Details:");
        try (BufferedReader reader = new BufferedReader(new FileReader(FILE_NAME))) {
            String line;
            while ((line = reader.readLine()) != null) {
                System.out.println(line);
            }
        } catch (IOException e) {
            System.out.println("❌ Error reading fines: " + e.getMessage());
        }
    }
}
