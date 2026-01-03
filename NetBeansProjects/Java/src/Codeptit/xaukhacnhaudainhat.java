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
public class xaukhacnhaudainhat {
    /*
    static boolean xauhop(String a, String b){
        if(a.length() == b.length()) return false;
        for(int i=0;i<a.length();i++){
            if(a.charAt(i) != b.charAt(i)) return false;
        }
        return true;
    }
    
    
        
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t =sc.nextInt();
        while(t-->0){
            String a = sc.next();
            String b = sc.next();
            if(!xauhop(a,b)){
                System.out.println(Math.max(a.length(), b.length()));
            }
            else System.out.println("-1");
        }
    }
*/
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t =sc.nextInt();
        while(t-->0){
            String a = sc.next();
            String b = sc.next();
            if(a.equals(b)) System.out.println("-1");
            else{
                System.out.println(Math.max(a.length(), b.length()));
            }
        }
    }
}
