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
public class Timthukhoacuakythi {
     private static int id =1;
    public static class TK{
        private String ma, ten, ns;
        private double d1, d2, d3;

        public TK(String ten, String ns, double d1, double d2, double d3) {
            this.ma = String.format("%d", id++);
            this.ten = ten;
            this.ns = ns;
            this.d1 = d1;
            this.d2 = d2;
            this.d3 = d3;
        }
        public double getTong(){
            return d1+d2+d3;
        }
        public String getMa(){
            return ma;
        }
        
         @Override
        public String toString() {
            return ma + " " + ten + " " + ns + " " + String.format("%.1f", getTong());
        }
          
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        sc.nextLine();
        ArrayList<TK> a = new ArrayList<>();
        double max = 0;
        for(int i=0;i<n;i++){
            TK s = new TK(sc.nextLine(), sc.nextLine(), sc.nextDouble(), sc.nextDouble(), sc.nextDouble());
            sc.nextLine();
            a.add(s);
            max = Math.max(max, s.getTong());
        }
        for(TK i : a){
            if(i.getTong()== max){
                System.out.println(i);
            }
        }
        
        
        
    }
}

/*
3
Nguyen Van A
12/12/1994
3.5
7.0
5.5
Nguyen Van B
1/9/1994
7.5
9.5
9.5
Nguyen Van C
6/7/1994
8.5
9.5
8.5
*/