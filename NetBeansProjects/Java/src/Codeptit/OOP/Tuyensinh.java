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
public class Tuyensinh {
    
        private String ma, ten;
        private double toan, ly, hoa;
        
        public Tuyensinh(String ma, String ten, double toan, double ly, double hoa) {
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
        
        public double getTong(){
           return toan*2 + hoa + ly;
        }
        
        public String getTrangthai(){
            double k = toan*2 + ly + hoa + getDiemuutien();
            if(k < 24) return "TRUOT";
            return "TRUNG TUYEN";
        }
        public String toString(){
            return String.format("%s %s %.1f %.1f %s",
                    ma , ten , getDiemuutien() , getTong() , getTrangthai());
        }
        

        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            Tuyensinh a = new Tuyensinh(sc.nextLine(), sc.nextLine(), sc.nextDouble(), sc.nextDouble(), sc.nextDouble());
            System.out.println(a);
        }
    } 
  

/*
KV2A002
Hoang Thanh Tuan
5
6
5
*/