package ui;

import controller.TimHDController;

import java.io.PrintWriter;
import java.util.Scanner;

public class TimHDInputUi {
    private TimHDController timHDController = null;
    private Scanner keyBoard = null;
    private PrintWriter screenPrompt = null;
    private String maHoaDonPrompt = null;

    public TimHDInputUi() {
        screenPrompt = new PrintWriter(System.out, true);
        timHDController = new TimHDController();
        keyBoard = new Scanner(System.in);

        maHoaDonPrompt = "MA HOA DON: ";
    }

    public void nhapMaHoaDonCanTim(){
        screenPrompt.print(maHoaDonPrompt);screenPrompt.flush();
        String maHoaDon = keyBoard.nextLine();keyBoard.nextLine();

        timHDController.timHD(maHoaDon);
    }

    public void setTimHDController(TimHDController timHDController) {
        this.timHDController = timHDController;
    }
}
