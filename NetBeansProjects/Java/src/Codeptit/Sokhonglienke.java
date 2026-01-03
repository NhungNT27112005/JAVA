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
public class Sokhonglienke {
    public static boolean check1(String s) {
        long sum =0;
        for (int i=0;i<s.length();i++){
            sum += s.charAt(i) - '0';
        }
        if(sum%10==0){
            return true;
        }
        else return false;
    }
    public static boolean check(String s) {
        for(int i=1;i<s.length();i++){
            int x = s.charAt(i) - s.charAt(i-1);
            if(x!=2 && x!=-2){
                return false;
            }
        }
        return true;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while(t-->0){
            String s = sc.next();
            if(check1(s) && check(s)){
                System.out.println("YES");
            }
            else{
                System.out.println("NO");
        }
    }
    } 
}


