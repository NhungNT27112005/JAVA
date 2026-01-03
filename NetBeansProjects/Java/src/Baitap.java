/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Codeptit;

import Codeptit.OOP.Tinhgio;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Scanner;
import java.util.Stack;
import java.util.TreeSet;

/**
 *
 * @author Admin
 */
public class Baitap {
    public static class TG{
        private String ma, ten, vao, ra;

        public TG(String ma, String ten, String vao, String ra) {
            this.ma = ma;
            this.ten = ten;
            this.vao = vao;
            this.ra = ra;
        }
        public int[] getVao(){
            String[] p = vao.split(":");
            int hvao = Integer.parseInt(p[0]);
            int pvao = Integer.parseInt(p[1]);
            return new int[]{hvao, pvao};
        }
        public int[] getRa(){
            String[] p = ra.split(":");
            int hra = Integer.parseInt(p[0]);
            int pra = Integer.parseInt(p[1]);
            return new int[]{hra, pra};
        }
        public int getTime(){
            int[] vao = getVao();
            int[] ra = getRa();
            int x = vao[0] * 60 + vao[1];
            int y = ra[0] * 60 + ra[1];
            return y-x;
        }
        public String ingio(){
            int h = getTime() / 60;
            int p = getTime() % 60;
            return h + " gio " + p + " phut";
        }
        @Override
        public String toString() {
            return ma + " " + ten + " " + ingio();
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

