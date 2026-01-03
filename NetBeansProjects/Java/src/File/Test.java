/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package File;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

/**
 *
 * @author Admin
 */
public class Test {
    // tao 1 file
        public static void main(String[] args) throws FileNotFoundException, java.io.FileNotFoundException {
          Scanner sc = new Scanner(new File("D:\\Mycode\\NetBeansProjects\\Java\\input.txt.txt"));
          float sum =0;
         while(sc.hasNext()){
             String s = sc.next();
             try{
                 sum += Float.parseFloat(s);
                 
             } catch(Exception e){
                 
             }
         }
            System.out.println(sum);
        }   
}


// "D:\Mycode\NetBeansProjects\Java\input.txt.txt"