/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Quanhelop;

/**
 *
 * @author Admin
 */
public class HoaDon {
    private int hoaDonID;
    private Khachhang kh;
    private String ngayBan;
    private float tongTien;

    public HoaDon(int hoaDonID, Khachhang kh, String ngayBan, float tongTien) {
        if(hoaDonID > 0) this.hoaDonID = hoaDonID;
        if(!kh.equals("")) this.kh = kh;
        if(!ngayBan.equals("")) this.ngayBan = ngayBan;
        if(tongTien > 0) this.tongTien = tongTien;
    }
    public 
}
