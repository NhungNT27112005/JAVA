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
public class khaibaolopnhanvien {
    public static class nv{
        String mnv, ten, gt, ns,dc, mst, day;
        public void nhap(Scanner sc){
            mnv = "00001";
            ten = sc.nextLine();
            gt = sc.nextLine();
            ns = sc.nextLine();
            dc = sc.nextLine();
            mst = sc.nextLine();
            day= sc.nextLine();
        }
        public void out(nv a){
            System.out.print(a.mnv +" "+ a.ten+" "+ a.gt+ " "+ a.ns+" "+ a.dc+" "+ a.mst+" "+ a.day);
        }
    }
    
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);
        nv a = new nv();
        a.nhap(sc);
        a.out(a);
    }
}
