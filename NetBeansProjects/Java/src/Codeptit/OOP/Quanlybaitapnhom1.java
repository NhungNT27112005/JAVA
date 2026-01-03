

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
public class Quanlybaitapnhom1 {
    public static class SV{
       String ma, ten, sdt;
       int stt;

        public SV(String ma, String ten, String sdt, int stt) {
            this.ma = ma;
            this.ten = ten;
            this.sdt = sdt;
            this.stt = stt;
        }
       public void in(){
           System.out.printf("%s %s %s\n", ma, ten, sdt);
       }
       
    }
    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int m = sc.nextInt();
        
        ArrayList<SV> a = new ArrayList<>();
        //sc.nextLine();
        for(int i=0;i<n;i++){
            sc.nextLine();
            SV s = new SV (sc.nextLine(), sc.nextLine(), sc.nextLine(), sc.nextInt());
            //sc.nextLine();
            a.add(s);
        }
        sc.nextLine();// vi bat dau 1 vong for moi doc string sau int 
        String[] baitap = new String[m+1];
        for(int i=1;i<=m;i++){
            baitap[i] = sc.nextLine();
        }
        int q = sc.nextInt();
        while(q-->0){
            int nhom = sc.nextInt();
            System.out.printf("DANH SACH NHOM %d:\n", nhom);
            for(SV i: a){
                if(i.stt == nhom){
                    i.in();
                }
            }
            System.out.printf("Bai tap dang ky: %s\n\n", baitap[nhom]);
        }
    }
}


/*
5 2
B17DTCN001
Nguyen Chi Linh
0987345543
1
B17DTCN011
Vu Viet Thang
0981234567
1
B17DTCN023
Pham Trong Thang
0992123456
1
B17DTCN022
Nguyen Van Quyet
0977865432
2
B17DTCN031
Ngo Thanh Vien
0912313111
2
Xay dung website ban dien thoai truc tuyen
Xay dung ung dung quan ly benh nhan Covid-19
1
1
*/