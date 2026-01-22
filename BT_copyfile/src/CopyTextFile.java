import java.util.Scanner;

public class CopyTextFile {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Nhập đường dẫn file nguồn: ");
        String sourcePath = scanner.nextLine();

        System.out.print("Nhập đường dẫn file đích: ");
        String targetPath = scanner.nextLine();

        int result = FileCopyUtil.copy(sourcePath, targetPath);

        if (result >= 0) {
            System.out.println("✅ Sao chép thành công!");
            System.out.println("📄 Số ký tự trong file: " + result);
        }
    }
}
