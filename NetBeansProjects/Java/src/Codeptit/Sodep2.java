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
public class Sodep2 {
    public static boolean check1(String s) {
        for(int i=0;i<s.length();i++){
            if(s.charAt(i) != s.charAt(s.length()-i-1)){
                return false;
            } 
        }
        return true;
    }
    
    static boolean check2(String s){
        long sum =0;
        for(int i=0;i< s.length();i++){
            sum += s.charAt(i)-'0';
        }
        if (sum%10!=0){
            return false;
        }
        else{
            return true;
            
        }
    }
    
    static boolean check3(String s){
        if(s.charAt(0)!='8' && s.charAt(s.length()-1) !='8'){
            return false;
        }
        else return true;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while(t-->0){
            String s = sc.next();
            if(check1(s) && check2(s) && check3(s)){
                System.out.println("YES");
            }
            else{
                System.out.println("NO");
            }
        }
    }
}
