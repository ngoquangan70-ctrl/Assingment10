

package com.mycompany.assignment10;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.*;
public class Assignment10 {



class Nguoi {
    protected String hoVaTen;
    protected Date ngaySinh;
    protected String gioiTinh;
    protected int cmnd;

    public Nguoi() {}

    public Nguoi(String hoVaTen, Date ngaySinh, String gioiTinh, int cmnd) {
        this.hoVaTen = hoVaTen;
        this.ngaySinh = ngaySinh;
        this.gioiTinh = gioiTinh;
        this.cmnd = cmnd;
    }

   
    public String getHoVaTen() { return hoVaTen; }
    public void setHoVaTen(String hoVaTen) { this.hoVaTen = hoVaTen; }

    public Date getNgaySinh() { return ngaySinh; }
    public void setNgaySinh(Date ngaySinh) { this.ngaySinh = ngaySinh; }

    public String getGioiTinh() { return gioiTinh; }
    public void setGioiTinh(String gioiTinh) { this.gioiTinh = gioiTinh; }

    public int getCmnd() { return cmnd; }
    public void setCmnd(int cmnd) { this.cmnd = cmnd; }

   
    public void nhapThongTin() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Nhap ho va ten: ");
        hoVaTen = sc.nextLine();
        System.out.print("Nhap ngay sinh (dd/MM/yyyy): ");
        String ns = sc.nextLine();
        try {
            ngaySinh = new SimpleDateFormat("dd/MM/yyyy").parse(ns);
        } catch (ParseException e) {
            System.out.println("Sai dinh dang ngay! Tu dong lay ngay hien tai.");
            ngaySinh = new Date();
        }
        System.out.print("Nhap gioi tinh: ");
        gioiTinh = sc.nextLine();
        System.out.print("Nhap CMND: ");
        cmnd = Integer.parseInt(sc.nextLine());
    }

    public void xuatThongTin() {
        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
        System.out.println("Ho va ten: " + hoVaTen);
        System.out.println("Ngay sinh: " + sdf.format(ngaySinh));
        System.out.println("Gioi tinh: " + gioiTinh);
        System.out.println("CMND: " + cmnd);
    }
}


class SinhVien extends Nguoi {
    private String maSinhVien;
    private String renLuyen;

    public SinhVien() {}

    public SinhVien(String hoVaTen, Date ngaySinh, String gioiTinh, int cmnd,
                    String maSinhVien, String renLuyen) {
        super(hoVaTen, ngaySinh, gioiTinh, cmnd);
        this.maSinhVien = maSinhVien;
        this.renLuyen = renLuyen;
    }

    public String getMaSinhVien() { return maSinhVien; }
    public void setMaSinhVien(String maSinhVien) { this.maSinhVien = maSinhVien; }

    public String getRenLuyen() { return renLuyen; }
    public void setRenLuyen(String renLuyen) { this.renLuyen = renLuyen; }

 
    public void danhGiaRenLuyen() {
        Scanner sc = new Scanner(System.in);
        System.out.println("Chon muc ren luyen: ");
        System.out.println("1. Gioi");
        System.out.println("2. Kha");
        System.out.println("3. Trung binh");
        System.out.println("4. Yeu");
        int choice = sc.nextInt();
        switch (choice) {
            case 1: renLuyen = "Gioi"; break;
            case 2: renLuyen = "Kha"; break;
            case 3: renLuyen = "Trung binh"; break;
            case 4: renLuyen = "Yeu"; break;
            default: renLuyen = "Khong xac dinh";
        }
    }

    public void nhapThongTin() {
        super.nhapThongTin();
        Scanner sc = new Scanner(System.in);
        System.out.print("Nhap ma sinh vien: ");
        maSinhVien = sc.nextLine();
        danhGiaRenLuyen();
    }


    public void xuatThongTin() {
        super.xuatThongTin();
        System.out.println("Ma sinh vien: " + maSinhVien);
        System.out.println("Ren luyen: " + renLuyen);
    }
}


class GiaoVien extends Nguoi {
    private String maGiaoVien;
    private String xepLoaiThiDua;

    public GiaoVien() {}

    public GiaoVien(String hoVaTen, Date ngaySinh, String gioiTinh, int cmnd,
                    String maGiaoVien, String xepLoaiThiDua) {
        super(hoVaTen, ngaySinh, gioiTinh, cmnd);
        this.maGiaoVien = maGiaoVien;
        this.xepLoaiThiDua = xepLoaiThiDua;
    }

    public String getMaGiaoVien() { return maGiaoVien; }
    public void setMaGiaoVien(String maGiaoVien) { this.maGiaoVien = maGiaoVien; }

    public String getXepLoaiThiDua() { return xepLoaiThiDua; }
    public void setXepLoaiThiDua(String xepLoaiThiDua) { this.xepLoaiThiDua = xepLoaiThiDua; }

 
    public void xepLoaiThiDua() {
        Scanner sc = new Scanner(System.in);
        System.out.println("Chon xep loai thi dua: ");
        System.out.println("1. Loai A");
        System.out.println("ket thuc chuong trinh");
    }
}
}

