/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.btt09t62;

/**
 *
 * @author DELL
 */
import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        List<SachGiaoKhoa> sgk = new ArrayList<>();
        List<SachThamKhao> stk = new ArrayList<>();

        System.out.print("So SGK: "); int n1 = Integer.parseInt(sc.nextLine().trim());
        for (int i = 0; i < n1; i++) { SachGiaoKhoa s = new SachGiaoKhoa(); s.nhap(sc); sgk.add(s); }

        System.out.print("So STK: "); int n2 = Integer.parseInt(sc.nextLine().trim());
        for (int i = 0; i < n2; i++) { SachThamKhao s = new SachThamKhao(); s.nhap(sc); stk.add(s); }

        double tongSGK = 0, tongSTK = 0, tongDG = 0;
        for (SachGiaoKhoa s : sgk) { s.xuat(); tongSGK += s.thanhTien(); }
        for (SachThamKhao s : stk) { s.xuat(); tongSTK += s.thanhTien(); tongDG += s.donGia; }

        System.out.println("Tong SGK: " + tongSGK + " | Tong STK: " + tongSTK);
        System.out.println("TB don gia STK: " + (stk.isEmpty() ? 0 : tongDG / stk.size()));

        System.out.print("Loc NXB X: "); String x = sc.nextLine().trim();
        for (SachGiaoKhoa s : sgk) if (s.nxb.equalsIgnoreCase(x)) s.xuat();
    }
}