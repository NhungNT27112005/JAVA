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
public class Tinhgio {
     public static class TG{
        private String ma, ten, start, end;

        public TG(String ma, String ten, String start, String end) {
            this.ma = ma;
            this.ten = ten;
            this.start = start;
            this.end = end;
        }
        public int[] getGiovao(){
            String[] parts = start.split(":");
            int g1 = Integer.parseInt(parts[0]);
            int p1 = Integer.parseInt(parts[1]);
            return new int[] {g1,p1};
        }
        
        public int[] getGiora(){
            String[] parts = end.split(":");
            int g2 = Integer.parseInt(parts[0]);
            int p2 = Integer.parseInt(parts[1]);
            return new int[] {g2,p2};
        }
        
        public int getTime(){
            int[] vao = getGiovao();
            int[] ra = getGiora();
            int t1 = vao[0]*60 + vao[1];
            int t2 = ra[0]*60 + ra[1];
            return t2-t1;
        }
        
        public String getIngio(){
            int tong = getTime();
            int gio = tong/60;
            int phut = tong%60;
            return gio + " gio " + phut + " phut ";
        }
            

        @Override
        public String toString() {
            return ma + " " + ten + " " + getIngio();
        }  
    }
    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        sc.nextLine();
        ArrayList<TG> a = new ArrayList<>();
        for(int i=0;i<n;i++){
            TG s = new TG(sc.nextLine(), sc.nextLine(), sc.nextLine(), sc.nextLine());
            a.add(s);
        }
        
        a.sort(new Comparator<TG>() {
            @Override
            public int compare(TG o1, TG o2) {
                return o2.getTime()-o1.getTime();
            }
        });
      for(TG i: a){
          System.out.println(i);
      }
    }
}

/*
3

01T

Nguyen Van An

09:00

10:30
06T
Hoang Van Nam
15:30
18:00
02I
Tran Hoa Binh
09:05
10:00
*/