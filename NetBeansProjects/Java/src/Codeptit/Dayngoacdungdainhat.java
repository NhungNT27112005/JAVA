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
public class Dayngoacdungdainhat {
  
    
    
    public static void main(String[] args) {
         Scanner sc  = new Scanner(System.in);
        int t = sc.nextInt();
        while(t-->0){
            String s = sc.next();
            Stack<Character> st = new Stack<>();
            int cnt =0;
            int max_value=0;
            for(int i=0;i<s.length();i++){
                if(st.empty()){
                    st.push(s.charAt(i));
                }
                else{
                    if(st.lastElement()=='(' && s.charAt(i)==')' ){
                        st.pop();
                        cnt+=2;
                        max_value = Math.max(max_value, cnt); 
                    }
   
                    else if(st.lastElement()=='(' && s.charAt(i)!=')'){
                        st.push(s.charAt(i));
                        cnt =0;
                    }
                }
            }
            System.out.println(max_value);
        }   
        
    }
}
