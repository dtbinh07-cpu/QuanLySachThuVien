public class SachThamKhao extends Sach {
    private double thue;

    public SachThamKhao() {
        super();
    }

    public SachThamKhao(String maSach, String tieude, String tacgia, int soluong, int namXuatBan,
                        int ngayNhap, int thangNhap, int namNhap,
                        double donGia, String nhaXuatBan, double thue) throws DuLieuKhongHopLeException {
        super(maSach, tieude, tacgia, soluong, namXuatBan, ngayNhap, thangNhap, namNhap, donGia, nhaXuatBan);
        setThue(thue);
    }

    public double getThue() { return thue; }
    public void setThue(double thue) throws DuLieuKhongHopLeException {
        if (!Double.isFinite(thue) || thue < 0) {
            throw new DuLieuKhongHopLeException("Thuế phải >= 0!");
        }
        this.thue = thue;
    }

    // Thành tiền = số lượng * đơn giá + thuế
    @Override
    public double tinhThanhTien() {
        return getSoLuong() * getDonGia() + thue;
    }

    @Override
    public String toFileString() {
        return "TK|" + super.toFileString() + "|" + thue;
    }

    @Override
    public String toString() {
        return "[Sách tham khảo]\n" + super.toString()
                + "\nThuế: " + String.format("%,.0f", thue)
                + "\nThành tiền: " + String.format("%,.0f", tinhThanhTien());
    }
}
