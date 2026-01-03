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
public class Tinhtien {
    public static class MH{
        private String ma, ten;
        private long sl, dongia, tienchietkhau;

        public MH(String ma, String ten, long sl, long dongia, long tienchietkhau) {
            this.ma = ma;
            this.ten = ten;
            this.sl = sl;
            this.dongia = dongia;
            this.tienchietkhau = tienchietkhau;
        }
        public long getTong(){
            return ((dongia*sl) - tienchietkhau);
        }
        
        public String toString(){
            return ma +" "+ ten +" "+ sl +" "+ dongia +" "+ tienchietkhau+" "+ getTong();
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        ArrayList<MH> a = new ArrayList<>();
        //sc.nextLine();
        for(int i=0;i<n;i++){
            sc.nextLine();
            MH s = new MH(sc.nextLine(), sc.nextLine(), sc.nextLong(), sc.nextLong(), sc.nextLong()); 
            a.add(s);
            
        }
        a.sort(new Comparator<MH>() {
            @Override
            public int compare(MH o1, MH o2) {
                return Long.compare(o2.getTong(), o1.getTong());// tranh bi tran 
            }
        });      
        for(MH i: a){
            System.out.println(i);
        }
    }
}

/*
3
ML01
May lanh SANYO
12
4000000
2400000
ML02
May lanh HITACHI
4
2550000000
0
ML03
May lanh NATIONAL
5
3000000
150000
*/