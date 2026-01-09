package controller;

import entity.HoaDon;
import hoaDonDatabase.XoaHDData;
import ui.XoaHDOutputUi;


public class XoaHDController {
    private XoaHDOutputUi xoaHDOutput = null;
    private XoaHDData xoaHDData = null;


    public XoaHDController() {
        xoaHDOutput = new XoaHDOutputUi();
        xoaHDData = new XoaHDData();
    }

    public void xoaHD(String hoaDonID){
        HoaDon hoaDon = xoaHDData.xoaHD(hoaDonID);
        if (hoaDon != null) {
            xoaHDOutput.showKetQua();
        } else {
            System.out.println("Khong the xoa Hoa Don: " + hoaDonID);
        }
    }

}
