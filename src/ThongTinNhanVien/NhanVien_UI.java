package ThongTinNhanVien;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.text.DecimalFormat;
import java.util.ArrayList;

public class NhanVien_UI extends JFrame implements ActionListener
{
    //Khai báo UI
    private JTextField txtMaNV, txtHo, txtTen, txtTuoi, txtTienLuong, txtTimKiem;
    private JComboBox<String> cmbPhongBan;
    private JButton btnTim, btnThem, btnXoaTrang, btnXoa, btnLuu;
    private JTable table;
    private DefaultTableModel tableModel;
    private DecimalFormat df = new DecimalFormat("#,##0.00 VNĐ");

    //Khai báo các Class
    private NhanVien_QuanLy qlNV;
    private LuuDuLieu fileDao;
    private final String FILE_PATH = "src/ThongTinNhanVien/data.txt";

    public NhanVien_UI()
    {
        qlNV = new NhanVien_QuanLy();
        fileDao = new LuuDuLieu();

        setTitle("ThongTinNhanVien");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(850, 600);
        setResizable(false);
        setLocationRelativeTo(null);

        //NORTH PANEL
        JPanel pnlNorth = new JPanel();
        JLabel lblTitle = new JLabel("THÔNG TIN NHÂN VIÊN");
        lblTitle.setForeground(Color.BLUE);
        lblTitle.setFont(new Font("Arial", Font.BOLD, 28));
        pnlNorth.add(lblTitle);
        add(pnlNorth, BorderLayout.NORTH);

        //CENTER PANEL
        JPanel pnlCenter = new JPanel(new BorderLayout());

        //North Center Panel
        Box bv = Box.createVerticalBox();
        Box bh1 = Box.createHorizontalBox();
        Box bh2 = Box.createHorizontalBox();
        Box bh3 = Box.createHorizontalBox();
        Box bh4 = Box.createHorizontalBox();
        pnlCenter.add(bv, BorderLayout.NORTH);
        add(pnlCenter, BorderLayout.CENTER);

        //Label
        JLabel lblMaNV = new JLabel("Mã nhân viên:");
        JLabel lblHo = new JLabel("Họ:");
        JLabel lblTen = new JLabel("Tên nhân viên:");
        JLabel lblTuoi = new JLabel("Tuổi:");
        JLabel lblTienLuong = new JLabel("Tiền lương:");
        JLabel lblPhongBan = new JLabel("Phòng ban:");
        JLabel lblTiemKiem = new JLabel("Nhập mã số cần tìm kiếm");

        //Box 1
        bh1.add(lblMaNV);
        bh1.add(txtMaNV = new JTextField());
        bv.add(bh1);
        bv.add(Box.createVerticalStrut(10));

        //Box 2
        bh2.add(lblHo);
        bh2.add(txtHo = new JTextField());
        bh2.add(lblTen);
        bh2.add(txtTen = new JTextField());
        bv.add(bh2);
        bv.add(Box.createVerticalStrut(10));

        //Box 3
        bh3.add(lblTuoi);
        bh3.add(txtTuoi = new JTextField());
        bh3.add(lblPhongBan);
        String[] phongBanList = {
                "Phòng kỹ thuật",
                "Phòng nhân sự",
                "Phòng tổ chức"
        };
        cmbPhongBan = new JComboBox<>(phongBanList);
        bh3.add(cmbPhongBan);
        bv.add(bh3);
        bv.add(Box.createVerticalStrut(10));

        //Box 4
        bh4.add(lblTienLuong);
        bh4.add(txtTienLuong = new JTextField());
        bv.add(bh4);
        bv.add(Box.createVerticalStrut(10));

        //Set kích thước cho North Center Panel
        lblHo.setPreferredSize(lblMaNV.getPreferredSize());
        lblTuoi.setPreferredSize(lblMaNV.getPreferredSize());
        lblTienLuong.setPreferredSize(lblMaNV.getPreferredSize());

        txtMaNV.setMaximumSize(new Dimension(Integer.MAX_VALUE, 25));
        txtHo.setMaximumSize(txtMaNV.getMaximumSize());
        txtTen.setMaximumSize(txtMaNV.getMaximumSize());
        txtTuoi.setMaximumSize(txtMaNV.getMaximumSize());
        txtTienLuong.setMaximumSize(txtMaNV.getMaximumSize());

        //JTable - Bảng dữ liệu
        String[] header = {
                "Mã NV",
                "Họ",
                "Tên",
                "Tuổi",
                "Tiền lương",
                "Phòng ban"
        };

        //Cho phép sửa lại bảng trừ cột mã nhân viên
        tableModel = new DefaultTableModel(header, 0)
        {
            @Override
            public boolean isCellEditable(int row, int column)
            {
                return column != 0;
            }
        };
        table = new JTable(tableModel);
        table.setRowHeight(30);
        JScrollPane scrollPane = new JScrollPane(table);
        pnlCenter.add(scrollPane, BorderLayout.CENTER);
        add(pnlCenter, BorderLayout.CENTER);

        //Xử lý phòng ban combobox
        String[] cmbPhongBanList = {
                "Phòng kỹ thuật",
                "Phòng nhân sự",
                "Phòng tổ chức"
        };
        JComboBox<String> cmbPhongBanTable = new JComboBox<>(cmbPhongBanList);
        table.getColumnModel().getColumn(5).setCellEditor(new DefaultCellEditor(cmbPhongBanTable));

        //SOUTH PANEL
        JPanel pnlSouth = new JPanel(new FlowLayout(FlowLayout.LEFT));
        add(pnlSouth, BorderLayout.SOUTH);

        //Panel tìm kiếm
        JPanel pnlTimKiem = new JPanel();
        pnlTimKiem.setBorder(BorderFactory.createEtchedBorder());
        pnlTimKiem.add(lblTiemKiem);
        pnlTimKiem.add(txtTimKiem = new JTextField(15));
        pnlTimKiem.add(btnTim = new JButton("Tìm"));
        pnlSouth.add(pnlTimKiem);

        //JPanel chức năng
        JPanel pnlChucNang = new JPanel();
        pnlChucNang.setBorder(BorderFactory.createEtchedBorder());
        pnlChucNang.add(btnThem = new JButton("Thêm"));
        pnlChucNang.add(btnXoaTrang = new JButton("Xóa trắng"));
        pnlChucNang.add(btnXoa = new JButton("Xóa"));
        pnlChucNang.add(btnLuu = new JButton("Lưu"));
        pnlSouth.add(pnlChucNang);

        //THÊM SỰ KIỆN
        btnTim.addActionListener(this);
        btnThem.addActionListener(this);
        btnXoaTrang.addActionListener(this);
        btnXoa.addActionListener(this);
        btnLuu.addActionListener(this);


    }

    private void loadDataFromFile()
    {
        Object obj = fileDao.docFile(FILE_PATH);
        if(obj != null)
        {
            ArrayList<NhanVien> dsDocDuoc = (ArrayList<NhanVien>) obj;
            for(NhanVien nv : dsDocDuoc)
            {
                qlNV.themNhanVien(nv);
                tableModel.addRow(new Object[]{
                        nv.getMaNV(), nv.getHo(), nv.getTen(), nv.getTuoi(), df.format(nv.getLuong()), nv.getPhongBan()
                });
            }
        }
    }

    @Override
    public void actionPerformed(ActionEvent e)
    {
        Object src = e.getSource();
        if (src == btnXoaTrang)
        {
            txtMaNV.setText("");
            txtHo.setText("");
            txtTen.setText("");
            txtTuoi.setText("");
            txtTienLuong.setText("");
            cmbPhongBan.setSelectedIndex(0);
            txtMaNV.requestFocus();
        }
        if (src == btnThem)
        {
            String ma = txtMaNV.getText().trim();
            if (ma.isEmpty())
            {
                JOptionPane.showMessageDialog(this, "Mã nhân viên không được rỗng", "Lỗi", JOptionPane.ERROR_MESSAGE);
                txtMaNV.requestFocus();
                return;
            }
            try
            {
                int tuoi = Integer.parseInt(txtTuoi.getText().trim());
                if (tuoi < 18 || tuoi > 60)
                {
                    JOptionPane.showMessageDialog(this, "Tuổi phải từ 18 đến 60", "Lỗi", JOptionPane.ERROR_MESSAGE);
                    txtTuoi.requestFocus();
                    return;
                }
                double luong = Double.parseDouble(txtTienLuong.getText().trim());
                if (luong <= 0)
                {
                    JOptionPane.showMessageDialog(this, "Tiền lương phải lớn hơn 0");
                    txtTienLuong.requestFocus();
                    return;
                }

                String phongBan = cmbPhongBan.getSelectedItem().toString();

                NhanVien nv = new NhanVien(
                        ma, txtHo.getText().trim(), txtTen.getText().trim(),
                        phongBan, tuoi, luong
                );

                if (qlNV.themNhanVien(nv))
                {
                    tableModel.addRow(new Object[]{
                            nv.getMaNV(), nv.getHo(), nv.getTen(),
                            nv.getTuoi(), df.format(nv.getLuong()), nv.getPhongBan()
                    });
                    btnXoaTrang.doClick();
                } else
                {
                    JOptionPane.showMessageDialog(this, "Trùng mã nhân viên!", "Lỗi", JOptionPane.ERROR_MESSAGE);
                    txtMaNV.selectAll();
                    txtMaNV.requestFocus();
                }
            } catch (Exception ex)
            {
                JOptionPane.showMessageDialog(this, "Tuổi và Luơng phải là số!", "Lỗi", JOptionPane.ERROR_MESSAGE);
            }
        }
        if (src == btnXoa)
        {
            int row = table.getSelectedRow();
            if (row != -1)
            {
                int confirm = JOptionPane.showConfirmDialog(this, "Chắc chắn xóa nhân viên này?", "Cảnh báo", JOptionPane.YES_NO_OPTION);
                if (confirm == JOptionPane.YES_OPTION)
                {
                    tableModel.removeRow(row);
                    qlNV.xoaNhanVien(row);
                }

            } else
            {
                JOptionPane.showMessageDialog(this, "Vui lòng chọn 1 dòng trên bảng để xóa", "Lỗi", JOptionPane.ERROR_MESSAGE);
            }
        }
        if (src == btnTim)
        {
            String maTimKiem = txtTimKiem.getText().trim();

            tableModel.setRowCount(0);

            if (maTimKiem.isEmpty())
            {
                for (NhanVien nv : qlNV.getListNV())
                {
                    tableModel.addRow(new Object[]{
                            nv.getMaNV(), nv.getHo(), nv.getTen(),
                            nv.getTuoi(), df.format(nv.getLuong()), nv.getPhongBan()
                    });
                }
            }
            else
            {
                int index = qlNV.timNhanVienTheoMa(maTimKiem);

                if (index != -1)
                {
                    NhanVien nv = qlNV.getListNV().get(index);
                    tableModel.addRow(new Object[]{
                            nv.getMaNV(), nv.getHo(), nv.getTen(),
                            nv.getTuoi(), df.format(nv.getLuong()), nv.getPhongBan()
                    });
                }
                else
                {
                    JOptionPane.showMessageDialog(this,
                            "Không tìm thấy nhân viên có mã: " + maTimKiem,
                            "Thông báo", JOptionPane.INFORMATION_MESSAGE);

                    for (NhanVien nv : qlNV.getListNV())
                    {
                        tableModel.addRow(new Object[]{
                                nv.getMaNV(), nv.getHo(), nv.getTen(),
                                nv.getTuoi(), df.format(nv.getLuong()), nv.getPhongBan()
                        });
                    }
                }
            }
        }
        if (src == btnLuu)
        {
            if (fileDao.ghiFile(qlNV.getListNV(), FILE_PATH))
            {
                JOptionPane.showMessageDialog(this, "Lưu dữ liệu thành công", "Thông báo", JOptionPane.INFORMATION_MESSAGE);
            }
            else
            {
                JOptionPane.showMessageDialog(this, "Lỗi lưu file", "Lỗi", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    public static void main(String[] args)
    {
        new NhanVien_UI().setVisible(true);
    }
}
