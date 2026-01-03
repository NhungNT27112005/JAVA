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
public class Sapxepbangtinhcong {
    static int cnt =1;
    public static class TL{
        private String ma;
        private String ten;
        private int luongngay;
        private int snc;
        private String cv;

        public TL(String ten, int luongngay, int snc, String cv) {
            this.ma = String.format("NV%02d", cnt++);
            this.ten = ten;
            this.luongngay = luongngay;
            this.snc = snc;
            this.cv = cv;
        }

        public String getMa() {
            return ma;
        }

        public String getTen() {
            return ten;
        }
        public int getLuongthang(){
            return luongngay*snc;
        }
        public int getThuong(){
            if(snc < 25 && snc >=22) return getLuongthang()*10/100;
            else if(snc <=21) return 0;
            return (getLuongthang()*20/100 );
        }
        
        public int getPhucap(){
            if(cv.equals("GD")) return 250000;
            else if(cv.equals("PGD")) return 200000;
            else if(cv.equals("TP")) return 180000;
            return 150000;
        }
        public int getThuclinh(){
            return getLuongthang() + getThuong() + getPhucap();
        }

        @Override
        public String toString() {
            return ma +" "+ ten +" "+ getLuongthang() +" "+ getThuong() +" "+ getPhucap() +" " + getThuclinh();
        }
    }
    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        sc.nextLine();
        ArrayList<TL> a = new ArrayList<>();  
        for(int i=0;i<n;i++){
            String ten = sc.nextLine();
            int luongngay = sc.nextInt();
            int snc = sc.nextInt();
            sc.nextLine();
            String cv = sc.nextLine();
            TL s = new TL(ten, luongngay, snc, cv);
            a.add(s);
        }
       a.sort(new Comparator<TL>() {
            @Override
            public int compare(TL o1, TL o2) {
                return o2.getThuclinh() - o1.getThuclinh();
            }
        });
        for(TL i: a){
            System.out.println(i);
           
        }
        
    }
}
/*
3
Cao Van Vu
50000
26
GD
Do Van Truong
40000
25
PGD
Truong Thi Tu Linh
45000
22
NV
*/