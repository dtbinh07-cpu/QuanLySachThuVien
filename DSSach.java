import java.util.ArrayList;

public class DSSach {
    private ArrayList<Sach> ds = new ArrayList<>();

    public ArrayList<Sach> getDanhSach() {
        return ds;
    }

    public boolean trungMa(String ma) {
        for (Sach s : ds) {
            if (s.getMaSach().equalsIgnoreCase(ma)) {
                return true;
            }
        }
        return false;
    }

    public void them(Sach s) throws DuLieuKhongHopLeException {
        if (trungMa(s.getMaSach())) {
            throw new DuLieuKhongHopLeException("Mã sách " + s.getMaSach() + " đã tồn tại!");
        }
        ds.add(s);
    }

    public Sach timTheoMa(String ma) throws KhongTimThayException {
        for (Sach s : ds) {
            if (s.getMaSach().equalsIgnoreCase(ma)) {
                return s;
            }
        }
        throw new KhongTimThayException("Không tìm thấy sách có mã " + ma);
    }

    public ArrayList<Sach> timTheoTieuDe(String tuKhoa) throws KhongTimThayException {
        ArrayList<Sach> ketQua = new ArrayList<>();
        for (Sach s : ds) {
            if (s.getTieude().toLowerCase().contains(tuKhoa.toLowerCase())) {
                ketQua.add(s);
            }
        }
        if (ketQua.isEmpty()) {
            throw new KhongTimThayException("Không có sách nào có tiêu đề chứa: " + tuKhoa);
        }
        return ketQua;
    }

    // Thay sách có mã 'ma' bằng thông tin mới
    public void sua(String ma, Sach sachMoi) throws KhongTimThayException {
        int viTri = ds.indexOf(timTheoMa(ma));
        ds.set(viTri, sachMoi);
    }

    public void xoa(String ma) throws KhongTimThayException {
        ds.remove(timTheoMa(ma));
    }

    public void hienThi() {
        if (ds.isEmpty()) {
            System.out.println("(Danh sách trống)");
            return;
        }
        for (Sach s : ds) {
            s.hienthiThongTin(); 
            System.out.println("-----------------------------");
        }
    }

    public double tongTienGiaoKhoa() {
        double tong = 0;
        for (Sach s : ds) {
            if (s instanceof SachGiaoKhoa) {
                tong += s.tinhThanhTien();
            }
        }
        return tong;
    }

    public double tongTienThamKhao() {
        double tong = 0;
        for (Sach s : ds) {
            if (s instanceof SachThamKhao) {
                tong += s.tinhThanhTien();
            }
        }
        return tong;
    }

    public double tongTien() {
        double tong = 0;
        for (Sach s : ds) {
            tong += s.tinhThanhTien(); // đa hình
        }
        return tong;
    }

    public double trungBinhDonGiaThamKhao() throws KhongTimThayException {
        double tong = 0;
        int dem = 0;
        for (Sach s : ds) {
            if (s instanceof SachThamKhao) {
                tong += s.getDonGia();
                dem++;
            }
        }
        if (dem == 0) {
            throw new KhongTimThayException("Chưa có sách tham khảo nào!");
        }
        return tong / dem;
    }

    public ArrayList<Sach> giaoKhoaTheoNXB(String nxb) throws KhongTimThayException {
        ArrayList<Sach> ketQua = new ArrayList<>();
        for (Sach s : ds) {
            if (s instanceof SachGiaoKhoa && s.getNhaXuatBan().equalsIgnoreCase(nxb)) {
                ketQua.add(s);
            }
        }
        if (ketQua.isEmpty()) {
            throw new KhongTimThayException("Không có sách giáo khoa của nhà xuất bản " + nxb);
        }
        return ketQua;
    }
}
