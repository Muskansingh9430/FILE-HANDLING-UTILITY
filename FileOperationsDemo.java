import java.io.*;
import java.util.Scanner;

public class FileOperationsDemo {

    // Method to write content to a file (overwrite if file already exists)
    public static void writeToFile(String fileName, String content) {
        try (FileWriter writer = new FileWriter(fileName)) {
            writer.write(content);
            System.out.println("✅ File written successfully.");
        } catch (IOException e) {
            System.out.println("⚠ Error writing to file: " + e.getMessage());
        }
    }

    // Method to read content from a file
    public static void readFromFile(String fileName) {
        try (BufferedReader reader = new BufferedReader(new FileReader(fileName))) {
            String line;
            System.out.println("\n📖 File Content:");
            while ((line = reader.readLine()) != null) {
                System.out.println(line);
            }
        } catch (IOException e) {
            System.out.println("⚠ Error reading file: " + e.getMessage());
        }
    }

    // Method to modify file by appending new content
    public static void appendToFile(String fileName, String content) {
        try (FileWriter writer = new FileWriter(fileName, true)) {
            writer.write("\n" + content);
            System.out.println("✏ Content appended successfully.");
        } catch (IOException e) {
            System.out.println("⚠ Error appending to file: " + e.getMessage());
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String fileName = "example.txt";  // File name

        // Step 1: Write initial content
        System.out.println("Enter initial text to write into the file:");
        String initialContent = sc.nextLine();
        writeToFile(fileName, initialContent);

        // Step 2: Read the file content
        readFromFile(fileName);

        // Step 3: Modify file by appending new content
        System.out.println("\nEnter new text to append to the file:");
        String newContent = sc.nextLine();
        appendToFile(fileName, newContent);

        // Step 4: Display final file content
        readFromFile(fileName);

        sc.close();
    }
}
