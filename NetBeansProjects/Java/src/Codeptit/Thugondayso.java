/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Codeptit;

import java.util.Scanner;
import java.util.Stack;


/**
 *
 * @author Admin
 */
public class Thugondayso {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        
        Stack<Integer> st = new Stack<>();
        for(int i=0;i<n;i++){
           int x = sc.nextInt();
           if(st.empty()){
               st.push(x);
           }
           else{
               int k = st.lastElement();
               if((k+x)%2==0){
                   st.pop();
               }
               else st.push(x);
           }
        }
        System.out.print(st.size());
        
        
    }
}
