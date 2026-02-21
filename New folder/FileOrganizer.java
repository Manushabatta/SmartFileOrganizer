import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;

public class FileOrganizer {

    public static void main(String[] args) {

        // Change this path to your folder location
        String folderPath = "C:\\Users\\manus\\OneDrive\\Documents";

        File folder = new File(folderPath);

        if (!folder.exists() || !folder.isDirectory()) {
            System.out.println("Invalid folder path!");
            return;
        }

        File[] files = folder.listFiles();

        if (files == null) {
            System.out.println("No files found.");
            return;
        }

        for (File file : files) {

            if (file.isFile()) {

                String fileName = file.getName();
                String extension = getFileExtension(fileName);

                String destinationFolder = getFolderName(extension);

                File newFolder = new File(folderPath + "\\" + destinationFolder);

                if (!newFolder.exists()) {
                    newFolder.mkdir();
                }

                File destinationFile = new File(newFolder, fileName);

                try {
                    Files.move(file.toPath(), destinationFile.toPath(),
                            StandardCopyOption.REPLACE_EXISTING);

                    System.out.println(fileName + " moved to " + destinationFolder);

                } catch (IOException e) {
                    System.out.println("Error moving file: " + fileName);
                }
            }
        }

        System.out.println("File organization completed!");
    }

    // Method to get file extension
    public static String getFileExtension(String fileName) {

        int lastDot = fileName.lastIndexOf(".");

        if (lastDot == -1) {
            return "";
        }

        return fileName.substring(lastDot).toLowerCase();
    }

    // Method to decide folder based on extension
    public static String getFolderName(String extension) {

        switch (extension) {

            case ".jpg":
            case ".jpeg":
            case ".png":
            case ".gif":
                return "Images";

            case ".mp4":
            case ".mkv":
            case ".avi":
                return "Videos";

            case ".pdf":
            case ".docx":
            case ".txt":
            case ".pptx":
                return "Documents";

            case ".mp3":
            case ".wav":
                return "Music";

            default:
                return "Others";
        }
    }
}
