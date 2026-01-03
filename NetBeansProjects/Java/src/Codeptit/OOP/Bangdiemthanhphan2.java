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
public class Bangdiemthanhphan2 {
     public static class SV{
        private String ma, ten, lop;
        private double d1,d2,d3;

        public SV(String ma, String ten, String lop, double d1, double d2, double d3) {
            
            this.ma = ma;
            this.ten = ten;
            this.lop = lop;
            this.d1 = d1;
            this.d2 = d2;
            this.d3 = d3;
        }

        public String getMa() {
            return ma;
        }

        public String getTen() {
            return ten;
        }
        
        
        public void output(int thutu){
            System.out.printf("%d %s %s %s %.1f %.1f %.1f",thutu, ma, ten, lop, d1, d2, d3 );
        }
        
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        ArrayList<SV> a = new ArrayList<>();
 
        for(int i=0;i<n;i++){
            sc.nextLine();
            SV s = new SV(sc.nextLine(), sc.nextLine(), sc.nextLine(), sc.nextDouble(), sc.nextDouble(), sc.nextDouble());
            a.add(s);
        }
        a.sort(new Comparator<SV>() {
            @Override
            public int compare(SV o1, SV o2) {
                return o1.getTen().compareTo(o2.getTen());
            }
        });
        int thutu=1;
        for(SV i:a){
            i.output(thutu++);
            System.out.println("");
        }
            
    }
}

/*
3
B20DCCN999
Nguyen Van Nam
D20CQCN04-B
10.0
9.0
8.0
B20DCAT001
Le Van An
D20CQAT02-B
6.0
6.0
4.0
B20DCCN111
Nguyen Van Binh
D20CQCN01-B
9.0
5.0
6.0
*/