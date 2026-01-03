/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Codeptit.OOP;

import java.util.ArrayList;
import java.util.Scanner;

/**
 *
 * @author Admin
 */
public class Tinhgiaban {
    static int id =1;
    public static class MH{
        private String ma, ten, dv;
        private int gnhap, sl;

        public MH(String ten, String dv, int gnhap, int sl) {
            this.ma = String.format("MH%02d", id++);
            this.ten = ten;
            this.dv = dv;
            this.gnhap = gnhap;
            this.sl = sl;
        }
         
        public int getPhivanchuyen(){
            int x  = Math.round(gnhap * sl *5 /100);
            return x;
        }
        
        public int getThanhtien(){
            int x = Math.round(gnhap * sl + getPhivanchuyen() );
            return x;
        }
        
       public int getGiaban() {
            int x = (int) Math.round(getThanhtien() * 1.02);
            return x;
        }

        
        public void output(){
            System.out.printf("%s %s %s %d %d %d %d", ma, ten, dv, getPhivanchuyen(), getThanhtien(), getGiaban());
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        ArrayList<MH> a = new ArrayList<>();
        
        for(int i=0;i<n;i++){
            MH s = new MH(sc.next(), sc.next(), sc.nextInt(), sc.nextInt());
            a.add(s);
        }
        for(MH i : a){
            i.output();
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