import javax.swing.*;
import javax.swing.table.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.Timestamp;
import java.sql.Types;
import java.util.List;
import java.text.SimpleDateFormat;

public class TaskMasterApp extends JFrame {
    private int currentUserId = 1;
    private JTable taskTable;
    private DefaultTableModel tableModel;
    private JComboBox<String> cbPrioritas;
    private JComboBox<String> cbStatus;
    private JComboBox<Kategori> cbKategori;
    private JTextArea txtDeskripsi;
    private JTextField txtTenggat;
    private SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm");
    
    public TaskMasterApp() {
        initComponents();
        loadTugas();
    }
    
    private void initComponents() {
        setTitle("TaskMaster");
        setSize(900, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        
        
        JPanel mainPanel = new JPanel(new BorderLayout(10, 10));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        
   
        JPanel topPanel = new JPanel(new BorderLayout(10, 10));
        topPanel.setBorder(BorderFactory.createTitledBorder("Tambah/Edit Tugas"));
        
        JPanel formPanel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.insets = new Insets(5, 5, 5, 5);
        

        gbc.gridx = 0; gbc.gridy = 0;
        formPanel.add(new JLabel("Deskripsi:"), gbc);
        
        txtDeskripsi = new JTextArea(3, 20);
        txtDeskripsi.setLineWrap(true);
        JScrollPane scrollDesc = new JScrollPane(txtDeskripsi);
        gbc.gridx = 1; gbc.gridwidth = 3;
        formPanel.add(scrollDesc, gbc);
        
   
        gbc.gridx = 0; gbc.gridy = 1; gbc.gridwidth = 1;
        formPanel.add(new JLabel("Kategori:"), gbc);
        
        cbKategori = new JComboBox<>();
        cbKategori.addItem(null);
        for (Kategori k : KategoriDAO.getAllKategori()) {
            cbKategori.addItem(k);
        }
        gbc.gridx = 1;
        formPanel.add(cbKategori, gbc);
        
      
        gbc.gridx = 2;
        formPanel.add(new JLabel("Prioritas:"), gbc);
        
        cbPrioritas = new JComboBox<>(new String[]{"Mudah", "Sedang", "Sulit"});
        gbc.gridx = 3;
        formPanel.add(cbPrioritas, gbc);
        
      
        gbc.gridx = 0; gbc.gridy = 2;
        formPanel.add(new JLabel("Tenggat (yyyy-MM-dd HH:mm):"), gbc);
        
        txtTenggat = new JTextField(20);
        gbc.gridx = 1;
        formPanel.add(txtTenggat, gbc);
        
       
        gbc.gridx = 2;
        formPanel.add(new JLabel("Status Pengerjaan:"), gbc);
        
        cbStatus = new JComboBox<>(new String[]{"0%","10%","20%","30%","40%","50%","60%","70%","80%","90%","100%",});
        gbc.gridx = 3;
        formPanel.add(cbStatus, gbc);
        
        topPanel.add(formPanel, BorderLayout.CENTER);
        
        
        JPanel btnPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        JButton btnTambah = new JButton("Tambah Tugas");
        JButton btnEdit = new JButton("Edit Tugas");
        JButton btnHapus = new JButton("Hapus Tugas");
        JButton btnClear = new JButton("Clear Form");
        
        btnTambah.addActionListener(e -> tambahTugas());
        btnEdit.addActionListener(e -> editTugas());
        btnHapus.addActionListener(e -> hapusTugas());
        btnClear.addActionListener(e -> clearForm());
        
        btnPanel.add(btnTambah);
        btnPanel.add(btnEdit);
        btnPanel.add(btnHapus);
        btnPanel.add(btnClear);
        
        topPanel.add(btnPanel, BorderLayout.SOUTH);
        
        
        String[] columns = {"No", "Deskripsi", "Kategori", "Prioritas", "Status", "Tenggat", "Dibuat"};
        tableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        
        taskTable = new JTable(tableModel);
        taskTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        taskTable.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) {
                if (e.getClickCount() == 2) {
                    loadSelectedTask();
                }
            }
        });
        
        JScrollPane scrollPane = new JScrollPane(taskTable);
        scrollPane.setBorder(BorderFactory.createTitledBorder("Daftar Tugas"));
        
      
        JPanel bottomPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        bottomPanel.add(new JLabel("Urutkan berdasarkan:"));
        
        JComboBox<String> cbSort = new JComboBox<>(new String[]{"Terbaru", "Prioritas", "Tenggat", "Status"});
        cbSort.addActionListener(e -> {
            String selected = (String) cbSort.getSelectedItem();
            sortTugas(selected);
        });
        bottomPanel.add(cbSort);
        
        JButton btnRefresh = new JButton("Refresh");
        btnRefresh.addActionListener(e -> loadTugas());
        bottomPanel.add(btnRefresh);
        
  
        mainPanel.add(topPanel, BorderLayout.NORTH);
        mainPanel.add(scrollPane, BorderLayout.CENTER);
        mainPanel.add(bottomPanel, BorderLayout.SOUTH);
        
        add(mainPanel);
    }
    
    private void loadTugas() {
        tableModel.setRowCount(0);
        List<Tugas> tugasList = TugasDAO.getAllTugas(currentUserId);
        
        for (Tugas tugas : tugasList) {
            String kategori = "-";
            if (tugas.getIdKategori() != null) {
                Kategori k = KategoriDAO.getKategoriById(tugas.getIdKategori());
                if (k != null) kategori = k.getNamaKategori();
            }
            
            tableModel.addRow(new Object[]{
                tugas.getIdTugas(),
                tugas.getDeskripsi(),
                kategori,
                tugas.getPrioritas(),
                tugas.getStatus(),
                tugas.getTenggat_waktu() != null ? dateFormat.format(tugas.getTenggat_waktu()) : "-",
                dateFormat.format(tugas.getCreatedAt())
            });
        }
    }
    
    private void tambahTugas() {
        if (txtDeskripsi.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Deskripsi tidak boleh kosong!", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        Timestamp tenggat = null;
        if (!txtTenggat.getText().trim().isEmpty()) {
            try {
                tenggat = new Timestamp(dateFormat.parse(txtTenggat.getText()).getTime());
            } catch (Exception e) {
                JOptionPane.showMessageDialog(this, "Format tanggal salah! Gunakan: yyyy-MM-dd HH:mm", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
        }
        
        Kategori selectedKategori = (Kategori) cbKategori.getSelectedItem();
        Integer idKategori = selectedKategori != null ? selectedKategori.getIdKategori() : null;
        
        Tugas tugas = new Tugas(
            0, 
            currentUserId, 
            null, 
            idKategori,
            txtDeskripsi.getText(),
            tenggat,
            (String) cbPrioritas.getSelectedItem(),
            (String) cbStatus.getSelectedItem(),
            null
        );
        
        if (TugasDAO.tambahTugas(tugas)) {
            JOptionPane.showMessageDialog(this, "Tugas berhasil ditambahkan!");
            clearForm();
            loadTugas();
        } else {
            JOptionPane.showMessageDialog(this, "Gagal menambahkan tugas!", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private void editTugas() {
        int selectedRow = taskTable.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Pilih tugas yang akan diedit!", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        if (txtDeskripsi.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Deskripsi tidak boleh kosong!", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        int idTugas = (int) tableModel.getValueAt(selectedRow, 0);
        
        Timestamp tenggat = null;
        if (!txtTenggat.getText().trim().isEmpty()) {
            try {
                tenggat = new Timestamp(dateFormat.parse(txtTenggat.getText()).getTime());
            } catch (Exception e) {
                JOptionPane.showMessageDialog(this, "Format tanggal salah! Gunakan: yyyy-MM-dd HH:mm", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
        }
        
        Kategori selectedKategori = (Kategori) cbKategori.getSelectedItem();
        Integer idKategori = selectedKategori != null ? selectedKategori.getIdKategori() : null;
        
        Tugas tugas = new Tugas(
            idTugas,
            currentUserId,
            null,
            idKategori,
            txtDeskripsi.getText(),
            tenggat,
            (String) cbPrioritas.getSelectedItem(),
            (String) cbStatus.getSelectedItem(),
            null
        );
        
        if (TugasDAO.editTugas(tugas)) {
            JOptionPane.showMessageDialog(this, "Tugas berhasil diupdate!");
            clearForm();
            loadTugas();
        } else {
            JOptionPane.showMessageDialog(this, "Gagal mengupdate tugas!", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private void hapusTugas() {
        int selectedRow = taskTable.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Pilih tugas yang akan dihapus!", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        int confirm = JOptionPane.showConfirmDialog(this, "Apakah Anda yakin ingin menghapus tugas ini?", "Konfirmasi", JOptionPane.YES_NO_OPTION);
        if (confirm == JOptionPane.YES_OPTION) {
            int idTugas = (int) tableModel.getValueAt(selectedRow, 0);
            
            if (TugasDAO.hapusTugas(idTugas)) {
                JOptionPane.showMessageDialog(this, "Tugas berhasil dihapus!");
                clearForm();
                loadTugas();
            } else {
                JOptionPane.showMessageDialog(this, "Gagal menghapus tugas!", "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }
    
    private void loadSelectedTask() {
        int selectedRow = taskTable.getSelectedRow();
        if (selectedRow == -1) return;
        
        txtDeskripsi.setText((String) tableModel.getValueAt(selectedRow, 1));
        
        String kategoriName = (String) tableModel.getValueAt(selectedRow, 2);
        for (int i = 0; i < cbKategori.getItemCount(); i++) {
            Kategori k = cbKategori.getItemAt(i);
            if (k != null && k.getNamaKategori().equals(kategoriName)) {
                cbKategori.setSelectedItem(k);
                break;
            }
        }
        
        cbPrioritas.setSelectedItem(tableModel.getValueAt(selectedRow, 3));
        cbStatus.setSelectedItem(tableModel.getValueAt(selectedRow, 4));
        
        String tenggat = (String) tableModel.getValueAt(selectedRow, 5);
        txtTenggat.setText(tenggat.equals("-") ? "" : tenggat);
    }
    
    private void clearForm() {
        txtDeskripsi.setText("");
        txtTenggat.setText("");
        cbKategori.setSelectedIndex(0);
        cbPrioritas.setSelectedIndex(0);
        cbStatus.setSelectedIndex(0);
        taskTable.clearSelection();
    }
    
    private void sortTugas(String sortBy) {
        tableModel.setRowCount(0);
        List<Tugas> tugasList = TugasDAO.sortTugas(currentUserId, sortBy);
        
        for (Tugas tugas : tugasList) {
            String kategori = "-";
            if (tugas.getIdKategori() != null) {
                Kategori k = KategoriDAO.getKategoriById(tugas.getIdKategori());
                if (k != null) kategori = k.getNamaKategori();
            }
            
            tableModel.addRow(new Object[]{
                tugas.getIdTugas(),
                tugas.getDeskripsi(),
                kategori,
                tugas.getPrioritas(),
                tugas.getStatus(),
                tugas.getTenggat_waktu() != null ? dateFormat.format(tugas.getTenggat_waktu()) : "-",
                dateFormat.format(tugas.getCreatedAt())
            });
        }
    }
    
    public static void main(String[] args) {
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            e.printStackTrace();
        }
        
        SwingUtilities.invokeLater(() -> {
            new TaskMasterApp().setVisible(true);
        });
    }
}
