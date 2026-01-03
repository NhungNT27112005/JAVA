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
public class Duaxedap {
    public static class XD{
        private String ten, dv, tg;

        public XD(String ten, String dv, String tg) {
            this.ten = ten;
            this.dv = dv;
            this.tg = tg;
        }
        public String getMa(){
            String[] part = dv.split(" ");
            String[] part2 = ten.split(" ");
            String s = "";
            for(int i=0;i<part.length;i++){
                s += part[i].charAt(0);
            }
            for(int i=0;i<part2.length;i++){
                s += part2[i].charAt(0);
            }
            return s.toUpperCase();
        }
        public double getTime(){
            String[] p = tg.split(":");
            int x = Integer.parseInt(p[0]);
            int y = Integer.parseInt(p[1]);
            double time = (x + y/60.0) - 6.0;
            return time;
        }
        public int getVantoc(){
            return  (int) Math.round(120 / getTime());
        }   
        public void in(){
            System.out.printf("%s %s %s %d Km/h", getMa(), ten, dv, getVantoc());
        }
    }
    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        ArrayList<XD> a = new ArrayList<>();
        sc.nextLine();
        for(int i=0;i<n;i++){
            XD s = new XD(sc.nextLine(), sc.nextLine(), sc.nextLine());
            a.add(s);
        }
        a.sort(new Comparator<XD>() {
            @Override
            public int compare(XD o1, XD o2) {
                return o1.tg.compareTo(o2.tg);
                
            }
        });
        for(XD i: a){
            i.in();
            System.out.println("");
        }
    }
}

/*
3
Tran Vu Minh
Ha Noi
8:30
Vu Ngoc Hoang
Hoa Binh
8:20
Pham Dinh Tan
An Giang
8:45
*/