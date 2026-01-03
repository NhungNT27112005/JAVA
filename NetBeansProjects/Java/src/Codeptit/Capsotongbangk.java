/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Codeptit;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

/**
 *
 * @author Admin
 */
public class Capsotongbangk {
    /*
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t =sc.nextInt();
        while(t-->0){
            long n = sc.nextLong();
            long k =sc.nextLong();
            HashMap<Long, Long> hm= new HashMap<>();
            for(int i=0;i<n;i++){
                Long x = sc.nextLong();
                if(hm.get(x)==null){
                    hm.put(x, (long)1);
                }
                else{
                    hm.put(x, hm.get(x)+1);
                }
                
            }
            long cnt=0;
            for(Map.Entry<Long, Long> mp : hm.entrySet()){
                long x = mp.getKey();
                long y =mp.getValue();
                if(x< (k+1)/2){
                    if(hm.get(k-x)!=null){
                        cnt += y*hm.get(k-x);
                    }
                }
            }
            
            if(k%2==0 && hm.get(k/2)!=null){
                long x = hm.get(k/2);
                cnt += x*(x-1)/2;
            }
            System.out.println(cnt);
        }
        
    }
*/
    static long upper_bound(long[] a, int l, int r, long x){
        long ans = r+1;

        while(l<=r){
            int m = (l+r)/2;
            if(x == a[m]){
                ans = m;
                l = m+1;
            }
            else if(x < a[m]){
                r = m-1;
            }
            else l = m+1;
        }
        return ans;
    }
    
    static long lower_bound(long[] a, int l, int r, long x){
        long ans = r+1;      
        while(l<=r){
            int m = (l+r)/2;
            if(x == a[m]){
                ans = m;
                r = m-1;
            }
            else if(x < a[m]){
                r = m-1;
            }
            else l = m+1;
        }
        return ans;
    }
    
    public static void main(String[] args) {
        Scanner sc =new Scanner(System.in);
        int t = sc.nextInt();
        while(t-->0){
            int n =sc.nextInt();
            int k =sc.nextInt();
            long[] a = new long[n];
            for(int i=0;i<n;i++){
                a[i] = sc.nextLong();
                
            }
            Arrays.sort(a);
            long cnt =0;
            for(int i=0;i<n-1;i++){
                long x = k-a[i];
                long low = lower_bound(a, i+1, n-1, x);
                long up = upper_bound(a, i+1, n-1 , x);
                if(low <= n-1)
               cnt += up-low+1; 
            }
            System.out.println(cnt);
        }
    }

   
}
