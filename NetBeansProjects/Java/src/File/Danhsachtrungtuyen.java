/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package File;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Scanner;

/**
 *
 * @author Admin
 */
public class Danhsachtrungtuyen {
    static String chuanhoa(String s){
        String[] p = s.toLowerCase().trim().split("\\s+");
        StringBuilder sb = new StringBuilder();
        for(String i: p){
            sb.append(Character.toUpperCase(i.charAt(0)));
            sb.append(i.substring(1));
            sb.append(" ");
        }
        return sb.toString().trim();
    }
    public static class TS{
        private String ma, ten;
        private double d1, d2, d3;

        public TS(String ma, String ten, double d1, double d2, double d3) {
            this.ma = ma;
            this.ten = ten;
            this.d1 = d1;
            this.d2 = d2;
            this.d3 = d3;
        }
        public double Uutien(){
            String tmp= ma.substring(0,3);
            if(tmp.equals("KV1")) return 0.5;
            if(tmp.equals("KV2")) return 1.0;
            return 2.5;
        }
        public double tong(){
            double tong = d1*2 + d2 + d3;
            return tong + Uutien();
        }
        public void in(double diemchuan){
            System.out.printf("%s %s ",ma, ten );
            if(Uutien() == (int)Uutien()) System.out.printf("%d ", (int)Uutien());
            else System.out.printf("%.1f ", Uutien());
            if(tong() == (int)tong()) System.out.printf("%d", (int)tong());
            else System.out.printf("%.1f", tong());
            System.out.printf(" %s\n", (diemchuan) <= tong() ? "TRUNG TUYEN": "TRUOT");
            
        }
    }
    public static void main(String[] args) throws FileNotFoundException {
        Scanner sc = new Scanner(new File("THISINH.in"));
        int t = Integer.parseInt(sc.nextLine());
        ArrayList<TS> a = new ArrayList<>();
        while(t-->0){
             String ma = sc.nextLine();
            String ten = sc.nextLine();
            double d1 = Double.parseDouble(sc.nextLine());
            double d2 = Double.parseDouble(sc.nextLine());
            double d3 = Double.parseDouble(sc.nextLine());
            TS s = new TS(ma, ten, d1, d2, d3);
            a.add(s);
        }
        int chitieu = sc.nextInt();
        a.sort(new Comparator<TS>() {
            @Override
            public int compare(TS o1, TS o2) {
                if(o1.tong() == o2.tong()){
                    return o1.ma.compareTo(o2.ma);
                }
                return Double.compare(o2.tong(), o1.tong());
            }
        });     
        double diemchuan = a.get(chitieu -1).tong();
        for(TS i : a){
            i.in(diemchuan);
        }
    }
}
