    package hoaDonDatabase;

    import java.time.LocalDate;

    public class SuaHDData {

        public void suaHD(String hoaDonID, LocalDate newNgayHoaDon, String newTenKhachHang, String newMaPhong, double newDonGia, double loaiHD){
            HoaDonDatabase.suaHD(hoaDonID, newNgayHoaDon, newTenKhachHang, newMaPhong, newDonGia, loaiHD);
        }
    }
