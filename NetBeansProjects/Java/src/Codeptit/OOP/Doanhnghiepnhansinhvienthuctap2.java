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
public class Doanhnghiepnhansinhvienthuctap2 {
     public static class SV{
        private String ma, ten;
        private int so;

        public SV(String ma, String ten, int so) {
            this.ma = ma;
            this.ten = ten;
            this.so = so;
        }

        public String getMa() {
            return ma;
        }

        public int getSo() {
            return so;
        }

        @Override
        public String toString() {
            return ma + " "+ ten + " "+ so;
        }
        
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        ArrayList<SV> a = new ArrayList<>();
        for(int i=0;i<n;i++){
             sc.nextLine();
            SV s = new SV(sc.nextLine(), sc.nextLine(), sc.nextInt());
            a.add(s);
        }
        a.sort(new Comparator<SV>() {
            @Override
            public int compare(SV o1, SV o2) {
                if(o1.getSo()==o2.getSo()){
                    return o1.getMa().compareTo(o2.getMa());
                }
                else{
                    return o2.getSo()-o1.getSo();
                }
            }
        });
        int q = sc.nextInt();
        while(q-->0){
            int x = sc.nextInt();
            int y = sc.nextInt();
            System.out.printf("DANH SACH DOANH NGHIEP NHAN TU %d DEN %d SINH VIEN:\n", x, y);
           
            for(SV i : a){
                if( i.getSo()>= x  && i.getSo() <= y){
                    System.out.println(i);
                }
                    
            }
        }
    }
}

/*
4
VIETTEL
TAP DOAN VIEN THONG QUAN DOI VIETTEL
40
FSOFT
CONG TY TNHH PHAN MEM FPT - FPT SOFTWARE
300
VNPT
TAP DOAN BUU CHINH VIEN THONG VIET NAM
200
SUN
SUN*
50
1
30 50
*/