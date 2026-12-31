import java.io.IOException;
import java.util.ArrayList;
import java.util.Scanner;

public class QuanLyThuVien {
    static final String TEN_FILE = "SACH.TXT";
    static Scanner sc = new Scanner(System.in);
    static DSSach dsSach = new DSSach();

    static String docChuoi(String thongBao) {
        System.out.print(thongBao);
        return sc.nextLine().trim();
    }

    static int docSoNguyen(String thongBao) {
        while (true) {
            try {
                return Integer.parseInt(docChuoi(thongBao));
            } catch (NumberFormatException e) {
                System.out.println("Phải nhập số nguyên, vui lòng nhập lại!");
            }
        }
    }

    static double docSoThuc(String thongBao) {
        while (true) {
            try {
                return Double.parseDouble(docChuoi(thongBao));
            } catch (NumberFormatException e) {
                System.out.println("Phải nhập số, vui lòng nhập lại!");
            }
        }
    }

    // loai: 1 = giáo khoa, 2 = tham khảo
    static Sach nhapSach(int loai, String ma) throws DuLieuKhongHopLeException {
        String tieuDe = docChuoi("Tiêu đề: ");
        String tacGia = docChuoi("Tác giả: ");
        int soLuong = docSoNguyen("Số lượng: ");
        int namXB = docSoNguyen("Năm xuất bản: ");
        System.out.println("Ngày nhập:");
        int ngay = docSoNguyen("  Ngày: ");
        int thang = docSoNguyen("  Tháng: ");
        int nam = docSoNguyen("  Năm: ");
        double donGia = docSoThuc("Đơn giá: ");
        String nxb = docChuoi("Nhà xuất bản: ");
        if (loai == 1) {
            String tinhTrang = docChuoi("Tình trạng (moi/cu): ");
            return new SachGiaoKhoa(ma, tieuDe, tacGia, soLuong, namXB, ngay, thang, nam, donGia, nxb, tinhTrang);
        }
        double thue = docSoThuc("Thuế: ");
        return new SachThamKhao(ma, tieuDe, tacGia, soLuong, namXB, ngay, thang, nam, donGia, nxb, thue);
    }

    static void themSach(int loai) throws DuLieuKhongHopLeException {
        String ma = docChuoi("Mã sách: ");
        if (dsSach.trungMa(ma)) {
            throw new DuLieuKhongHopLeException("Mã sách " + ma + " đã tồn tại!");
        }
        dsSach.them(nhapSach(loai, ma));
        System.out.println("Đã thêm sách.");
    }

    static void suaSach() throws DuLieuKhongHopLeException, KhongTimThayException {
        Sach cu = dsSach.timTheoMa(docChuoi("Mã sách cần sửa: "));
        cu.hienthiThongTin();
        System.out.println("Nhập thông tin mới (giữ nguyên mã):");
        int loai = (cu instanceof SachGiaoKhoa) ? 1 : 2;
        dsSach.sua(cu.getMaSach(), nhapSach(loai, cu.getMaSach()));
        System.out.println("Đã sửa sách.");
    }

    static void inKetQua(ArrayList<Sach> ds) {
        for (Sach s : ds) {
            s.hienthiThongTin();
            System.out.println("-----------------------------");
        }
    }

    static void timKiem() throws KhongTimThayException {
        int kieu = docSoNguyen("Tìm theo (1: mã, 2: tiêu đề): ");
        if (kieu == 1) {
            dsSach.timTheoMa(docChuoi("Mã sách: ")).hienthiThongTin();
        } else if (kieu == 2) {
            inKetQua(dsSach.timTheoTieuDe(docChuoi("Từ khóa: ")));
        } else {
            System.out.println("Lựa chọn không hợp lệ!");
        }
    }

    static void inMenu() {
        System.out.println("\n QUẢN LÝ SÁCH THƯ VIỆN ");
        System.out.println("1. Thêm sách giáo khoa");
        System.out.println("2. Thêm sách tham khảo");
        System.out.println("3. Hiển thị danh sách");
        System.out.println("4. Tìm kiếm sách");
        System.out.println("5. Sửa sách");
        System.out.println("6. Xóa sách");
        System.out.println("7. Thống kê tổng tiền");
        System.out.println("8. Trung bình đơn giá sách tham khảo");
        System.out.println("9. Xuất sách giáo khoa theo nhà xuất bản");
        System.out.println("10. Ghi file " + TEN_FILE);
        System.out.println("11. Đọc file " + TEN_FILE);
        System.out.println("12. Thêm dữ liệu mẫu");
        System.out.println("0. Thoát");
    }

    public static void main(String[] args) {
        int chon;
        do {
            inMenu();
            chon = docSoNguyen("Chọn chức năng: ");
            try {
                switch (chon) {
                    case 1:
                        themSach(1);
                        break;
                    case 2:
                        themSach(2);
                        break;
                    case 3:
                        dsSach.hienThi();
                        break;
                    case 4:
                        timKiem();
                        break;
                    case 5:
                        suaSach();
                        break;
                    case 6:
                        dsSach.xoa(docChuoi("Mã sách cần xóa: "));
                        System.out.println("Đã xóa sách.");
                        break;
                    case 7:
                        System.out.printf("Sách giáo khoa: %,.0f%n", dsSach.tongTienGiaoKhoa());
                        System.out.printf("Sách tham khảo: %,.0f%n", dsSach.tongTienThamKhao());
                        System.out.printf("Tất cả sách: %,.0f%n", dsSach.tongTien());
                        break;
                    case 8:
                        System.out.printf("Trung bình đơn giá STK: %,.2f%n", dsSach.trungBinhDonGiaThamKhao());
                        break;
                    case 9:
                        inKetQua(dsSach.giaoKhoaTheoNXB(docChuoi("Nhà xuất bản: ")));
                        break;
                    case 10:
                        DocGhiFile.ghi(TEN_FILE, dsSach);
                        System.out.println("Đã ghi " + dsSach.getDanhSach().size() + " cuốn vào " + TEN_FILE);
                        break;
                    case 11:
                        dsSach = DocGhiFile.doc(TEN_FILE);
                        System.out.println("Đã đọc " + dsSach.getDanhSach().size() + " cuốn từ " + TEN_FILE);
                        break;
                    case 12:
                        // Tạo đối tượng trực tiếp bằng constructor
                        Sach s1 = new SachGiaoKhoa("GK01", "Toan 10", "Ha Huy Khoai", 10, 2022,
                                5, 9, 2025, 25000, "Giao Duc", "moi");
                        Sach s2 = new SachThamKhao("TK01", "Lap trinh Java", "Nguyen Van A", 3, 2021,
                                15, 3, 2025, 90000, "Tre", 5000);
                        dsSach.them(s1);
                        dsSach.them(s2);
                        System.out.println("Đã thêm 2 sách mẫu.");
                        break;
                    case 0:
                        System.out.println("Kết thúc chương trình.");
                        break;
                    default:
                        System.out.println("Lựa chọn không hợp lệ!");
                }
            } catch (DuLieuKhongHopLeException | KhongTimThayException e) {
                System.out.println("Lỗi: " + e.getMessage());
            } catch (IOException e) {
                System.out.println("Lỗi đọc/ghi file: " + e.getMessage());
            }
        } while (chon != 0);
    }
}
