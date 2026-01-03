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
public class Tuyendung {
    static int cnt =1;
    public static class SV{
        private String ma, ten;
        private double d1, d2;

        public SV(String ten, double d1, double d2) {
            this.ma = String.format("TS%02d", cnt++);
            this.ten = ten;
            if(d1 > 10){
                this.d1 = d1/10;
            }
            else this.d1 = d1;
            if(d2 > 10) this.d2 = d2/10;
            else this.d2 = d2;
        }
        public double Diemtb(){
            return (d1+d2)/2;
        }
        public String getXephang(){
            if(Diemtb() < 5) return "TRUOT";
            if(Diemtb() >5 && Diemtb() <8) return "CAN NHAC";
            if(Diemtb() >=8 && Diemtb() <=9.5) return "DAT";
            return "XUAT SAC";
        }

        public void in(){
            System.out.printf("%s %s %.2f %s", ma, ten, Diemtb(), getXephang());
        }
        
    }
    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        ArrayList<SV> a = new ArrayList<>();
        
        for(int i=0;i<n;i++){
            sc.nextLine();
            SV s = new SV(sc.nextLine(), sc.nextDouble(), sc.nextDouble());
            a.add(s);           
        }
        a.sort(new Comparator<SV>() {
            @Override
            public int compare(SV o1, SV o2) {
                return Double.compare(o2.Diemtb(), o1.Diemtb());
            }
        });
        for(SV i: a){
            i.in();
            System.out.println("");
        }
    }
}

/*
3
Nguyen Thai Binh
45
75
Le Cong Hoa
4
4.5
Phan Van Duc
56
56
*/