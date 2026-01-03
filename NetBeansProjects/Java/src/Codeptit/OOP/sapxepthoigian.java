/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Codeptit.OOP;

import java.util.Arrays;
import java.util.Scanner;

/**
 *
 * @author Admin
 */
public class sapxepthoigian {
    public static class TG implements Comparable<TG>{
        int gio, phut, giay;
        public void nhap(Scanner sc){
            gio = sc.nextInt();
            phut = sc.nextInt();
            giay = sc.nextInt();
        }
        
        public int compareTo( TG b){
        if(gio != b.gio ) return gio - b.gio;
        if(phut != b.phut) return phut - b.phut;
        return giay - b.giay;
        }
        
        public String toString(){
            return gio +" "+ phut +" "+ giay;
        }
    }
    
    
    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        TG[] a = new TG[n];
        for(int i=0;i<n;i++){
            a[i] = new TG();
            a[i].nhap(sc);
            
        }
        Arrays.sort(a);
        for(TG i : a){
            System.out.println(i);
        }
    }
}
