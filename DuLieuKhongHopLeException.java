// Ngoại lệ tự định nghĩa: dữ liệu nhập vào không hợp lệ
public class DuLieuKhongHopLeException extends Exception {
    public DuLieuKhongHopLeException(String thongBao) {
        super(thongBao);
    }
}
