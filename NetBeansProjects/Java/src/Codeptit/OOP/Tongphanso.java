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
public class Tongphanso {

    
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
        public static ps tong(ps a, ps b){
             long x = a.ts * b.ms + b.ts * a.ms;
            long y = a.ms * b.ms;
            return new ps(x, y);
            
        }
        public String in(){
            return ts+"/"+ms;
        }
    }  
    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        long ts1 = sc.nextLong();
        long ms1 = sc.nextLong();
        long ts2= sc.nextLong();
        long ms2 = sc.nextLong();
        if(ts1 <= 0 || ms1 <= 0 || ts2 <= 0 || ms2 <= 0){
            System.out.println("INVALID");
        }
        else{
            ps a = new ps(ts1, ms1);
            ps b = new ps(ts2, ms2);
            ps k = ps. tong(a,b);
            k.rutgon();
            
           
            System.out.println(k.in());
        }
    }
}
