package ui;

import hoaDonDatabase.HoaDonDatabase;

public class HoaDonApp {

        public static void main(String[] args) {
            HoaDonDatabase.initDatabase();

            HoaDonMenuConsoleUi menu = new HoaDonMenuConsoleUi();
            menu.hoaDonProgram();
    }
}