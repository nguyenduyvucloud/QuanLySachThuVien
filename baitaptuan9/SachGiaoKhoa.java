/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.btt09t62;

/**
 *
 * @author DELL
 */
import java.util.Scanner;

public class SachGiaoKhoa extends Sach {
    private boolean moi;

    @Override
    public void nhap(Scanner sc) {
        super.nhap(sc);
        System.out.print("Moi (true/false): ");
        moi = Boolean.parseBoolean(sc.nextLine().trim());
    }

    @Override
    public double thanhTien() {
        return moi ? soLuong * donGia : soLuong * donGia * 0.5;
    }
}