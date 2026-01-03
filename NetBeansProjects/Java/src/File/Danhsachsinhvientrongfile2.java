/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package File;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

/**
 *
 * @author Admin
 */
public class Danhsachsinhvientrongfile2 {
    static int cnt =1;
    public static class SV{
        private String ma, ten, lop, ns;
        private double gpa;

        public SV( String ten, String lop, String ns, double gpa) {
            this.ma = String.format("B20DCCN%03d", cnt++);
            this.ten = ten;
            this.lop = lop;
            this.ns = ns;
            this.gpa = gpa;
        }
        
        public String getNs(){
            String[] s = ns.split("/");
            for(int i=0;i<s.length;i++){
                if(s[i].length()<2){
                    s[i] = "0"+s[i];
                }
            }
            return s[0]+"/"+s[1]+"/"+s[2];
        }
        
        public void in(){
            System.out.printf("%s %s %s %s %.2f", ma, ten, lop, getNs(), gpa);
        }
    }
    public static void main(String[] args) throws FileNotFoundException {
        Scanner sc = new Scanner(new File("D:\\Mycode\\NetBeansProjects\\Java\\SV.in.txt"));
        int t = sc.nextInt();
        sc.nextLine();
        while(t-->0){   
            String ten = sc.nextLine();
            String lop = sc.nextLine();
            String ns = sc.nextLine();
            double gpa = Double.parseDouble(sc.nextLine());
            SV s = new SV(ten,lop,ns,gpa);
            s.in();
            System.out.println("");
        }
    }
}
