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
public class Lietkesinhvientheokhoa {
     public static class SV{
        private String ma, ten, lop, email;

        public SV(String ma, String ten, String lop, String email) {
            this.ma = ma;
            this.ten = ten;
            this.lop = lop;
            this.email = email;
        }

        @Override
        public String toString() {
            return ma +" "+ ten +" " + lop + " "+ email;
        }
    }
    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        sc.nextLine();
        ArrayList<SV> arr = new ArrayList<>();
        
        for(int i=0;i<n;i++){
            SV a = new SV(sc.nextLine(),sc.nextLine(), sc.nextLine(), sc.nextLine());
            arr.add(a);
        }
        int q = sc.nextInt();
        while(q-->0){
            String s = sc.next();
            System.out.printf("DANH SACH SINH VIEN KHOA %s:\n", s);
            for(SV i : arr){
                String k = i.lop.substring(1, 3);
                String h = s.substring(2,4);
                if(k.compareTo(h)==0){
                    System.out.println(i);
                }
            }
        }
    }
}
/*
4
B16DCCN011
Nguyen Trong Duc Anh
D16CNPM1
sv1@stu.ptit.edu.vn
B15DCCN215
To Ngoc Hieu
D15CNPM3
sv2@stu.ptit.edu.vn
B15DCKT150
Nguyen Ngoc Son
D15CQKT02-B
sv3@stu.ptit.edu.vn
B15DCKT199
Nguyen Trong Tung
D15CQKT02-B
sv4@stu.ptit.edu.vn
1
2015
*/