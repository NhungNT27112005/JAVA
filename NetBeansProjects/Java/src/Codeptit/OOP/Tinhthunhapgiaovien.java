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
public class Tinhthunhapgiaovien {
    static class gv{
        private String ma;
        private String ten;
        private int luong;
        
        public gv(String ma, String ten, int luong){
            this.ma = ma;
            this.ten = ten;
            this.luong = luong;
            
        }
        public String getMa(){
            return ma;
        }
        public String getTen(){
            return ten;
        }
        public int getLuong(){
            return luong;
        }
        
        public int getBacluong(){
            return Integer.parseInt(ma.substring(2));
        }
        public int getphucap(){
            if(ma.contains("HT")) return 2000000;
            if(ma.contains("HP")) return 900000;
            return 500000;
        }
        public long getthunhap(){
            return (long) getLuong() * getBacluong() + getphucap();  
        }
        
        
    }
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);
        String ma = sc.nextLine();
        String ten = sc.nextLine();
        int luong = sc.nextInt();
        
        gv a = new gv(ma, ten, luong);
        System.out.println(a.getMa()+" "+ a.getTen()+" "+ a.getBacluong()+" "+ 
                a.getphucap()+" "+ a.getthunhap());
    }
}


