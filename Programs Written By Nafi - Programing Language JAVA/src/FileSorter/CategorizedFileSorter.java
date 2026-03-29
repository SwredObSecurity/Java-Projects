package FileSorter;

import java.io.IOException;
import java.nio.file.*;
import java.util.Map;
import java.util.HashMap;
import java.util.Scanner;
import static java.nio.file.StandardCopyOption.REPLACE_EXISTING;

public class CategorizedFileSorter {

    // A map to define our custom categories
    private static final Map<String, String> EXTENSION_MAP = createCategoryMap();

    public static void main(String[] args) {
        try (Scanner keyboard = new Scanner(System.in)) {
            System.out.print("Enter Directory: ");
            Path rootDir = Path.of(keyboard.nextLine());

            if (!Files.exists(rootDir) || !Files.isDirectory(rootDir)) {
                System.err.println("Invalid directory.");
                return;
            }

            try (DirectoryStream<Path> stream = Files.newDirectoryStream(rootDir)) {
                for (Path entry : stream) {
                    if (Files.isDirectory(entry)) continue;

                    String fileName = entry.getFileName().toString();
                    String ext = getFileExtension(fileName);
                    if (ext.isEmpty()) continue;

                    // Step 1: Look up the category name in our map
                    // If the extension isn't in our map, we use the extension as the folder name
                    String category = EXTENSION_MAP.getOrDefault(ext, ext);

                    // Step 2: Define and create the folder (e.g., alpha/Images)
                    Path targetFolder = rootDir.resolve(category);
                    Files.createDirectories(targetFolder);

                    // Step 3: Move the file inside
                    Files.move(entry, targetFolder.resolve(fileName), REPLACE_EXISTING);
                    System.out.println("Moved " + fileName + " to " + category);
                }
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }

    private static Map<String, String> createCategoryMap() {
        Map<String, String> map = new HashMap<>();

        // Grouping Images
        map.put("jpg", "Images");
        map.put("jpeg", "Images");
        map.put("png", "Images");
        map.put("gif", "Images");

        // Grouping Documents
        map.put("pdf", "Documents");
        map.put("docx", "Documents");
        map.put("txt", "Documents");

        // Grouping Executables
        map.put("exe", "Software");
        map.put("msi", "Software");

        return map;
    }

    public static String getFileExtension(String filename) {
        int lastDot = filename.lastIndexOf('.');
        if (lastDot <= 0 || lastDot == filename.length() - 1) return "";
        return filename.substring(lastDot + 1).toLowerCase();
    }
}
