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
        if(src == btnXoaTrang)
        {

        }
    }

    public static void main(String[] args)
    {
        new NhanVien_UI().setVisible(true);
    }
}
