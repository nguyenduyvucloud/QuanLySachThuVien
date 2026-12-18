/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.btt11t62.newpackage;

/**
 *
 * @author DELL
 */
public class SachGiaoKhoa extends Sach {
    private boolean tinhTrangMoiCu;

    public SachGiaoKhoa() {
    }

    public SachGiaoKhoa(String Masach, String Ngaynhap, double Dongia, int Soluong,
                        String Nhaxuatban, boolean tinhTrangMoiCu) {
        super(Masach, Ngaynhap, Dongia, Soluong, Nhaxuatban);
        this.tinhTrangMoiCu = tinhTrangMoiCu;
    }

    @Override
    public double tinhThanhTien() {
        return tinhTrangMoiCu ? Soluong * Dongia : Soluong * Dongia * 0.5;
    }

    @Override
    public String toString() {
        return "[SGK] " + super.toString() + " | Tinh trang: " + (tinhTrangMoiCu ? "Moi" : "Cu");
    }
}