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

public class SachThamKhao extends Sach {
    private double thue;

    public SachThamKhao() {
    }

    public SachThamKhao(String Masach, String Ngaynhap, double Dongia, int Soluong,
                        String Nhaxuatban, double thue) {
        super(Masach, Ngaynhap, Dongia, Soluong, Nhaxuatban);
        this.thue = thue;
        tinhThanhTien();
    }

    @Override
    public void nhap(Scanner sc) {
        super.nhap(sc);
        System.out.print("Thue: ");
        thue = Double.parseDouble(sc.nextLine().trim());
        tinhThanhTien();
    }

    @Override
    public void tinhThanhTien() {
        thanhTien = Soluong * Dongia + thue;
    }

    @Override
    public String toString() {
        return "[STK] " + super.toString() + " | Thue: " + thue + " | Thanh tien: " + thanhTien;
    }
}