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
public class Phantubenphaidautienlonhon {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t =sc.nextInt();
        while(t-->0){
            int n =sc.nextInt();
            int[] a = new int[n];
            int[] ans = new int[n];
            for(int i=0;i<n;i++){
                a[i] =sc.nextInt();
            }
            Stack<Integer> st = new Stack<>();
            for(int i=n-1;i>=0;i--){
                if(st.empty()){
                    ans[i] = -1;
                    st.push(a[i]);
                }
                else{
                    while(!st.empty() && st.lastElement() <= a[i]){
                        st.pop();
                        ans[i] =-1;
                     
                    }
                    if(st.empty()) ans[i] =-1;
                    else ans[i] = st.lastElement();
                    st.push(a[i]);
                    
                }
            }
            for(int x: ans){
                System.out.printf("%d ", x);
            }
            System.out.println("");
        }
        
    }
}
