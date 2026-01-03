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
public class Lapbangtinhcong {
    static int id =1;
    public static class NV{
        private String ma, ten;
        private int luongngay, day;
        private String cv;

        public NV(String ten,  int luongngay, int day, String cv) {
            this.ma = String.format("NV%02d", id++);
            this.ten = ten;
            this.luongngay = luongngay;
            this.day = day;
            this.cv = cv;
        }
        
        public int getLuongcoban(){
            return luongngay*day;
        }
        public int getLuongthuong(){
            if(day >= 25) return getLuongcoban()*20/100;
            if(day >=22 && day < 25) return getLuongcoban()*10/100;
            return 0;
        }
        public int getPhucap(){
            if(cv.equals("GD")) return 250000;
            if(cv.equals("PGD")) return 200000;
            if(cv.equals("TP")) return 180000;
            else return 150000;
        }
        public int getTong(){
            return getLuongcoban() + getLuongthuong() + getPhucap();
            
        }

        @Override
        public String toString() {
            return ma +" "+ ten + " " + getLuongcoban() + " "+ getLuongthuong() +" "+ getPhucap() + " "+ getTong();
        }
        
        
    }
    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        sc.nextLine();
        ArrayList<NV> a = new ArrayList<>();
        for(int i=0;i<n;i++){
           String ten = sc.nextLine();
            int luong = sc.nextInt();
            int day = sc.nextInt();
            sc.nextLine(); 
            String cv = sc.nextLine();
            NV s = new NV(ten, luong, day, cv);
            a.add(s);
        }
        for(NV i: a){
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
