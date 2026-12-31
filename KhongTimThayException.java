// Ngoại lệ tự định nghĩa: không tìm thấy sách
public class KhongTimThayException extends Exception {
    public KhongTimThayException(String thongBao) {
        super(thongBao);
    }
}
