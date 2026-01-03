/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package File;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

/**
 *
 * @author Admin
 */
public class ChuanhoaxauhotentrongFile {
    public static void main(String[] args) throws FileNotFoundException, java.io.FileNotFoundException {
        Scanner sc = new Scanner (new File("DATA.in"));
        while(sc.hasNextLine()){
            String s = sc.nextLine();
            if(s.trim().equals("END")) break;
            s = s.toLowerCase().trim();
            StringBuilder sb = new StringBuilder();
            String[] p = s.split("\\s+");
            for(String i: p){
               sb.append(Character.toUpperCase(i.charAt(0)));
               sb.append(i.substring(1));
               sb.append(" ");
            }
            System.out.println(sb.toString().trim());
        }
     
    }
}

/*
"D:\Mycode\NetBeansProjects\Java\DATA.in"
*/
