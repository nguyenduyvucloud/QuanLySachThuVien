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

public class SachThamKhao extends Sach {
    private double thue;

    @Override
    public void nhap(Scanner sc) {
        super.nhap(sc);
        System.out.print("Thue: ");
        thue = Double.parseDouble(sc.nextLine().trim());
    }

    @Override
    public double thanhTien() {
        return soLuong * donGia + thue;
    }
}