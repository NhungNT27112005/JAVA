/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Codeptit.OOP;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Arrays;
import java.util.Scanner;

/**
 *
 * @author Admin
 */
public class Danhsachmonthi {
    public static class MT implements Comparable<MT> {
        private String ma, ten, hthuc;
        public MT(String ma, String ten, String hthuc) {
            this.ma = ma;
            this.ten = ten;
            this.hthuc = hthuc;
        }
        public int compareTo(MT b){
            return this.ma.compareTo(b.ma);
        }
        public String toString(){
            return ma + " "+ ten +" "+ hthuc;
        }
     
    }
    public static void main(String[] args) throws FileNotFoundException {
        Scanner sc = new Scanner(new File("MONHOC.in"));
        int n = sc.nextInt();
        MT[] a = new MT[n];
        sc.nextLine();
        for(int i=0;i<n;i++){
            
            a[i] = new MT(sc.nextLine(), sc.nextLine(), sc.nextLine());
        }
        Arrays.sort(a);
        for(MT i: a){
            System.out.println(i);
        }
        
    }
}
