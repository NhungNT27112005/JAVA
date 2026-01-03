/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package File;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

/**
 *
 * @author Admin
 */
public class taofile {
    public static void main(String[] args) throws IOException {
        try{
            File file = new File("DATA.in");
            FileWriter w = new FileWriter("DATA.in");
            w.write("17 20 25 20 15 10 24 17 25 17 22 11 23 18\n" +
"\n" +
"14 25 12 10 12 17 21 25");
        } catch (IOException ex){
            System.out.println(ex);
        }      
    }
}
