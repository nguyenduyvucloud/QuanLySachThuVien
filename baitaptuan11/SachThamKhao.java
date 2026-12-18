/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.btt11t62.newpackage;

/**
 *
 * @author DELL
 */
public class SachThamKhao extends Sach {
    private double thue;

    public SachThamKhao() {
    }

    public SachThamKhao(String Masach, String Ngaynhap, double Dongia, int Soluong,
                        String Nhaxuatban, double thue) {
        super(Masach, Ngaynhap, Dongia, Soluong, Nhaxuatban);
        this.thue = thue;
    }

    @Override
    public double tinhThanhTien() {
        return Soluong * Dongia + thue;
    }

    @Override
    public String toString() {
        return "[STK] " + super.toString() + " | Thue: " + thue;
    }
}