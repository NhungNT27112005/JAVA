/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Quanhelop;

/**
 *
 * @author Admin
 */
public class Khachhang {
    private int khachhangID;
    private String tenKH;
    private String diachi;

    public Khachhang(int khachhangID, String tenKH, String diachi) {
        if(khachhangID > 0){
            this.khachhangID = khachhangID;
        }
        if(!tenKH.equals("")){
            this.tenKH = tenKH;
        }
        if(!diachi.equals("")){
            this.diachi = diachi;
        }
    }
}
