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
public class Xacdinhdanhsachtrungtuyen {
    public static class SV{
        private String ma, ten;
        private double toan, ly, hoa;
        

        public SV(String ma, String ten, double toan, double ly, double hoa) {
            this.ma = ma;
            this.ten = ten;
            this.ly = ly;
            this.toan = toan;
            this.hoa = hoa;
            
        }
        public double diemuutien(){
            String kv = ma.substring(0,3);
            if(kv.equals("KV1")) return 0.5;
            if (kv.equals("KV2")) return 1.0;
            return 2.5;
        }
        public double diemxettuyen(){
            double tong = toan*2 + ly + hoa + diemuutien();
            return tong;
        }
        public void in(double diemchuan){
            System.out.printf("%s %s ", ma, ten);
            if(diemuutien()== (int) diemuutien()) System.out.printf("%.0f ", diemuutien());
            else System.out.printf("%.1f ", diemuutien());
            if(diemxettuyen() == (int) diemxettuyen()) System.out.printf("%.0f ", diemxettuyen());
            else System.out.printf("%.1f ", diemxettuyen());
            System.out.printf("%s\n", (diemchuan <= diemxettuyen() ? "TRUNG TUYEN": "TRUOT"));
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        
        ArrayList<SV> a = new ArrayList<>();
        for(int i=0;i<n;i++){
            sc.nextLine();
            SV s = new SV(sc.nextLine(), sc.nextLine(), sc.nextDouble(), sc.nextDouble(), sc.nextDouble());
            
            a.add(s);
        }
        sc.nextLine();
        int chitieu= sc.nextInt();
        a.sort(new Comparator<SV>() {
            @Override
            public int compare(SV o1, SV o2) {
                if(o1.diemxettuyen() != o2.diemxettuyen()){
                    return Double.compare(o2.diemxettuyen(), o1.diemxettuyen());
                }
                return o1.ma.compareTo(o2.ma);
            }
        });
        
        double diemchuan = a.get(chitieu-1).diemxettuyen();
        System.out.printf("%.1f\n", diemchuan);
        for(SV i: a){
            i.in(diemchuan);
        }
    }
}


/*
2
KV2A002
Hoang Thanh Tuan
5
6
5
KV3B123
Ly Thi Thu Ha
8
6.5
7
1
*/
