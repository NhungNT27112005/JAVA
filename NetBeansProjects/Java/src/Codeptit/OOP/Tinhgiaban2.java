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
public class Tinhgiaban2 {
     static int cnt =1;
    public static class MH{
        private String ma, ten, dv;
        private int gn, sl;

        public MH(String ten, String dv, int gn, int sl) {
            this.ma = String.format("MH%02d", cnt++);
            this.ten = ten;
            this.dv = dv;
            this.gn = gn;
            this.sl = sl;
        }

        public String getMa() {
            return ma;
        }

        public String getTen() {
            return ten;
        }

        public String getDv() {
            return dv;
        }
        public int getPhivanchuyen(){
            return (int) Math.round((gn * sl)*0.05);
        }
        
        public int getThanhtien(){
            return (int) Math.round(gn * sl + getPhivanchuyen());
        }
        
        public int getGiabanle() {
          double giaban = (getThanhtien()*1.02)/sl;
          return (int) (Math.ceil(giaban/100.0)*100);
           
        }


        @Override
        public String toString() {
            return getMa() + " " + getTen() +" "+ getDv() +" "+ getPhivanchuyen() + " "+ getThanhtien() +" "+ getGiabanle();
        }
        
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner (System.in);
        int t = sc.nextInt();
        sc.nextLine();
        ArrayList<MH> a = new ArrayList<>();
       
        for(int i=0;i<t;i++){
            MH s = new MH( sc.nextLine(), sc.nextLine(), sc.nextInt(), sc.nextInt());
           sc.nextLine();
            a.add(s);
        }
        a.sort(new Comparator<MH>() {
            @Override
            public int compare(MH o1, MH o2) {
                return o2.getGiabanle()-o1.getGiabanle();
            }
        });
        for(MH i : a){
            System.out.println(i);
        }
    }
}

/*
4
DUONG
KG
7500
150
TRUNG
CHUC
10000
225
GAO
KG
14000
118
SUA
HOP
48000
430
*/