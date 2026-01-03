/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Codeptit.OOP;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Scanner;

/**
 *
 * @author Admin
 */
public class bangdiemtheomonhoc {
    static String chuanhoa(String s){
        String[] words = s.trim().split("\\s+");
        StringBuilder res = new StringBuilder();
        for (String word : words) {
            res.append(Character.toUpperCase(word.charAt(0)));
            res.append(word.substring(1).toLowerCase()).append(" ");
        }
        return res.toString().trim();
    }
    static class SV{
        private String ma, ten,lop,email;

        public SV(String ma, String ten, String lop, String email) {
            this.ma = ma;
            this.ten = chuanhoa(ten);
            this.lop = lop;
            this.email = email;
        }
    }
   static class MH{
       private String ma, ten;
       private int st;

        public MH(String ma, String ten, int st) {
            this.ma = ma;
            this.ten = ten;
            this.st = st;
        }
          public String toString(){
            return ten;
        }
   }
   
   static class BD{
       SV sv;
       MH mh;
       double point;

        public BD(SV sv, MH mh, double point) {
            this.sv = sv;
            this.mh = mh;
            this.point = point;
        } 
         public void in(){
                System.out.printf("%s %s %s ", sv.ma , sv.ten, sv.lop);
                if(point == (int)point ) System.out.printf("%d\n", (int)point);
                else System.out.printf("%.1f\n", point);
        }
   }
    public static void main(String[] args) throws FileNotFoundException {
        Scanner scsv = new Scanner(new File("SINHVIEN.in"));
        Scanner scmh = new Scanner(new File("MONHOC.in"));
        Scanner scbd = new Scanner(new File("BANGDIEM.in"));
        
        HashMap<String, SV> hsv = new HashMap<>();
        HashMap<String, MH> hmh = new HashMap<>();
        
        int nsv = scsv.nextInt();
        scsv.nextLine();
        while(nsv-->0){
            SV x = new SV(scsv.nextLine(), scsv.nextLine(), scsv.nextLine(), scsv.nextLine());
            hsv.put(x.ma, x);
        }
        
        int nmh = scmh.nextInt();
        while(nmh-->0){
           scmh.nextLine();
           MH x = new MH(scmh.nextLine(), scmh.nextLine(), scmh.nextInt());
           hmh.put(x.ma, x);
        }
        
        int nbd =scbd.nextInt();
        ArrayList<BD> a = new ArrayList<>();
        while(nbd-->0){
            scbd.nextLine();
            SV sv = hsv.get(scbd.next());
            MH mh = hmh.get(scbd.next());
            double point = scbd.nextDouble();
            BD e = new BD(sv, mh, point);
            a.add(e);
        }
        a.sort(new Comparator<BD>() {
            @Override
            public int compare(BD o1, BD o2) {
                if(o1.point == o2.point) return o1.sv.ma.compareTo(o2.sv.ma);
                return Double.compare(o2.point, o1.point);
            }
        });
        int q = scbd.nextInt();
        scbd.nextLine();
        while(q-->0){
            String code = scbd.nextLine();
            System.out.printf("BANG DIEM MON %s:\n", hmh.get(code));
            a.forEach(e->{
                if(e.mh.ma.compareTo(code)==0) e.in();
            });
        }
    }
}
