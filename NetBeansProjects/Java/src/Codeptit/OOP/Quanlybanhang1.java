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
public class Quanlybanhang1 {
    static int cnt =1;
    public static class KH{
        private String ma, tenkh, gt, ng, dc;
        public KH(String tenkh, String gt, String ng, String dc) {
            this.ma = String.format("KH%02d", cnt++);
            this.tenkh = tenkh;
            this.gt = gt;
            this.ng = ng;
            this.dc = dc;
        }

        public String getMa() {
            return ma;
        }

        public String getTenkh() {
            return tenkh;
        }

        public String getGt() {
            return gt;
        }

        public String getNg() {
            return ng;
        }

        public String getDc() {
            return dc;
        }
        
    }
    public static class MH{
        private String ma, tenmh, dv;
        private int gmua, gban;

        public MH(String tenmh, String dv, int gmua, int gban) {
            this.ma = String.format("MH%02d", cnt++);
            this.tenmh = tenmh;
            this.dv = dv;
            this.gmua = gmua;
            this.gban = gban;
        } 

        public String getMa() {
            return ma;
        }

        public String getTenmh() {
            return tenmh;
        }

        public String getDv() {
            return dv;
        }

        public int getGmua() {
            return gmua;
        }

        public int getGban() {
            return gban;
        }
        
    }
    public static class HD{
        private String ma;
        private KH kh;
        private MH mh;
        private int sl;
        public HD(KH kh, MH mh, int sl) {
            this.ma = String.format("HD%03d", cnt++);
            this.kh = kh;
            this.mh = mh;
            this.sl = sl;
        }
        public long Thanhtien(){
            return mh.getGban() * sl; 
        }
        public String toString(){
            return ma +" " + kh.getTenkh() +" " + kh.getDc() + " "+  mh.getTenmh() +" " + mh.getDv() + " " +mh.getGmua()
                    + " " + mh.getGban() + " " + sl + " " + Thanhtien();
        }

    }
    
    public static void main(String[] args) {
        Scanner sc = new Scanner (System.in);
        int n = sc.nextInt();
        ArrayList<KH> kh = new ArrayList<>();
        sc.nextLine();
        for(int  i =0;i<n;i++){
            KH s = new KH(sc.nextLine(), sc.nextLine(), sc.nextLine(), sc.nextLine());
            kh.add(s);
        }
         
        int m = sc.nextInt();
        ArrayList<MH> mh = new ArrayList<>();
        for(int i=0;i<m ;i++){
            sc.nextLine();
            MH s = new MH(sc.nextLine(), sc.nextLine(), sc.nextInt(), sc.nextInt());
            mh.add(s);
        }
        
        int k = sc.nextInt();
        ArrayList<HD> hd = new ArrayList<>();
        for(int i=0;i<k;i++){
            
        }
            
    }
}
