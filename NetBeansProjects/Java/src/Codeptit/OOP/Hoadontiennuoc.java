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
public class Hoadontiennuoc {
    static int cnt =1;
    public static class HD{
        private String ma, ten;
        private int cu, moi;;

     
        public HD(String ten, int cu, int moi) {
            this.ma = String.format("KH%02d", cnt++);
            this.ten = ten;
            this.cu = cu;
            this.moi = moi;
        }
        public int sokhoi(){
            return moi-cu;
        }
        public int Tong(){
           int so = sokhoi();
           double tong;
           if(so <= 50) {
               tong = so * 100;
               tong += tong*0.02;
           }
           else if(so<=100){
               tong = 50 * 100 + (so-50) * 150;
               tong += tong *0.03;
           }
           else{
               tong = 50 * 100 + 50 * 150 + (so - 100)*200;
               tong += tong*0.05;
           }
           return (int) Math.round(tong);
        }
        public void in(){
            System.out.printf("%s %s %d", ma, ten , Tong());
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        ArrayList<HD> a = new ArrayList<>();
        for(int i=0;i<n;i++){
            sc.nextLine();
            HD s = new HD(sc.nextLine(), sc.nextInt(), sc.nextInt());
            a.add(s);
        }
        a.sort(new Comparator<HD>() {
            @Override
            public int compare(HD o1, HD o2) {
                return o2.Tong() - o1.Tong();
            }
        });
        for(HD i: a){
            i.in();
            System.out.println("");
        }
    }
}

/*
3
Le Thi Thanh
468
500
Le Duc Cong
160
230
Ha Hue Anh
410
612
*/