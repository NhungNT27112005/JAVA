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
public class Sapxeptheomasv {
    public static class SV{
        private String ma, ten, lop, email;

        public SV(String ma, String ten, String lop, String email) {
            this.ma = ma;
            this.ten = ten;
            this.lop = lop;
            this.email = email;
        }

        public String getMa() {
            return ma;
        }
        
        public String toString(){
            return ma +" "+ ten +" "+ lop + " "+ email;
            
        }
    }
    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<SV> a = new ArrayList<>();
        while(sc.hasNextLine()){
            SV s = new SV(sc.nextLine(), sc.nextLine(), sc.nextLine(), sc.nextLine());
            a.add(s);
        }
        
        a.sort(new Comparator<SV>() {
            @Override
            public int compare(SV o1, SV o2) {
                return o1.getMa().compareTo(o2.getMa());
            }
        });
        for(SV i: a){
            System.out.println(i);
        }
        
    }
}
/*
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
D15CQKT03-B
sv4@stu.ptit.edu.vn
*/
