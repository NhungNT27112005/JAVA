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
public class Docfilevanban {
    public static void main(String[] args) throws IOException {
        try{
            File file = new File("DATA.in");
            Scanner sc = new Scanner(file);
            while(sc.hasNextLine()){
                String s = sc.nextLine();
                System.out.println(s);
            }
        } catch (IOException ex){
            System.out.println(ex);
        }
               
    }
}
