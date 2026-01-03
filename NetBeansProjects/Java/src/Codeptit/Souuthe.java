/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Codeptit;

import java.util.Scanner;

/**
 *
 * @author Admin
 */
public class Souuthe {
    public static class SV{
        private String ten, ns;
        private double d1,d2,d3;

        public SV(String ten, String ns, double d1, double d2, double d3) {
            this.ten = ten;
            this.ns = ns;
            this.d1 = d1;
            this.d2 = d2;
            this.d3 = d3;
        }
        public double getDiemtb(){
            return d1+d2+d3;
        }
        public void in(){
            System.out.printf("%s %s %.1f", ten, ns, getDiemtb());
        }          
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        SV a = new SV(sc.nextLine(), sc.nextLine(), sc.nextDouble(), sc.nextDouble(), sc.nextDouble());
        a.in();
        
    }
}
/*
Nguyen Hoang Ha
11/10/2001
4.5
10.0
5.5
*/