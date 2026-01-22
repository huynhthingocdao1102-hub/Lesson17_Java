import java.util.List;

public class FindMaxValue {
    public static int findMax(List<Integer> numbers) {
        if (numbers == null || numbers.isEmpty()) {
            throw new IllegalArgumentException("Danh sách rỗng, không thể tìm max");
        }

        int max = numbers.get(0);
        for (int i = 1; i < numbers.size(); i++) {
            if (max < numbers.get(i)) {
                max = numbers.get(i);
            }
        }
        return max;
    }

    public static void main(String[] args) {
        ReadAndWriteFile readAndWriteFile = new ReadAndWriteFile();
        List<Integer> numbers = readAndWriteFile.readFile("TH_MaxValue\\src\\numbers.txt");

        try {
            int maxValue = findMax(numbers);
            readAndWriteFile.writeFile("TH_MaxValue\\src\\result.txt", maxValue);
        } catch (IllegalArgumentException e) {
            System.err.println(e.getMessage());
        }
    }
}