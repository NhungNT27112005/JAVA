/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package File;

import java.io.DataInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Scanner;
import java.util.TreeMap;

/**
 *
 * @author Admin
 */
public class Sokhacnhautrongfile2 {
    public static void main(String[] args) throws FileNotFoundException, IOException {
        DataInputStream is = new DataInputStream(new FileInputStream("DATA.IN"));
        TreeMap<Integer, Integer> a = new TreeMap<>();
        for(int i=0;i<100000; i++){
            int x = is.readInt();
            if(a.get(x) == null) a.put(x, 1);
            else a.put(x, a.get(x) + 1);
        }
        a.forEach((k, v)-> {
            System.out.printf("%d %d\n", k, v);
        });
    }
}
