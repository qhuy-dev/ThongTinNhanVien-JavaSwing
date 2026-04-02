package ThongTinNhanVien;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;

public class LuuDuLieu
{
    public boolean ghiFile(Object obj, String dataFile)
    {
        try
        {
            FileOutputStream fos = new FileOutputStream(dataFile);
            ObjectOutputStream oos = new ObjectOutputStream(fos);
            oos.writeObject(obj);
            oos.close();
            return true;
        }
        catch(Exception e)
        {
            e.printStackTrace();
            return false;
        }
    }
    public Object docFile(String dataFile)
    {
        Object obj = null;
        try
        {
            FileInputStream fis = new FileInputStream(dataFile);
            ObjectInputStream ois = new ObjectInputStream(fis);
            obj = ois.readObject();
        }
        catch(Exception e)
        {
            e.printStackTrace();
        }
        return obj;
    }
}
