import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;

public class DocGhiFile {

    public static void ghi(String tenFile, DSSach dsSach) throws IOException {
        // try-with-resources: tự đóng file
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(tenFile, StandardCharsets.UTF_8))) {
            for (Sach s : dsSach.getDanhSach()) {
                bw.write(s.toFileString());
                bw.newLine();
            }
        }
    }

    // Dòng nào sai dữ liệu thì báo lỗi và bỏ qua
    public static DSSach doc(String tenFile) throws IOException {
        DSSach dsMoi = new DSSach();
        try (BufferedReader br = new BufferedReader(new FileReader(tenFile, StandardCharsets.UTF_8))) {
            String dong;
            int soDong = 0;
            while ((dong = br.readLine()) != null) {
                soDong++;
                if (dong.trim().isEmpty()) {
                    continue;
                }
                try {
                    dsMoi.them(taoSach(dong));
                } catch (NumberFormatException e) {
                    System.out.println("Dòng " + soDong + " bị bỏ qua: sai định dạng số.");
                } catch (DuLieuKhongHopLeException e) {
                    System.out.println("Dòng " + soDong + " bị bỏ qua: " + e.getMessage());
                }
            }
        }
        return dsMoi;
    }

    private static Sach taoSach(String dong) throws DuLieuKhongHopLeException {
        String[] t = dong.split("\\|");
        if (t.length != 12 || !(t[0].equals("GK") || t[0].equals("TK"))) {
            throw new DuLieuKhongHopLeException("Sai cấu trúc dòng!");
        }
        int soLuong = Integer.parseInt(t[4]);
        int namXB = Integer.parseInt(t[5]);
        int ngay = Integer.parseInt(t[6]);
        int thang = Integer.parseInt(t[7]);
        int nam = Integer.parseInt(t[8]);
        double donGia = Double.parseDouble(t[9]);
        if (t[0].equals("GK")) {
            return new SachGiaoKhoa(t[1], t[2], t[3], soLuong, namXB, ngay, thang, nam, donGia, t[10], t[11]);
        }
        return new SachThamKhao(t[1], t[2], t[3], soLuong, namXB, ngay, thang, nam, donGia, t[10],
                Double.parseDouble(t[11]));
    }
}
