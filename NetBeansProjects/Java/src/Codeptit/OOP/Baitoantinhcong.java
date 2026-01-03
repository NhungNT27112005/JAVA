/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Codeptit.OOP;


import java.util.Scanner;

/**
 *
 * @author Admin
 */
public class Baitoantinhcong {
    private static int id =1;
    public static class NV{ 
        private String ma, ten;
        private int luong, day;
        private String cv;

        public NV( String ten,int luong, int day, String cv) {
            this.ma = "NV"+ String.format("%02d", id);
            this.ten = ten; 
            this.luong = luong;
            this.day = day;
            this.cv = cv;
        }
        
        public int getTienluong(){
            return luong*day;
        }
        
        public int getTienthuong(){
            if(day >=25 ) return getTienluong()*20/100;
            if(22<= day & day <25) return getTienluong()*10/100;
            return 0;
        }
        
        public int getPhucap(){
            if(cv.equals("GD")) return 250000;
            if(cv.equals("PGD")) return 200000;
            if(cv.equals("TP")) return 180000;
            return 150000;
        }
        
        public int getTongluong(){
            return getTienluong() + getTienthuong() + getPhucap();
        }
        
        public String toString(){
            return ma + " "+ ten + " "+getTienluong()+" "+ getTienthuong() + " "+ getPhucap() + " "+ getTongluong();
        }
    }
    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String ten = sc.nextLine();
        int luong = sc.nextInt();
        int day = sc.nextInt();
        sc.nextLine(); // bỏ dòng trống trước khi đọc chức vụ
        String cv = sc.nextLine();
         NV a = new NV(ten, luong, day, cv);
        System.out.println(a);
    }
}
