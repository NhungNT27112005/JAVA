/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Codeptit.OOP;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.Scanner;

/**
 *
 * @author Admin
 */
public class Quanlybaitapnhom2 {
    public static class SV{
        private String ma, ten, sdt;
        private int stt;

        public SV(String ma, String ten, String sdt, int stt) {
            this.ma = ma;
            this.ten = ten;
            this.sdt = sdt;
            this.stt = stt;
        }

        @Override
        public String toString() {
            return ma +" " + ten + " " + sdt +" "+ stt ; 
        }   
    }
    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int m = sc.nextInt();
        ArrayList<SV> a = new ArrayList<>();
        for(int i=0;i<n;i++){
            sc.nextLine();
            SV s = new SV(sc.nextLine(), sc.nextLine(), sc.nextLine(), sc.nextInt());
            a.add(s);
        }
        a.sort(new Comparator<SV>() {
            @Override
            public int compare(SV o1, SV o2) {
                return o1.ma.compareTo(o2.ma);
            }
        });
        sc.nextLine();
        String[] baitap = new String[m+1];
        for (int i=1;i<= m;i++){
            baitap[i] = sc.nextLine();
        }
        for(SV i: a){
            System.out.print(i +" ");
            System.out.print(baitap[i.stt]);
            System.out.println("");
        }
    }
}
/*
5 2
B17DTCN001
Nguyen Chi  Linh
0987345548
1
B17DTCN011
Vu Viet Thang
0981234567
1
B17DTCN023
Pham Trong Thang
0992123456
1
B17DTCN022
Nguyen Van  Quyet
0977865432
2
B17DTCN031
Ngo Thanh Vien
0912313111
2
Xay dung website ban dien thoai truc tuyen
Xay dung ung dung quan ly benh nhan Covid-19
*/