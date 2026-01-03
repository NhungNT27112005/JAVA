/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Codeptit.OOP;

import java.util.Scanner;

/**
 *
 * @author Admin
 */
public class Danhsachdoituongnhanvien {
    public static class NV{
        private String ma, ten, gt, ns, dc, mst, day;
        static int cnt = 1;
        public NV(String ten, String gt, String ns, String dc, String mst, String day) {
            this.ma = String.format("%05d", cnt++);
            this.ten = ten;
            this.gt = gt;
            this.ns = ns;
            this.dc = dc;
            this.mst = mst;
            this.day = day;
        }
        
        public String toString(){
            return ma+" "+ten+" "+gt+" "+ns+" "+dc+" "+mst+" "+day;
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n =sc.nextInt();
        NV[] a = new NV[n];
         sc.nextLine();
        for(int i=0;i<n;i++){
           
            String ten= sc.nextLine();
            String gt = sc.nextLine();
            String ns = sc.nextLine();
            String dc = sc.nextLine();
            String mst = sc.nextLine();
            String day = sc.nextLine();
            a[i] = new NV(ten, gt, ns, dc, mst, day);
            
        }
        for(NV i : a){
            System.out.println(i);
        }
    }
}

/*
3
Nguyen Van A
Nam
22/10/1982
Mo Lao-Ha Dong-Ha Noi
8333012345
31/12/2013
Ly Thi B
Nu
15/10/1988
Mo Lao-Ha Dong-Ha Noi
8333012346
22/08/2011
Hoang Thi C
Nu
04/02/1981
Mo Lao-Ha Dong-Ha Noi
8333012347
22/08/2011
*/