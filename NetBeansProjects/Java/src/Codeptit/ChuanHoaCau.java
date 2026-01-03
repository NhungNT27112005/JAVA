import java.util.*;

public class ChuanHoaCau {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        StringBuilder sb = new StringBuilder();

        // Đọc toàn bộ input
        while (sc.hasNextLine()) {
            String line = sc.nextLine().trim();
            if (line.isEmpty()) continue;

            // Nếu dòng chưa có dấu ngắt ở cuối thì thêm dấu chấm
            if (!line.matches(".*[.!?]$")) {
                line += ".";
            }
            sb.append(line).append(" ");
        }
        sc.close();

        // Tách câu theo dấu ngắt
        String text = sb.toString().trim();
        String[] sentences = text.split("(?<=[.!?])");

        for (String s : sentences) {
            s = s.trim().toLowerCase();            // chuẩn hóa thường
            s = s.replaceAll("\\s+", " ");         // xóa khoảng trắng thừa

            if (s.isEmpty()) continue;

            // Viết hoa chữ cái đầu
            char first = Character.toUpperCase(s.charAt(0));
            String result = first + s.substring(1);

            System.out.println(result);
        }
    }
}
