package ThongTinNhanVien;

import java.util.ArrayList;

public class NhanVien_QuanLy
{
    ArrayList<NhanVien> listNV;
    public NhanVien_QuanLy()
    {
        listNV = new ArrayList<NhanVien>();
    }
    public boolean themNhanVien(NhanVien nv)
    {
        if(listNV.contains(nv))
        {
            return false;
        }
        listNV.add(nv);
        return true;
    }
    public void xoaNhanVien(int index)
    {
        if(index >= 0 && index < listNV.size())
        {
            listNV.remove(index);
        }
    }

    public int timNhanVienTheoMa(String ma)
    {
        for(int i = 0; i < listNV.size(); i++)
        {
            if(listNV.get(i).getMaNV().equalsIgnoreCase(ma))
            {
                return i;
            }
        }
        return -1;
    }

    public ArrayList<NhanVien> getListNV()
    {
        return listNV;
    }
}
