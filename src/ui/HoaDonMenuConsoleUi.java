package ui;

import controller.*;

import java.io.PrintWriter;
import java.util.Scanner;

public class HoaDonMenuConsoleUi {
    private Scanner keyBoardInput = null;
    private String prompt = null;
    private PrintWriter screenPrompt = null;
    private ThemHDInputUI themHDInputUI = null;
    private XoaHDInputUi xoaHDInputUi = null;
    private SuaHDInputUi suaHDInputUi = null;
    private TimHDInputUi timHDInputUi = null;
    private InDsHDController inDSHD = null;
    private TongSoLuongHDController tongSoLuongHD = null;
    private TongDoanhThuTheoThangController doanhThuTheoThang = null;

    public HoaDonMenuConsoleUi(){
        keyBoardInput = new Scanner(System.in);
        this.screenPrompt = new PrintWriter(System.out, true);
        themHDInputUI = new ThemHDInputUI();
        xoaHDInputUi = new XoaHDInputUi();
        suaHDInputUi = new SuaHDInputUi();
        timHDInputUi = new TimHDInputUi();
        inDSHD = new InDsHDController();
        tongSoLuongHD = new TongSoLuongHDController();
        doanhThuTheoThang = new TongDoanhThuTheoThangController();
        prompt = "Vui Long Nhap ->";
    }

    public void hoaDonProgram() {
        String command = " ";
        screenPrompt.println("go lenh \"start\" de bat dau chuong trinh");

        while (true) {
            screenPrompt.print(prompt);
            screenPrompt.flush();
            command = keyBoardInput.nextLine();
            command = command.trim();

            if (command.equalsIgnoreCase("start")) {
                start();
                continue;
            }

            if (command.equalsIgnoreCase("about")) {
                about();
                continue;
            }

            if (command.equalsIgnoreCase("add")) {

                themHD();
                continue;
            }

            if (command.equalsIgnoreCase("remove")) {

                xoaHD();
                continue;
            }

            if (command.equalsIgnoreCase("update")) {

                suaHD();
                continue;
            }

            if (command.equalsIgnoreCase("find")) {

                timHD();
                continue;
            }

            if (command.equalsIgnoreCase("print")) {

                inDSHD();
                continue;
            }

            if (command.equalsIgnoreCase("sl")) {

                tongSoLuongHD();
                continue;
            }

            if (command.equalsIgnoreCase("dt")) {

                tinhDTTheoThang();
                continue;
            }

            if (command.equalsIgnoreCase("quit")) {
                break;
            }

        }
    }

    private void start() {
        screenPrompt.println("~~~~~~~~Hoa Don Management Menu~~~~~~~~");
        screenPrompt.println("[START] Bat dau chuong trinh.");
        screenPrompt.println("[ABOUT] Thong tin ve phan mem.");
        screenPrompt.println("[ADD] Them moi Hoa Don.");
        screenPrompt.println("[REMOVE] Xoa mot Hoa Don.");
        screenPrompt.println("[UPDATE] Chinh Sua Hoa Don.");
        screenPrompt.println("[FIND] Tim mot Hoa Don.");
        screenPrompt.println("[PRINT] In Danh Sach Chuyen Xe.");
        screenPrompt.println("[SL] Tong So Luong Hoa Don Tung Loai.");
        screenPrompt.println("[DT] Tinh tong Doanh Thu Theo Thang.");
        screenPrompt.println("[QUIT] Dong phan mem.");
        screenPrompt.println("~~~~~~~~Hoa Don Management Menu~~~~~~~~");
    }

    private void themHD() {

        themHDInputUI.nhapThongTinHoaDon();
    }

    private void inDSHD() {
        inDSHD.getDSHD();

    }

    private void xoaHD() {
        xoaHDInputUi.nhapMaHoaDonCanXoa();

    }

    private void suaHD() {
        suaHDInputUi.nhapThongTinSuaHD();

    }

    private void timHD() {
        timHDInputUi.nhapMaHoaDonCanTim();

    }

    private void tongSoLuongHD() {
        tongSoLuongHD.tinhTongSoLuongTheoLoai();

    }

    private void tinhDTTheoThang() {
        doanhThuTheoThang.tongDoanhThuTheoThang();
    }

    private void about(){
        screenPrompt.println("Day la chuong trinh ve quan ly hoa don trong khach san.");
        screenPrompt.println("Bao gom cac chuc nang them,xoa,sua,tim hoa don.");
        screenPrompt.println("Trong day con co them tong so luong hoa don va tong doanh thu thang.");
        screenPrompt.println("Cam on da xem va su dung chuong trinh nay");
    }
}
