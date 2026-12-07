public class NhanVienHanhChinh extends NhanVien {
    private String phongBan;

    public NhanVienHanhChinh(String maNhanVien, String hoTen, double luongCoBan, String phongBan) {
        super(maNhanVien, hoTen, luongCoBan);
        this.phongBan = phongBan;
    }
    public String getPhongBan() {
        return phongBan;
    }
    public String xuLyHoSo(){
        return getHoTen() + " xu ly ho so tai phong " + phongBan;
    }
    public boolean chuyenPhongBan(String phongMoi) {
        if (phongMoi == null || phongMoi.isBlank()) {
            return false;
        }
        this.phongBan = phongMoi;
        return true;
    }
}