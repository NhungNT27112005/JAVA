/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package File;

import java.io.File;
import java.io.IOException;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Scanner;
import java.util.TreeMap;

/**
 *
 * @author Admin
 */
public class Sokhacnhautrongfile1 {
     public static void main(String[] args) throws IOException {
        try{
            File file = new File("DATA.in");
            Scanner sc = new Scanner(file);
            int[] cnt = new int[1000];
            while(sc.hasNextInt()){
                int x = sc.nextInt();
                if(x >=0 && x<1000){
                    cnt[x]++;
                }
                
            }
            for(int i=0;i<1000;i++){
                if(cnt[i] > 0){
                    System.out.println(i +" " + cnt[i]);
                }
            }              
            sc.close();
        } catch (IOException ex){
            System.out.println(ex);
        }
                
    }
}