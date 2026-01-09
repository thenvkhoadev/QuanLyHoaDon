package ui;

import controller.XoaHDController;

import java.io.PrintWriter;
import java.util.Scanner;

public class XoaHDInputUi {
    private XoaHDController xoaHDController = null;
    private Scanner keyBoard = null;
    private PrintWriter screenPrompt = null;
    private String maHoaDonPrompt;

    public XoaHDInputUi() {
        xoaHDController = new XoaHDController();
        keyBoard = new Scanner(System.in);
        screenPrompt = new PrintWriter(System.out, true);

        maHoaDonPrompt = "MA HOA DON: ";
    }

    public void nhapMaHoaDonCanXoa(){
        screenPrompt.print(maHoaDonPrompt);screenPrompt.flush();
        String maHoaDon = keyBoard.nextLine();keyBoard.nextLine();

        xoaHDController.xoaHD(maHoaDon);
    }

    public void setXoaHDController(XoaHDController xoaHDController) {
        this.xoaHDController = xoaHDController;
    }
}
