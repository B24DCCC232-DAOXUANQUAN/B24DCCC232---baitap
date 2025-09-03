import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Scanner;

class TaiKhoan {
    private String soTaiKhoan;
    private String tenChuTaiKhoan;
    private double soDu;

    private static double laiSuatNam = 6.0;

    public TaiKhoan(String soTaiKhoan, String tenChuTaiKhoan, double soDu) {
        this.soTaiKhoan = soTaiKhoan;
        this.tenChuTaiKhoan = tenChuTaiKhoan;
        this.soDu = soDu;
    }

    public void napTien(double soTien) {
        if (soTien > 0) {
            soDu += soTien;
            System.out.println("Nạp " + soTien + " vào tài khoản " + soTaiKhoan + " thành công.");
        } else {
            System.out.println("Số tiền nạp không hợp lệ.");
        }
    }

    public void rutTien(double soTien) {
        if (soTien > 0 && soTien <= soDu) {
            soDu -= soTien;
            System.out.println("Rút " + soTien + " từ tài khoản " + soTaiKhoan + " thành công.");
        } else {
            System.out.println("Rút tiền thất bại (không đủ số dư hoặc số tiền không hợp lệ).");
        }
    }
    public void tinhLaiMotThang() {
        double laiThang = soDu * (laiSuatNam / 100) / 12;
        soDu += laiThang;
        System.out.println("Cộng lãi " + laiThang + " vào tài khoản " + soTaiKhoan);
    }

    public void hienThi() {
        System.out.println("Số TK: " + soTaiKhoan);
        System.out.println("Chủ TK: " + tenChuTaiKhoan);
        System.out.println("Số dư: " + soDu);
        System.out.println("-------------------------");
    }

  
    public String getSoTaiKhoan() {
        return soTaiKhoan;
    }

    public double getSoDu() {
        return soDu;
    }
    public static void thayDoiLaiSuat(double laiSuatMoi) {
        if (laiSuatMoi > 0) {
            laiSuatNam = laiSuatMoi;
            System.out.println("Lãi suất đã thay đổi thành: " + laiSuatNam + "%/năm");
        } else {
            System.out.println("Lãi suất không hợp lệ.");
        }
    }

 
    public static void hienThiLaiSuat() {
        System.out.println("Lãi suất hiện tại: " + laiSuatNam + "%/năm");
    }
}

public class Main {
    public static void main(String[] args) {
        ArrayList<TaiKhoan> danhSach = new ArrayList<>();

        TaiKhoan tk1 = new TaiKhoan("1001", "Nguyen Van A", 5000);
        TaiKhoan tk2 = new TaiKhoan("1002", "Tran Thi B", 8000);
        TaiKhoan tk3 = new TaiKhoan("1003", "Le Van C", 3000);

        danhSach.add(tk1);
        danhSach.add(tk2);
        danhSach.add(tk3);

        System.out.println("== Danh sách tài khoản ban đầu ==");
        for (TaiKhoan tk : danhSach) {
            tk.hienThi();
        }

        tk1.napTien(2000);
        tk2.rutTien(1000);
        tk3.tinhLaiMotThang();


        TaiKhoan.thayDoiLaiSuat(7.5);
        TaiKhoan.hienThiLaiSuat();

        System.out.println("== Danh sách tài khoản sau giao dịch ==");
        for (TaiKhoan tk : danhSach) {
            tk.hienThi();
        }

        String soTKCanTim = "1002";
        System.out.println("== Tìm kiếm tài khoản " + soTKCanTim + " ==");
        for (TaiKhoan tk : danhSach) {
            if (tk.getSoTaiKhoan().equals(soTKCanTim)) {
                tk.hienThi();
            }
        }

        Collections.sort(danhSach, new Comparator<TaiKhoan>() {
            @Override
            public int compare(TaiKhoan t1, TaiKhoan t2) {
                return Double.compare(t2.getSoDu(), t1.getSoDu());
            }
        });

        System.out.println("== Danh sách tài khoản sắp xếp theo số dư giảm dần ==");
        for (TaiKhoan tk : danhSach) {
            tk.hienThi();
        }
    }
}
