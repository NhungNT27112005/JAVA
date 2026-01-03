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
public class Danhsachthuctap1 {
    static int id =1;
    public static class SV{
        private String stt, msv, ten, lop, email, dn;

        public SV(String msv, String ten, String lop, String email, String dn) {
            this.stt = String.format("%d", id++);
            this.msv = msv;
            this.ten = ten;
            this.lop = lop;
            this.email = email;
            this.dn = dn;
        }

        public String getTen() {
            return ten;
        }

        @Override
        public String toString() {
            return stt + " "+ msv +" "+ ten + " "+ lop + " "+ email +" "+ dn;
        }
      
    }
    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        ArrayList<SV> a = new ArrayList<>();
        sc.nextLine();
        for(int i=0;i<n;i++){
            SV s = new SV(sc.nextLine(), sc.nextLine(), sc.nextLine(), sc.nextLine(), sc.nextLine());
            a.add(s);
        }
        a.sort(new Comparator<SV>() {
            @Override
            public int compare(SV o1, SV o2) {
                return o1.getTen().compareTo(o2.getTen());
            }
        });
        
        int q = sc.nextInt();
        while(q-->0){
            String k = sc.next();
            for(SV i:a){
                if(i.dn.equals(k)){
                    System.out.println(i);
                }
            }
        }
       
    }
}

/*
6
B17DCCN016 
Le Khac Tuan Anh 
D17HTTT2   
test1@stu.ptit.edu.vn
VIETTEL
B17DCCN107 
Dao Thanh Dat    
D17CNPM5   
test2@stu.ptit.edu.vn
FPT
B17DCAT092 
Cao Danh Huy     
D17CQAT04-B
test3@stu.ptit.edu.vn
FPT
B17DCCN388 
Cao Sy Hai Long  
D17CNPM2   
test4@stu.ptit.edu.vn
VNPT
B17DCCN461 
Dinh Quang Nghia 
D17CNPM2   
test5@stu.ptit.edu.vn
FPT
B17DCCN554 
Bui Xuan Thai    
D17CNPM1   
test6@stu.ptit.edu.vn
GAMELOFT
1
FPT
*/