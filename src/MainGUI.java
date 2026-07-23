import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class MainGUI extends JFrame {

    private JTextField txtNama;
    private JTextField txtBounty;
    private JTable table;
    private DefaultTableModel tableModel;

    private final TargetDAO targetDAO = new TargetDAO();

    public MainGUI() {
        setTitle("Nusantara Cyber - Bounty Target Database");
        setSize(650, 450);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        add(buildFormPanel(), BorderLayout.NORTH);
        add(buildTablePanel(), BorderLayout.CENTER);
    }
    private JPanel buildFormPanel() {
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBorder(BorderFactory.createTitledBorder("Input Data Buronan"));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        gbc.gridx = 0; gbc.gridy = 0;
        panel.add(new JLabel("Nama Target:"), gbc);
        txtNama = new JTextField(20);
        gbc.gridx = 1;
        panel.add(txtNama, gbc);

        gbc.gridx = 0; gbc.gridy = 1;
        panel.add(new JLabel("Harga Bounty:"), gbc);
        txtBounty = new JTextField(20);
        gbc.gridx = 1;
        panel.add(txtBounty, gbc);

        JButton btnTambah = new JButton("Tambahkan");
        gbc.gridx = 1; gbc.gridy = 2;
        panel.add(btnTambah, gbc);
        //! [UAS] - Bukti Pemahaman: menggunakan Lambda Expression sebagai pengganti
        //! class ActionListener anonim, agar kode lebih ringkas saat tombol diklik
        btnTambah.addActionListener(e -> tambahDataAction());

        return panel;
    }
    private JScrollPane buildTablePanel() {
        String[] kolom = {"ID", "Nama Target", "Harga Bounty"};
        tableModel = new DefaultTableModel(kolom, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        table = new JTable(tableModel);
        return new JScrollPane(table);
    }
    private void refreshTable() {
        //! [UAS] - Bukti Pemahaman : tabel dikosongkan dulu sebelum diisi ulang,
        //! supaya data dari MySQL tidak dobel/menumpuk tiap kali refresh dipanggil
        tableModel.setRowCount(0);

        List<Target> daftarTarget = targetDAO.getAllTarget();
        for (Target t : daftarTarget) {
            tableModel.addRow(new Object[]{
                    t.getId(), t.getNamaTarget(), t.getHargaBounty()
            });
        }
    }
    private void tambahDataAction() {
        String nama = txtNama.getText().trim();
        String bountyText = txtBounty.getText().trim();

        if (nama.isEmpty() || bountyText.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                    "Nama Target dan Harga Bounty tidak boleh kosong!",
                    "Input Tidak Lengkap", JOptionPane.WARNING_MESSAGE);
            return;
        }

        int hargaBounty;
        try {
            hargaBounty = Integer.parseInt(bountyText);
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this,
                    "Harga Bounty harus berupa ANGKA! Contoh: 5000000",
                    "Format Salah", JOptionPane.ERROR_MESSAGE);
            return;
        }

        Target targetBaru = new Target(nama, hargaBounty);
        targetDAO.simpanTarget(targetBaru);

        txtNama.setText("");
        txtBounty.setText("");

        refreshTable();
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            MainGUI frame = new MainGUI();
            frame.setVisible(true);
        });
    }
}