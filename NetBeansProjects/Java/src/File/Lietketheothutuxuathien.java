/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package File;

import java.io.BufferedInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Scanner;

/**
 *
 * @author Admin
 */
public class Lietketheothutuxuathien {
    public static void main(String[] args) throws FileNotFoundException, IOException, ClassNotFoundException {
        ObjectInputStream is1 = new ObjectInputStream(new BufferedInputStream(new FileInputStream("NHIPHAN.in")));
        ArrayList<String> a = (ArrayList<String>) is1.readObject();
        ArrayList<String> set = new ArrayList<>();
        
        for(String x : a){
            String[] p = x.split("\\s+");
            for(String w : p){
                set.add(w.toLowerCase());
            }
        }
        
        Scanner sc = new Scanner(new File("VANBAN.in"));
        ArrayList<String> doc = new ArrayList<>();
        while(sc.hasNext()){
            String w = sc.next().toLowerCase();
            if(!doc.contains(w)) doc.add(w);
        }
        for(String x : doc){
            if(set.contains(x)){
                System.out.println(x + " ");
            }
        }
    }
}
