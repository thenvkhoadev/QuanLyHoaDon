package controller;

import entity.HoaDon;

import hoaDonDatabase.InHDData;
import ui.InDsHDOutputUi;

public class InDsHDController {
    private InHDData inDsHdData = null;
    private InDsHDOutputUi dsHDOut = null;

    public InDsHDController() {
        inDsHdData = new InHDData();
        dsHDOut = new InDsHDOutputUi();
    }

    public void getDSHD() {
        HoaDon[] listHd = inDsHdData.getAllHD();
        dsHDOut.inDSHD(listHd);
    }
}
