/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Codeptit.OOP;

import java.util.Arrays;
import java.util.Scanner;

/**
 *
 * @author Admin
 */
public class Danhsachmathang {
    public static class MH implements Comparable<MH>{
        static int cnt =1;
        private String ma, ten, dv;
        private int gmua, gban, loinhuan;

        public MH(String ten, String dv, int gmua, int gban) {
            this.ma = String.format("MH%03d", cnt++);
            this.ten = ten;
            this.dv = dv;
            this.gmua = gmua;
            this.gban = gban;
        }
        public int getLoinhuan(){
            return gban - gmua;
        }
        
       
        public int compareTo(MH b){
            if (this.getLoinhuan() != b.getLoinhuan()) {
                return b.getLoinhuan() - this.getLoinhuan(); // giảm dần
            }
            return this.ma.compareTo(b.ma); // mã tăng dần
        }

        
        public String toString(){
            return ma+" "+ten+" "+dv+" "+gmua+" "+gban+" "+ getLoinhuan();
        }
    }
       
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            int n = sc.nextInt();
            MH[] a = new MH[n];
            for(int i=0;i<n;i++){
                sc.nextLine();
                a[i] = new MH(sc.nextLine(), sc.nextLine(), sc.nextInt(), sc.nextInt()); 
            }
            Arrays.sort(a);
            for(MH i : a){
                System.out.println(i);
            }
        }
}
