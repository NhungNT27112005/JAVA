/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Codeptit.OOP;

import java.util.ArrayList;
import java.util.Scanner;

/**
 *
 * @author Admin
 */
public class Tinhthunhapchonhanvien {
    static int cnt =1;
    
    public static class NV{
        private String ma, ten, cv;
        private int luong, snc;

        public NV(String ten, String cv, int luong, int snc) {
            this.ma = String.format("NV%02d", cnt++);
            this.ten = ten;
            this.cv = cv;
            this.luong = luong;
            this.snc = snc;
        }
        public int getPhucap(){
            if(cv.equals("GD")) return 500;
            if(cv.equals("PGD")) return 400;

            if(cv.equals("TP")) return 300;

            if(cv.equals("KT")) return 250;
            return 100;
            
        }
        public int getLuong(){
            return snc*luong;
        }
        public int getTamung(){
            int x = getPhucap() + getLuong();
            if(x *2/3 < 25000) return (int) (Math.round((x*2.0/3)/1000)*1000);
            return 25000;
        }
        public int getConlai(){
            return getLuong() - getTamung() + getPhucap();
        }
        @Override
        public String toString() {
            return ma +" " + ten + " " + getPhucap() +" "+ getLuong() +" "+ getTamung() + " "+ getConlai();
        }
        
        
    }
    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        ArrayList<NV> a = new ArrayList<>();
        sc.nextLine();
        for(int i=0;i<t;i++){
            NV s = new NV(sc.nextLine(), sc.nextLine(), sc.nextInt(), sc.nextInt());
            sc.nextLine();
            a.add(s);
        }
        for(NV i : a){
            System.out.println(i);
        }
            
    }
}

/*
4
Tran Thi Yen
NV
1000
24
Nguyen Van Thanh
BV
1000
30
Doan Truong An
TP
3000
25
Le Thanh
GD
5000
28
*/