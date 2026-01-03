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
public class PhanSo {
    public static class ps{
         private long ts;
         private long ms;
         public ps(long ts, long ms ){
             this.ts = ts;
             this.ms = ms;
         }
         
        public long gcd(long a, long b){
            if(b==0) return a;
            return gcd(b, a%b);
        }
        
        public void rutgon(){
            long k = gcd(ts, ms);
            ts /= k;
            ms /= k;
           
        }
        public String in(){
            return ts+"/"+ms;
        }
    }  
  
    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        long ts = sc.nextLong();
        long ms = sc.nextLong();
            ps a = new ps(ts, ms);
            a.rutgon();
            System.out.println(a.in());
    }
   
}
