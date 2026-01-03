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
public class Test {
     public static class TG{
        private String ten, ns;

        public TG(String ten, String ns) {
            this.ten = ten;
            this.ns = ns;
        }
        
        public int[] getNs(){
            String[] p = ns.split("/");
            int d = Integer.parseInt(p[0]);
            int m = Integer.parseInt(p[1]);
            int y = Integer.parseInt(p[2]);
            return new int[] {d,m,y};
        }
         public String toString() {
            return ten;
        }    
    }
     public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        ArrayList<TG> a = new ArrayList<>();
        sc.nextLine();
        for(int i=0;i<t;i++){
            String[] s = sc.nextLine().trim().split("\\s+");
            String ten = s[0];
            String ns = s[1];
            TG k = new TG(ten, ns);
            a.add(k);
        }
        a.sort(new Comparator<TG>() {
            @Override
            public int compare(TG o1, TG o2) {
                int[] ns1 = o1.getNs();
                int[] ns2 = o2.getNs();
                if(ns1[2] != ns2[2]) return ns1[2] -ns2[2];
                if(ns1[1] != ns2[1]) return ns1[1] -ns2[1];
                return ns1[0] - ns2[0];   
            }
        });
         System.out.println(a.get(t-1));
         System.out.println(a.get(0));
    }
}

/*
5
Nam 01/10/1991
An 30/12/1990
Binh 15/08/1993
Tam 18/09/1990
Truong 20/09/1990
*/