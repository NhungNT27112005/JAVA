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
public class rutgonxaukytu {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
            String s = sc.next();
            Stack<Character> st = new Stack<>();
            for(int i=0;i<s.length();i++){
                if(st.empty()){
                    st.push(s.charAt(i));
                }
                else{
                    if(st.lastElement()==s.charAt(i)){
                        st.pop();
                    }
                    else st.push(s.charAt(i));
                }
            }
            if(st.empty()) System.out.println("Empty String");
            else{
                StringBuilder res = new StringBuilder();
                
                for(char x : st){
                    res.append(x);
                }
                System.out.println(res.toString());
            }
        }
    
}
