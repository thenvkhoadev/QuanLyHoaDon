package ui;

import controller.ThemHDController;

import java.io.PrintWriter;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;

public class ThemHDInputUI {
    private ThemHDController themHDController = null;
    private Scanner keyBoard = null;
    private PrintWriter screenPrompt = null;
    private String maHoaDonPrompt, ngayHoaDonPrompt, tenKhachHangPrompt, maPhongPrompt, donGiaPrompt, gioThuePrompt, ngayThuePrompt, loaiHD;

    public ThemHDInputUI() {
        keyBoard = new Scanner(System.in);
        this.screenPrompt = new PrintWriter(System.out, true);
        themHDController = new ThemHDController();
        maHoaDonPrompt = "MA HOA DON: ";
        ngayHoaDonPrompt = "NGAY LAM HOA DON (yyyy-MM-dd): ";
        tenKhachHangPrompt = "TEN KHACH HANG: ";
        maPhongPrompt = "MA PHONG: ";
        donGiaPrompt = "DON GIA: ";
        gioThuePrompt = "SO GIO THUE: ";
        ngayThuePrompt = "SO NGAY THUE: ";
        loaiHD = "LOAI HOA DON [\"Gio\" / \"Ngay\"]: ";
    }

    public void nhapThongTinHoaDon(){
        screenPrompt.print(maHoaDonPrompt);screenPrompt.flush();
        String maHoaDon = keyBoard.nextLine();
        screenPrompt.print(ngayHoaDonPrompt); screenPrompt.flush();
        String ngayHoaDonStr = keyBoard.nextLine();
        LocalDate ngayHoaDon = LocalDate.parse(ngayHoaDonStr, DateTimeFormatter.ofPattern("yyyy-MM-dd"));
        screenPrompt.print(tenKhachHangPrompt);screenPrompt.flush();
        String tenKhachHang = keyBoard.nextLine();
        screenPrompt.print(maPhongPrompt);screenPrompt.flush();
        String maPhong = keyBoard.nextLine();
        screenPrompt.print(donGiaPrompt);screenPrompt.flush();
        double donGia = keyBoard.nextDouble();keyBoard.nextLine();
        screenPrompt.print(loaiHD);screenPrompt.flush();
        String loaiHD = keyBoard.nextLine();
        keyBoard.nextLine();

        if("Gio".equalsIgnoreCase(loaiHD)){
            screenPrompt.print(gioThuePrompt);screenPrompt.flush();
            double gioThue = keyBoard.nextDouble();keyBoard.nextLine();

            themHDController.themHD(maHoaDon,ngayHoaDon,tenKhachHang,maPhong,donGia,gioThue);
        } else if("Ngay".equalsIgnoreCase(loaiHD)){
            screenPrompt.print(ngayThuePrompt);screenPrompt.flush();
            int ngayThue = keyBoard.nextInt();keyBoard.nextLine();

            themHDController.themHD(maHoaDon,ngayHoaDon,tenKhachHang,maPhong,donGia,ngayThue);
        }
    }

    public void setThemHDController(ThemHDController themHDController) {
        this.themHDController= themHDController;
    }
}
