/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Codeptit;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import java.util.Queue;
import java.util.Scanner;
import java.util.Stack;

/**
 *
 * @author Admin
 */
public class Solocphat {
    static void solve(int n){
        ArrayList<String> list = new ArrayList<>();
        Queue<String> q = new LinkedList<>();
        q.add("6");
        q.add("8");
        
        while(!q.isEmpty()){
            String s = q.poll();
            if(s.length()> n) break;
            else{
                list.add(s);
                q.add(s+"6");
                q.add(s+"8");
            }
            
        }
        Collections.reverse(list);
        System.out.println(list.size());
        for(String x: list){
            System.out.print(x +" ");
            
        }
        System.out.println("");
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while(t-->0){
            int n = sc.nextInt();
            solve(n);
        }
                
    }
}
