package ThongTinNhanVien;

import java.io.Serializable;
import java.util.Objects;

public class NhanVien implements Serializable
{
    private String maNV, ho, ten, phongBan;
    private int tuoi;
    private double luong;

    public NhanVien(String maNV, String ho, String ten, String phongBan, int tuoi, double luong)
    {
        this.maNV = maNV;
        this.ho = ho;
        this.ten = ten;
        this.phongBan = phongBan;
        this.tuoi = tuoi;
        this.luong = luong;
    }

    public NhanVien()
    {
        this("", "", "", "", 0, 0.0);
    }

    public String getMaNV()
    {
        return maNV;
    }

    public void setMaNV(String maNV)
    {
        this.maNV = maNV;
    }

    public String getHo()
    {
        return ho;
    }

    public void setHo(String ho)
    {
        this.ho = ho;
    }

    public String getTen()
    {
        return ten;
    }

    public void setTen(String ten)
    {
        this.ten = ten;
    }

    public String getPhongBan()
    {
        return phongBan;
    }

    public void setPhongBan(String phongBan)
    {
        this.phongBan = phongBan;
    }

    public int getTuoi()
    {
        return tuoi;
    }

    public void setTuoi(int tuoi)
    {
        this.tuoi = tuoi;
    }

    public double getLuong()
    {
        return luong;
    }

    public void setLuong(double luong)
    {
        this.luong = luong;
    }

    @Override
    public boolean equals(Object o)
    {
        if (o == null || getClass() != o.getClass()) return false;
        NhanVien nhanVien = (NhanVien) o;
        return Objects.equals(maNV, nhanVien.maNV);
    }

    @Override
    public int hashCode()
    {
        return Objects.hashCode(maNV);
    }
}
