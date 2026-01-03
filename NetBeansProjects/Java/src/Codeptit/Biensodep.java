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
public class Biensodep {
    static boolean check1(String s){
        for(int i =0;i<s.length()-1;i++){
            int x = s.charAt(i)-'0';
            int y = s.charAt(i+1)-'0';
           if( x>=y) return false;
        }
        return true;
    }
    
    static boolean check2(String s){
        for(int i=0;i<s.length()-1;i++){
            if(s.charAt(i) != s.charAt(i+1)) return false;
        }
        return true;
    }
    
    static boolean check3(String s){
        return (s.charAt(0) == s.charAt(1) 
             && s.charAt(1) == s.charAt(2) 
             && s.charAt(3) == s.charAt(4))
             ; 
    }
    static boolean check4(String s){
        for(int i=0;i<s.length();i++){
            if(s.charAt(i)!='6' && s.charAt(i)!='8') return false;
        }
        return true;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while(t--> 0){
            String s = sc.next();
            int y = s.length()-1;
            int x = s.length()-6;
            String res = "";
            for(int i=x;i<=y;i++){
                if(Character.isDigit(s.charAt(i))) res += s.charAt(i);
            }
            if(!(check1(res) || check2(res) || check3(res) || check4(res))){
                System.out.println("NO");
            }
            else{
                System.out.println("YES");
            }
        }
    }
}
