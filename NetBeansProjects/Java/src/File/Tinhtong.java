/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package File;

import java.io.File;
import java.io.IOException;
import java.util.Scanner;

/**
 *
 * @author Admin
 */
public class Tinhtong {
    public static void main(String[] args) throws IOException {
            long sum =0;
       try{
            File file = new File("DATA.in");
            Scanner sc = new Scanner(file);
            while(sc.hasNextLine()){
                String s = sc.nextLine();
                
                String[] part = s.split(" ");
                for(String i : part){
                    try{
                        int number = Integer.parseInt(i);
                        sum += number;
                    } catch(NumberFormatException e){
                        
                    }
                }
            }
            sc.close();
        } catch (IOException ex){
            System.out.println(ex);
        }
        System.out.println(sum);
    }
}
