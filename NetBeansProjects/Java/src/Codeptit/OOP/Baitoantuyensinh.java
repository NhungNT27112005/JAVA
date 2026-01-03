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
public class Baitoantuyensinh {
    public static class SV{
        private String ma, ten;
        private double toan, ly, hoa;

        public SV(String ma, String ten, double toan, double ly, double hoa) {
            this.ma = ma;
            this.ten = ten;
            this.toan = toan;
            this.ly = ly;
            this.hoa = hoa;
        }
        
        public double getDiemuutien(){
            if(ma.contains("KV1")) return 0.5;
            if(ma.contains("KV2")) return 1.0;
            return 2.5;
        }
        
         public String getDiemuutienFormat(){
            if(ma.contains("KV1")) return "0.5";
            if(ma.contains("KV2")) return "1";
            return "2.5";
        }
        
       public String getTongDiem(){
           double k = toan*2 + ly + hoa;
           if((int)k == k ) return String.format("%d", (int)k);
           return String.format("%.1f", k);
           
       }
       
        public String getTrangthai(){
            double diemxet = toan*2 + ly + hoa + getDiemuutien();
            if(diemxet >= 24) return "TRUNG TUYEN";
            return "TRUOT";
        }
        
        public String toString(){
            return ma + " "+ ten +" " + getDiemuutienFormat() + " "+ getTongDiem() + " " + getTrangthai();
        }
    }
    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        SV a = new SV(sc.nextLine(), sc.nextLine(), sc.nextDouble(), sc.nextDouble(), sc.nextDouble());
        System.out.println(a);
    }
}
