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
public class Bangdiemhocsinh {
    static int id =1;
    public static class HS{
        private String ma, ten;
        private double toan, tv, anh, ly, hoa, sinh, su, dia;
        private double gdcd, congnghe;

        public HS(String ten, double toan, double tv, double anh, double ly, double hoa, double sinh, double su, double dia, double gdcd, double congnghe) {
            this.ma = "HS" + String.format("%02d", id++);
            this.ten = ten;
            this.toan = toan;
            this.tv = tv;
            this.anh = anh;
            this.ly = ly;
            this.hoa = hoa;
            this.sinh = sinh;
            this.su = su;
            this.dia = dia;
            this.gdcd = gdcd;
            this.congnghe = congnghe;
        }
        
        public double getTrungbinh(){
            return Math.round((toan * 2 + tv * 2 + anh + ly + hoa + sinh + su + dia + gdcd + congnghe) / 12 * 10.0) / 10.0;
        }
        
        public String getTrangthai(){
            if(getTrungbinh() < 5) return "YEU";
            if(getTrungbinh() >= 5 && getTrungbinh() <= 6.9) return "TB";
            if(getTrungbinh() >= 7 && getTrungbinh() <=7.9) return "KHA";
            if(getTrungbinh() >=8 && getTrungbinh() <= 8.9) return "GIOI";
            return "XUAT SAC";
        }

        public String getMa() {
            return ma;
        }
        
        
        public void output(){
            System.out.printf("%s %s %.1f %s", ma, ten, getTrungbinh(), getTrangthai());
        }
        
    }
    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        ArrayList<HS> a = new ArrayList<>();
        sc.nextLine();
        for(int i=0;i<n;i++){
            HS s = new HS(sc.nextLine(), sc.nextDouble(),sc.nextDouble(),sc.nextDouble(),sc.nextDouble(),sc.nextDouble(),sc.nextDouble(),sc.nextDouble(),sc.nextDouble(),sc.nextDouble(),sc.nextDouble());
            sc.nextLine();
            a.add(s);
        }
        a.sort(new Comparator<HS>() {
            @Override
            public int compare(HS o1, HS o2) {
                if(o1.getTrungbinh() == o2.getTrungbinh()){
                    return o1.getMa().compareTo(o2.getMa());
                }
                else{
                    return Double.compare(o2.getTrungbinh(), o1.getTrungbinh());
                }
            }
        });
        for(HS i : a){
            i.output();
            System.out.println("");
        }
    }
}

/*
3
Luu Thuy Nhi
9.3  9.0  7.1  6.5  6.2  6.0  8.2  6.7  4.8  5.5
Le Van Tam
8.0  8.0  5.5  9.0  6.8  9.0  7.2  8.3  7.2  6.8
Nguyen Thai Binh
9.0  6.4  6.0  7.5  6.7  5.5  5.0  6.0  6.0  6.0
*/