/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Codeptit;

import java.util.HashMap;
import java.util.Scanner;

/**
 *
 * @author Admin
 */
public class Diachiemail {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        sc.nextLine();
        HashMap<String, Integer> mp = new HashMap<>();
        
        for(int k =0;k<t;k++){
            String[] s = sc.nextLine().trim().toLowerCase().split("\\s+");
            StringBuilder sb = new StringBuilder();
           
            int len = s.length-1;
            sb.append(s[len]);
           
            sb.append(s[0].charAt(0));
            for(int i=1;i<len;i++){
                sb.append(s[i].charAt(0));
                
            }
            String tmp = sb.toString();
            
            int cnt = mp.getOrDefault(tmp, 0)+1;
            mp.put(tmp, cnt);
            if(cnt >1){
                
                sb.append(cnt);
            }

            sb.append("@ptit.edu.vn");
            System.out.println(sb.toString());
        }
    }
}
 
/*
4
    nGUYEn    quaNG   vInH  
   tRan   thi THU    huOnG
   nGO   quoC  VINH
 lE            tuAn    aNH
*/

