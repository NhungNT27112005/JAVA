/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Codeptit.OOP;

import java.util.Scanner;

/**
 *
 * @author Admin
 */
public class Danhsachdoituongsinhvien2 {
     public static class SV{
        String ma, ten, lop, ns;
        double gpa;
        static int cnt =1;

        public SV(String ten, String lop, String ns, double gpa) {
            this.ma = String.format("B20DCCN%03d", cnt++);
            this.ten = ten;
            this.lop = lop;
            this.ns = ns;
            this.gpa = gpa;
        }
        
        public String getTen(){
            StringBuilder sb = new StringBuilder();
            String[] s = ten.toLowerCase().trim().split("\\s+");
            for(String x:s){
                sb.append(Character.toUpperCase(x.charAt(0)));
                sb.append(x.substring(1));
                sb.append(" ");
            }
            return sb.toString().trim();
        }
        
        public String getChuanhoa(){
            String[] s = ns.split("/");
            for(int i=0;i<s.length;i++){
                if(s[i].length()<2){
                    s[i] = "0"+s[i];
                }
            }
            return s[0]+"/"+s[1]+"/"+s[2];
        }
        
        public String toString(){
            return ma +" "+ getTen() +" "+ lop+" "+ getChuanhoa() +" "+ String.format("%.2f", gpa);
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        SV[] a = new SV[n];
        for(int i=0;i<n;i++){
            sc.nextLine();
            a[i] = new SV(sc.nextLine(), sc.nextLine(), sc.nextLine(), sc.nextDouble());
        }
        for(SV i : a){
            System.out.println(i);
        }
    }
}
/*
1
nGuyEn  vaN    biNH
D20CQCN01-B
2/12/2002
3.1
*/