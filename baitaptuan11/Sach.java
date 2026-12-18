/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.btt11t62.newpackage;

/**
 *
 * @author DELL
 */
public abstract class Sach {
    protected String Masach;
    protected String Ngaynhap;
    protected double Dongia;
    protected int Soluong;
    protected String Nhaxuatban;

    public Sach() {
    }

    public Sach(String Masach, String Ngaynhap, double Dongia, int Soluong, String Nhaxuatban) {
        this.Masach = Masach;
        this.Ngaynhap = Ngaynhap;
        this.Dongia = Dongia;
        this.Soluong = Soluong;
        this.Nhaxuatban = Nhaxuatban;
    }

    public abstract double tinhThanhTien();

    @Override
    public String toString() {
        return "Ma: " + Masach + " | Ngay: " + Ngaynhap + " | DG: " + Dongia
                + " | SL: " + Soluong + " | NXB: " + Nhaxuatban + " | TT: " + tinhThanhTien();
    }
}
