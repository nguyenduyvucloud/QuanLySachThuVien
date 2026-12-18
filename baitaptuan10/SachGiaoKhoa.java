/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.btt10t62;

/**
 *
 * @author DELL
 */
import java.util.Scanner;

public class SachGiaoKhoa extends Sach {
    private boolean laSachMoi;

    public SachGiaoKhoa() {
    }

    public SachGiaoKhoa(String Masach, String Ngaynhap, double Dongia, int Soluong,
                        String Nhaxuatban, boolean laSachMoi) {
        super(Masach, Ngaynhap, Dongia, Soluong, Nhaxuatban);
        this.laSachMoi = laSachMoi;
        tinhThanhTien();
    }

    @Override
    public void nhap(Scanner sc) {
        super.nhap(sc);
        System.out.print("La sach moi? (moi/cu): ");
        String tt = sc.nextLine().trim().toLowerCase();
        laSachMoi = tt.equals("moi") || tt.equals("m") || tt.equals("true");
        tinhThanhTien();
    }

    @Override
    public void tinhThanhTien() {
        if (laSachMoi) {
            thanhTien = Soluong * Dongia;
        } else {
            thanhTien = Soluong * Dongia * 0.5;
        }
    }

    @Override
    public String toString() {
        String trangThai = laSachMoi ? "Moi" : "Cu";
        return "[SGK] " + super.toString() + " | Tinh trang: " + trangThai + " | Thanh tien: " + thanhTien;
    }
}