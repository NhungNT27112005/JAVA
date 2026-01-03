/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package File;

import java.io.BufferedInputStream;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.TreeSet;

/**
 *
 * @author Admin
 */
public class Capsonguyentotrongfile2 {
    static boolean check(int n){
        if(n<2) return false;
        for(int i=2;i<= Math.sqrt(n);i++){
            if(n%i==0) return false;
        }
        return true;
    }
    public static void main(String[] args) throws FileNotFoundException, IOException, ClassNotFoundException {
        ObjectInputStream is1 = new ObjectInputStream(new BufferedInputStream(new FileInputStream("DATA1.in")));
        ObjectInputStream is2 = new ObjectInputStream(new BufferedInputStream(new FileInputStream("DATA2.in")));
        
        ArrayList<Integer> list1 = (ArrayList<Integer>) is1.readObject();
        ArrayList<Integer> list2 = (ArrayList<Integer>) is2.readObject();
        
        TreeSet<Integer> a = new TreeSet<>();
        HashSet<Integer> b = new HashSet<>();
        
        for(Integer i : list1){
            if(check(i)) a.add(i);
        }
        for(Integer i : list2){
            if(check(i)) b.add(i);
        }
        
        for(Integer n : a){
            int m = 1000000 - n;
            if(n>=m) break;
            if(!b.contains(m) && !b.contains(n) && a.contains(n) && a.contains(m) ){
                System.out.println(n + " "+ m);
            }
        }
    }
}
