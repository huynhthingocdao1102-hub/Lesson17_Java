import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class FileCopyUtil {

    public static int copy(String sourcePath, String targetPath) {

        File sourceFile = new File(sourcePath);
        File targetFile = new File(targetPath);

        // Kiểm tra file nguồn
        if (!sourceFile.exists()) {
            System.out.println("❌ File nguồn không tồn tại!");
            return -1;
        }

        // Kiểm tra file đích
        if (targetFile.exists()) {
            System.out.println("⚠️ File đích đã tồn tại!");
            return -1;
        }

        int charCount = 0;

        try (FileReader reader = new FileReader(sourceFile);
             FileWriter writer = new FileWriter(targetFile)) {

            int ch;
            while ((ch = reader.read()) != -1) {
                writer.write(ch);
                charCount++;
            }

        } catch (IOException e) {
            System.out.println("❌ Lỗi khi đọc/ghi file!");
            return -1;
        }

        return charCount;
    }
}
