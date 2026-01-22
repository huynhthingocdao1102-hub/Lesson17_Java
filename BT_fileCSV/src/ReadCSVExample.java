import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class ReadCSVExample {
    public static void main(String[] args) {
        String filePath = "BT_fileCSV\\src\\countries.csv";

        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
            String line;

            while ((line = br.readLine()) != null) {

                String[] data = line.split(",");

                int id = Integer.parseInt(data[0]);
                String code = data[1].replace("\"", "");
                String name = data[2].replace("\"", "");

                System.out.println(
                        "ID: " + id +
                                ", Code: " + code +
                                ", Name: " + name
                );
            }
        } catch (IOException e) {
            System.out.println("Lỗi đọc file!");
        }
    }
}
