public class SachGiaoKhoa extends Sach {
    private String tinhTrang; // "moi" hoặc "cu"

    public SachGiaoKhoa() {
        super();
    }

    public SachGiaoKhoa(String maSach, String tieude, String tacgia, int soluong, int namXuatBan,
                        int ngayNhap, int thangNhap, int namNhap,
                        double donGia, String nhaXuatBan, String tinhTrang) throws DuLieuKhongHopLeException {
        super(maSach, tieude, tacgia, soluong, namXuatBan, ngayNhap, thangNhap, namNhap, donGia, nhaXuatBan);
        setTinhTrang(tinhTrang);
    }

    public String getTinhTrang() { return tinhTrang; }
    public void setTinhTrang(String tinhTrang) throws DuLieuKhongHopLeException {
        if (tinhTrang == null
                || !(tinhTrang.equalsIgnoreCase("moi") || tinhTrang.equalsIgnoreCase("cu"))) {
            throw new DuLieuKhongHopLeException("Tình trạng chỉ được là 'moi' hoặc 'cu'!");
        }
        this.tinhTrang = tinhTrang.toLowerCase();
    }

    // Sách mới: số lượng * đơn giá; sách cũ: số lượng * đơn giá * 50%
    @Override
    public double tinhThanhTien() {
        double tien = getSoLuong() * getDonGia();
        return tinhTrang.equals("moi") ? tien : tien * 0.5;
    }

    @Override
    public String toFileString() {
        return "GK|" + super.toFileString() + "|" + tinhTrang;
    }

    @Override
    public String toString() {
        return "[Sách giáo khoa]\n" + super.toString()
                + "\nTình trạng: " + tinhTrang
                + "\nThành tiền: " + String.format("%,.0f", tinhThanhTien());
    }
}
