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
public class Tuyengiaovien {
    static int cnt =1;
    public static class GV{
        private String id, ten, ma;
        private double d1, d2;

        public GV(String ten, String ma, double d1, double d2) {
            this.id = String.format("GV%02d", cnt++);
            this.ten = ten;
            this.ma = ma;
            this.d1 = d1;
            this.d2 = d2;
        }
        public double getTong(){
            return d1*2 + d2;
        }
        public String getMon(){
            if(ma.charAt(0)=='A') return "TOAN";
            if(ma.charAt(0)=='B') return "LY";
            return "HOA";
        }
        public double getDiemuutien(){
            if(ma.contains("1")) return 2.0;
            if(ma.contains("2")) return 1.5;
            if(ma.contains("3")) return 1.0;
            return 0.0;
        }
        
        public String getTt(){
            double x = getTong() + getDiemuutien();
            if(x >= 18 ) return "TRUNG TUYEN";
            return "LOAI";
        }
        public void in(){
            System.out.printf("%s %s %s %.1f %s", id, ten, getMon(), getTong()+ getDiemuutien(), getTt() );
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<GV>  a= new ArrayList<>();
        
        int n = sc.nextInt();
        for(int i=0;i<n;i++){
            sc.nextLine();
            GV  s = new GV (sc.nextLine(), sc.nextLine(), sc.nextDouble(), sc.nextDouble());
            a.add(s);
        }
        a.sort(new Comparator<GV>() {
            @Override
            public int compare(GV o1, GV o2) {
                double tong1 = o1.getTong() + o1.getDiemuutien();
                double tong2 = o2.getTong() + o2.getDiemuutien();
                if (tong1 < tong2) return 1;
                else if (tong1 > tong2) return -1;
                return 0;
            }
        });
        for(GV i : a){
            i.in();
            System.out.println("");
        }
    }
}

/*
3
Le Van Binh
A1
7.0
3.0
Tran Van Toan
B3
4.0
7.0
Hoang Thi Tam
C2
7.0
6.0
*/