package hoaDonDatabase;

import entity.HoaDon;
import entity.HoaDonGio;
import entity.HoaDonNgay;

import java.time.LocalDate;

public class HoaDonDatabase {
    private static HoaDon[] listHD = null;
    private static int countHD = 0;

    public static void initDatabase(){
        listHD = new HoaDon[200];
        themHD(new HoaDonNgay("nvk123", LocalDate.of(2024,12,24),"Nguyen Vu Khoa","gdu508",800000,10));
        themHD(new HoaDonGio("nql123",LocalDate.of(2024,12,25),"Nguyen Quoc Lam","gdu509",50000,24));
    }

    public static void themHD(HoaDon hd) {
        //Kiểm tra xem countHD có nhỏ hơn kích thước của listHD hay không
        if (countHD < listHD.length) {
            //nếu đúng sẽ gán hd vào vị trí countHD trong listHD
            listHD[countHD] = hd;
            //tăng countHD lên 1
            countHD++;
        } else {
            System.out.println("Data da day.Vui Long tang kich thuoc len!!.");
        }
    }

    public static HoaDon[] queryAllHD() {
        return listHD;
    }

    public static int getCountHD() {
        return countHD;
    }

    public static HoaDon xoaHD(String hoaDonID) {
        // Vòng lặp duyệt qua tất cả các hóa đơn trong danh sách hoá đơn
        for (int i = 0; i < countHD; i++) {
            // Kiểm tra nếu listHD[i] không phải là null và mã hóa đơn trùng với hoaDonID
            if (listHD[i] != null && listHD[i].getMaHoaDon().equalsIgnoreCase(hoaDonID)) {
                HoaDon removedHD = listHD[i]; // Lưu lại hóa đơn bị xóa

                // Dịch chuyển tất cả các phần tử sau hóa đơn cần xóa lên trước một vị trí.
                for (int j = i; j < countHD - 1; j++) {
                    listHD[j] = listHD[j + 1];
                }

                // Gán null cho phần tử cuối cùng và giảm số lượng hóa đơn
                listHD[countHD - 1] = null;
                countHD--;

                System.out.println("Hoa Don Da Xoa Thanh Cong.");
                return removedHD; // Trả về hóa đơn bị xóa
            }
        }

        // Nếu không tìm thấy sẽ in ra thông báo và trả về null
        System.out.println("Hoa Don Khong Ton Tai.");
        return null;
    }



    public static void suaHD(String hoaDonID, LocalDate newNgayHoaDon, String newTenKhachHang, String newMaPhong, double newDonGia, double loaiHD) {
        boolean found = false;
        // Vòng lặp duyệt qua tất cả các hóa đơn trong danh sách hoá đơn
        for(int i = 0; i < countHD; i++) {
            // Kiểm tra xem nếu hóa đơn không null và trùng mã hóa đơn với hoaDonID hay không
            if(listHD[i] != null && listHD[i].getMaHoaDon().equalsIgnoreCase(hoaDonID)) {
                // Thiết lập các phần thuộc tính sửa
                listHD[i].setNgayHoaDon(newNgayHoaDon);
                listHD[i].setTenKhachHang(newTenKhachHang);
                listHD[i].setMaPhong(newMaPhong);
                listHD[i].setDonGia(newDonGia);

                // Nếu hoá đơn thuộc HoaDonGio
                if(listHD[i] instanceof HoaDonGio) {
                    ((HoaDonGio) listHD[i]).setGioThue((int)loaiHD);
                }
                // Nếu hoá đơn thuộc HoaDonNgay
                else if(listHD[i] instanceof HoaDonNgay) {
                    ((HoaDonNgay) listHD[i]).setNgayThue((int)loaiHD);
                }
                System.out.println("Hoa Don Da Duoc Cap Nhat Thanh Cong.");
                found = true;
                break;
            }
        }
        if(!found) {
            System.out.println("Hoa Don Khong Ton Tai.");
        }
    }


    public static HoaDon timHD(String hoaDonID) {
        //CHo chạy vòng lặp từ 0 đến countHD
        for(int i =0; i < countHD; i++) {
            //Nếu listHD[i] không null và listHD[i] truy cập vào lấy mã hoá đơn trùng với hoaDonID
            if (listHD[i] != null && listHD[i].getMaHoaDon().equalsIgnoreCase(hoaDonID)) {
                //Trả về giá trị listHD[i]
                return listHD[i];
            }
        }
        return null; // Nếu không tìm thấy
    }
}
