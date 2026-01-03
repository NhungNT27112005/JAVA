/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package File;

import java.io.BufferedInputStream;
import java.io.DataInputStream;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.io.ObjectInputStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.TreeMap;

/**
 *
 * @author Admin
 */
public class Songuyentolonnhattrongfile {
    static boolean check(int n){
        if(n<2) return false;
        for(int i=2;i<= Math.sqrt(n);i++){
            if(n%i==0) return false;
        }
        return true;
    }
    public static void main(String[] args) throws FileNotFoundException, IOException, ClassNotFoundException {
        ObjectInputStream is = new ObjectInputStream(new BufferedInputStream(new FileInputStream("DATA.in")));
        ArrayList<Integer> list = (ArrayList<Integer>) is.readObject();
        TreeMap<Integer, Integer> a = new TreeMap<>(Collections.reverseOrder());
        for(Integer x : list){
            if(check(x)){
                if(a.get(x) == null) a.put(x, 1);
                else a.put(x, a.get(x)+1);
            }
        }
        int cnt =0;
        for(Integer i : a.keySet()){
            System.out.println(i + " " + a.get(i));
            cnt++;
            if(cnt ==10) break;
        }
        
    }
}
