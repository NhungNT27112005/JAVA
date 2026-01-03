/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Codeptit.OOP;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.LinkedHashMap;
import java.util.Scanner;

/**
 *
 * @author Admin
 */
public class Luonmuatrungbinh {
    public static class LM {
        private String ten;       // tên trạm
        private double tongMua;   // tổng lượng mưa tại trạm
        private long tongPhut;    // tổng thời gian mưa (phút)

        // Constructor đầu tiên — nhận một lần đo
        public LM(String ten, String start, String end, int mua) throws ParseException {
            this.ten = ten;
            SimpleDateFormat d = new SimpleDateFormat("HH:mm"); // dùng HH (24h)
            Date bd = d.parse(start);
            Date kt = d.parse(end);
            long diff = (kt.getTime() - bd.getTime()) / (1000 * 60); // phút
            this.tongMua = mua;
            this.tongPhut = diff;
        }

        // Khi có thêm một lần mưa ở cùng trạm → cộng dồn vào trạm cũ
        public void add(String start, String end, int mua) throws ParseException {
            SimpleDateFormat d = new SimpleDateFormat("HH:mm");
            Date bd = d.parse(start);
            Date kt = d.parse(end);
            long diff = (kt.getTime() - bd.getTime()) / (1000 * 60);
            this.tongMua += mua;
            this.tongPhut += diff;
        }

        // Tính lượng mưa trung bình mỗi giờ (60 phút)
        public double avg() {
            double res = tongMua * 60.0 / tongPhut;  // công thức đúng
            return Math.round(res * 100.0) / 100.0;  // làm tròn 2 chữ số thập phân
        }

        // In kết quả
        public void in(int id) {
            System.out.printf("T%02d %s %.2f\n", id, ten, avg());
        }
    }

    public static void main(String[] args) throws ParseException {
        Scanner sc = new Scanner(System.in);
        int n = Integer.parseInt(sc.nextLine()); // số lượt đo

        LinkedHashMap<String, LM> map = new LinkedHashMap<>();

        for (int i = 0; i < n; i++) {
            String ten = sc.nextLine();
            String start = sc.nextLine();
            String end = sc.nextLine();
            int mua = Integer.parseInt(sc.nextLine());

            // Nếu trạm này đã có trong map → cộng thêm
            if (map.containsKey(ten)) {
                map.get(ten).add(start, end, mua);
            } else {
                map.put(ten, new LM(ten, start, end, mua));
            }
        }

        int id = 1;
        for (LM x : map.values()) {
            x.in(id++);
        }
    }
}

/*
10
Dong Anh
07:30
08:00
60
Cau Giay
07:45
08:12
50
Soc Son
08:00
09:15
78
Dong Anh
18:50
20:00
88
Cau Giay
19:01
20:00
77
Soc Son
19:06
20:21
66
Dong Anh
21:00
21:40
49
Cau Giay
21:50
22:20
68
Dong Anh
22:15
23:45
30
Cau Giay
22:50
23:45
35
*/
