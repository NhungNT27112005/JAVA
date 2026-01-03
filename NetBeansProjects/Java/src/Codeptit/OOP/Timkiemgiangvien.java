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
public class Timkiemgiangvien {
    static int id = 1;
    public static String chuanhoa(String s){
         String res ="";
            String[] parts = s.toUpperCase().trim().split(" ");
            for(int i=0;i<parts.length;i++){
                res += parts[i];
            }
            return res;
    }
    public static class GV{
        private String ma, ten, nganh;

        public GV(String ten, String nganh) {
            this.ma = String.format("GV%02d", id++);
            this.ten = ten;
            this.nganh = nganh;
        }
        
        public String getManganh(){
            String res ="";
            String[] parts = nganh.toUpperCase().trim().split(" ");
            for(int i=0;i<parts.length;i++){
                res += parts[i].charAt(0);
            }
            return res;
        }
        

        public String getMa() {
            return ma;
        }
        
        
        public void output(){
            System.out.printf("%s %s %s", ma, ten, getManganh());
        }
        
    }
    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        ArrayList<GV>  a = new ArrayList<>();
        sc.nextLine();
        for(int i=0;i<n;i++){
            GV s = new GV(sc.nextLine(), sc.nextLine());
            a.add(s);
        }
        
        int q = sc.nextInt();
        sc.nextLine();
        while(q-->0){
            String mon = sc.nextLine();
            System.out.printf("DANH SACH GIANG VIEN THEO TU KHOA %s:\n",mon );
            mon = mon.toUpperCase();
            for(GV i : a){
                String h = chuanhoa(i.ten);
                if(h.contains(mon)){
                    i.output();
                    System.out.println("");
                }
            }
        }
    }
}

/*
3
Nguyen Manh Son
Cong nghe phan mem
Vu Hoai Nam
Khoa hoc may tinh
Dang Minh Tuan
An toan thong tin
1
aN
*/