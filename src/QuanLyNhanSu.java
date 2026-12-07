public class QuanLyNhanSu {
    public static void main(String[] args) {
        GiangVien son = new GiangVien("GV000001", "Nguyen Thanh Son", 9500000, "TS.", 270);
        GiangVien khoa = new GiangVien("GV000002", "Tran Minh Khoa", 8000000, "ThS.", 300);
        NhanVienHanhChinh hoa = new NhanVienHanhChinh("NV000001", "Le Thi Hoa", 7000000, "Phong Dao tao");
        NhanVienKyThuat hung = new NhanVienKyThuat("KT000001", "Vo Van Hung", 6500000, "Mang may tinh", 12);

        System.out.println("--- 1. Thong tin chung (ke thua tu NhanVien) ---");
        son.hienThiThongTin();
        khoa.hienThiThongTin();
        hoa.hienThiThongTin();
        hung.hienThiThongTin();

        System.out.println("--- 2. Cong viec rieng ---");
        System.out.println(son.giangDay());
        System.out.println(khoa.giangDay() + ", vuot " + khoa.tinhGioVuotDinhMuc() + " gio");
        System.out.println(hoa.xuLyHoSo());
        System.out.println(hung.baoTri());

        System.out.println("--- 3. Tang luong (viet mot lan o NhanVien) ---");
        System.out.println("Tang 5% cho Son : " + son.tangLuong(5));
        System.out.println("Tang 90% cho Khoa: " + khoa.tangLuong(90));
        son.hienThiThongTin();
        khoa.hienThiThongTin();

        System.out.println("--- 4. Chuoi ke thua ---");
        System.out.println(son.getClass().getSimpleName() + " -> "
                + son.getClass().getSuperclass().getSimpleName() + " -> "
                + son.getClass().getSuperclass().getSuperclass().getSimpleName());
    }
}

