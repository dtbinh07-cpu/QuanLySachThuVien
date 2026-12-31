import java.time.DateTimeException;
import java.time.LocalDate;
import java.time.Year;

public abstract class Sach implements ITinhTien {
    private String maSach;
    private String tieude;
    private String tacgia;
    private int soluong;
    private int namXuatBan;
    private int ngayNhap;
    private int thangNhap;
    private int namNhap;
    private double donGia;
    private String nhaXuatBan;

    public Sach() {
    }

    // Constructor gọi setter để dữ liệu luôn được kiểm tra
    public Sach(String maSach, String tieude, String tacgia, int soluong, int namXuatBan,
                int ngayNhap, int thangNhap, int namNhap,
                double donGia, String nhaXuatBan) throws DuLieuKhongHopLeException {
        setMaSach(maSach);
        setTieude(tieude);
        setTacgia(tacgia);
        setSoLuong(soluong);
        setNamXuatBan(namXuatBan);
        setNgayThangNamNhap(ngayNhap, thangNhap, namNhap);
        setDonGia(donGia);
        setNhaXuatBan(nhaXuatBan);
    }

    // Chuỗi không được rỗng và không chứa ký tự '|' (dùng để ngăn cách trong file)
    protected static String kiemTraChuoi(String giaTri, String tenTruong) throws DuLieuKhongHopLeException {
        if (giaTri == null || giaTri.trim().isEmpty()) {
            throw new DuLieuKhongHopLeException(tenTruong + " không được để trống!");
        }
        if (giaTri.contains("|")) {
            throw new DuLieuKhongHopLeException(tenTruong + " không được chứa ký tự '|'!");
        }
        return giaTri.trim();
    }

    public String getMaSach() { return maSach; }
    public void setMaSach(String maSach) throws DuLieuKhongHopLeException {
        this.maSach = kiemTraChuoi(maSach, "Mã sách");
    }

    public String getTieude() { return tieude; }
    public void setTieude(String tieude) throws DuLieuKhongHopLeException {
        this.tieude = kiemTraChuoi(tieude, "Tiêu đề");
    }

    public String getTacgia() { return tacgia; }
    public void setTacgia(String tacgia) throws DuLieuKhongHopLeException {
        this.tacgia = kiemTraChuoi(tacgia, "Tác giả");
    }

    public int getSoLuong() { return soluong; }
    public void setSoLuong(int soluong) throws DuLieuKhongHopLeException {
        if (soluong < 0) {
            throw new DuLieuKhongHopLeException("Số lượng phải >= 0!");
        }
        this.soluong = soluong;
    }

    public int getNamXuatBan() { return namXuatBan; }
    public void setNamXuatBan(int namXuatBan) throws DuLieuKhongHopLeException {
        int namHienTai = Year.now().getValue();
        if (namXuatBan <= 0 || namXuatBan > namHienTai) {
            throw new DuLieuKhongHopLeException("Năm xuất bản phải từ 1 đến " + namHienTai + "!");
        }
        this.namXuatBan = namXuatBan;
    }

    public int getNgayNhap() { return ngayNhap; }
    public int getThangNhap() { return thangNhap; }
    public int getNamNhap() { return namNhap; }
    public void setNgayThangNamNhap(int ngay, int thang, int nam) throws DuLieuKhongHopLeException {
        try {
            LocalDate d = LocalDate.of(nam, thang, ngay);
            if (nam <= 0 || d.isAfter(LocalDate.now())) {
                throw new DuLieuKhongHopLeException("Ngày nhập không được ở tương lai, năm phải > 0!");
            }
        } catch (DateTimeException e) {
            throw new DuLieuKhongHopLeException("Ngày nhập không tồn tại!");
        }
        this.ngayNhap = ngay;
        this.thangNhap = thang;
        this.namNhap = nam;
    }

    public double getDonGia() { return donGia; }
    public void setDonGia(double donGia) throws DuLieuKhongHopLeException {
        if (!Double.isFinite(donGia) || donGia <= 0) {
            throw new DuLieuKhongHopLeException("Đơn giá phải > 0!");
        }
        this.donGia = donGia;
    }

    public String getNhaXuatBan() { return nhaXuatBan; }
    public void setNhaXuatBan(String nhaXuatBan) throws DuLieuKhongHopLeException {
        this.nhaXuatBan = kiemTraChuoi(nhaXuatBan, "Nhà xuất bản");
    }

    // Chuỗi để ghi vào file, lớp con nối thêm phần riêng
    public String toFileString() {
        return maSach + "|" + tieude + "|" + tacgia + "|" + soluong + "|" + namXuatBan + "|"
                + ngayNhap + "|" + thangNhap + "|" + namNhap + "|" + donGia + "|" + nhaXuatBan;
    }

    @Override
    public String toString() {
        return "Mã sách: " + maSach
                + "\nTiêu đề: " + tieude
                + "\nTác giả: " + tacgia
                + "\nSố lượng: " + soluong
                + "\nNăm xuất bản: " + namXuatBan
                + "\nNgày nhập: " + ngayNhap + "/" + thangNhap + "/" + namNhap
                + "\nĐơn giá: " + String.format("%,.0f", donGia)
                + "\nNhà xuất bản: " + nhaXuatBan;
    }

    public void hienthiThongTin() {
        System.out.println(this); // gọi toString()
    }
}
