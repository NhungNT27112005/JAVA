/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Codeptit;

import java.util.Scanner;

/**
 *
 * @author Admin
 */
/*
public class Fibonacci {
    public static void main(String[] args) {
        /*
        Scanner sc = new Scanner(System.in);
        int t= sc.nextInt();
        while(t-->0){
            int n = sc.nextInt();
            long[] fibo = new long[93];
            fibo[1]= 1;
            fibo[2]=1;
            for(int i=3;i<=92;i++){
                fibo[i]= fibo[i-1]+fibo[i-2];
                
            }
          System.out.println(fibo[n]);
          
        }
    }  
}
*/

public class Fibonacci{
    public static boolean fibo(long n) {
        if(n==0 || n==1)
            return true;
        long a =0, b=1;
        while(b<n){
            long tmp = a+b;
            a=b;
            b=tmp;
        }
        return b==n;
    }
    
    public static void main(String[] args) {
         Scanner sc = new Scanner(System.in);
        int t= sc.nextInt();
        while(t-->0){
            long n= sc.nextLong();
            if(fibo(n))
            {
                System.out.println("YES");
            }
            else{
                 System.out.println("NO");
                 
            
        }
    }
}
}

        
        
