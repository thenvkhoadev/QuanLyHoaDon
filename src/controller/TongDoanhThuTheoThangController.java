package controller;

import entity.HoaDon;
import hoaDonDatabase.TongDtHDDao;
import ui.DoanhThuTheoThangOutputUi;

import java.time.LocalDate;
import java.util.Scanner;

public class TongDoanhThuTheoThangController {
    private TongDtHDDao tongDtHDDao = null;
    private DoanhThuTheoThangOutputUi doanhThuTheoThangOutputUi = null;
    private Scanner scanner = null;

    public TongDoanhThuTheoThangController(TongDtHDDao tongDtHDDao, DoanhThuTheoThangOutputUi doanhThuTheoThangOutputUi) {
        this.tongDtHDDao = tongDtHDDao;
        this.doanhThuTheoThangOutputUi = doanhThuTheoThangOutputUi;
    }

    public TongDoanhThuTheoThangController(){
        tongDtHDDao = new TongDtHDDao();
        doanhThuTheoThangOutputUi = new DoanhThuTheoThangOutputUi();
        scanner = new Scanner(System.in);
    }

    public void tongDoanhThuTheoThang() {
        System.out.print("Nhap thang: ");
        int month = scanner.nextInt();
        double doanhThu = 0;
        HoaDon[] dsHD = tongDtHDDao.getAllHD();

        for (HoaDon hoaDon : dsHD) {
            if (hoaDon != null) {
                LocalDate date = hoaDon.getNgayHoaDon();
                if (date.getMonthValue() == month) {
                    doanhThu += hoaDon.tongTien();
                }
            }
        }

        doanhThuTheoThangOutputUi.inDTTheoThang(month, doanhThu);
    }

}
