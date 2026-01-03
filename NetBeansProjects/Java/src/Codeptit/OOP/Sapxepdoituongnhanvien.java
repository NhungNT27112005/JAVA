/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Codeptit.OOP;


import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Scanner;

/**
 *
 * @author Admin
 */
public class Sapxepdoituongnhanvien {
    public static class NV{
       private static int cnt =1;
       private String ma, ten, gt, ns, dc, mst, day;

        public NV(String ten, String gt, String ns, String dc, String mst, String day) {
            this.ma = String.format("%05d", cnt++);
            this.ten = ten;
            this.gt = gt;
            this.ns = ns;
            this.dc = dc;
            this.mst = mst;
            this.day = day;
        }

        public String getNs() {
            return ns;
        }
        
        public int[] getDate(){
            String[] parts = ns.split("/");
            int d = Integer.parseInt(parts[0]);
            int m = Integer.parseInt(parts[1]);
            int y = Integer.parseInt(parts[2]);
            return new int[]{d,m,y};
            
        }
        

        @Override
        public String toString() {
            return ma + " " + ten + " " + gt + " " + ns + " " + dc + " " + mst + " " + day;
        }
        
        
        }
    
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            int n = sc.nextInt();
            sc.nextLine();
            ArrayList<NV> a = new ArrayList<>();
            for(int i=0;i<n;i++){
                NV s = new NV(sc.nextLine(), sc.nextLine(),sc.nextLine(),sc.nextLine(),sc.nextLine(),sc.nextLine());
                a.add(s);
            }
            a.sort(new Comparator<NV>() {
                @Override
                public int compare(NV o1, NV o2) {
                     int[] d1 = o1.getDate();
                     int[] d2 = o2.getDate();
                     if(d1[2] != d2[2]) return d1[2] - d2[2];
                     if(d1[2] == d2[2] && d1[1] != d2[1]) return d1[1] - d2[1];
                     return d1[0] - d2[0];
                }
                
            });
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