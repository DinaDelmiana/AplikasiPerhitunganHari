import java.util.Date;
import javax.swing.JOptionPane;

public class PerhitunganHari extends javax.swing.JFrame {

    private Date tanggalPertama = null;
    private Date tanggalTerakhir = null;
    private boolean memilihPertama = true;
    
    public PerhitunganHari() {
    initComponents();
    setLocationRelativeTo(null); // biar muncul di tengah layar
    setResizable(false);         // frame tidak bisa diubah ukuran
    setPreferredSize(new java.awt.Dimension(1100, 700)); // ukuran tetap
    pack(); // menyesuaikan ukuran frame sesuai isi panel
    
    
    jCalendar1.addPropertyChangeListener("calendar", evt -> {
    Date tanggalDipilih = jCalendar1.getDate();
    java.text.SimpleDateFormat sdf = new java.text.SimpleDateFormat("EEEE, dd MMMM yyyy", new java.util.Locale("id", "ID"));

    if (memilihPertama) {
        tanggalPertama = tanggalDipilih;
        TampilHariPertama.setText(sdf.format(tanggalPertama));
        memilihPertama = false;
    } else {
        tanggalTerakhir = tanggalDipilih;
        TampilHariTerakhir.setText(sdf.format(tanggalTerakhir));
        memilihPertama = true; // supaya kalau pilih lagi, dia balik ke awal
    }
});
    }
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jPanel2 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        ComboBoxBulan = new javax.swing.JComboBox<>();
        SpinnerTahun = new javax.swing.JSpinner();
        jCalendar1 = new com.toedter.calendar.JCalendar();
        jLabel3 = new javax.swing.JLabel();
        HitungHari = new javax.swing.JButton();
        jPanel3 = new javax.swing.JPanel();
        jPanel6 = new javax.swing.JPanel();
        Bulan = new javax.swing.JLabel();
        jPanel7 = new javax.swing.JPanel();
        JumlahHari = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jPanel8 = new javax.swing.JPanel();
        HariPertama = new javax.swing.JLabel();
        jPanel9 = new javax.swing.JPanel();
        TahunKabisat = new javax.swing.JLabel();
        jPanel10 = new javax.swing.JPanel();
        HariTerakhir = new javax.swing.JLabel();
        jPanel4 = new javax.swing.JPanel();
        HitungSelisih = new javax.swing.JButton();
        TampilanSelisih = new javax.swing.JTextField();
        hasilselisih = new javax.swing.JLabel();
        btnResetSelisih = new javax.swing.JButton();
        haripertama = new javax.swing.JLabel();
        hariterakhir = new javax.swing.JLabel();
        TampilHariPertama = new javax.swing.JTextField();
        TampilHariTerakhir = new javax.swing.JTextField();
        btnResetHari = new javax.swing.JButton();
        jLabel5 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        addWindowListener(new java.awt.event.WindowAdapter() {
            public void windowClosing(java.awt.event.WindowEvent evt) {
                formWindowClosing(evt);
            }
        });
        getContentPane().setLayout(new java.awt.GridLayout(1, 0));

        jPanel1.setBackground(new java.awt.Color(210, 193, 182));

        jPanel2.setBackground(new java.awt.Color(244, 233, 215));

        jLabel1.setFont(new java.awt.Font("Fira Code Medium", 0, 15)); // NOI18N
        jLabel1.setText("Aplikasi Penghitung Hari");

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(35, 35, 35)
                .addComponent(jLabel1)
                .addContainerGap(39, Short.MAX_VALUE))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel1, javax.swing.GroupLayout.DEFAULT_SIZE, 33, Short.MAX_VALUE)
                .addContainerGap())
        );

        jLabel2.setFont(new java.awt.Font("Fira Code Medium", 0, 14)); // NOI18N
        jLabel2.setText("Pilih Bulan");

        ComboBoxBulan.setFont(new java.awt.Font("Fira Code Medium", 0, 12)); // NOI18N
        ComboBoxBulan.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Januari", "Februari", "Maret", "April", "Mei", "Juni", "Juli", "Agustus", "September", "Oktober", "November", "Desember" }));

        SpinnerTahun.setFont(new java.awt.Font("Fira Code Medium", 0, 12)); // NOI18N
        SpinnerTahun.setModel(new javax.swing.SpinnerNumberModel(2025, 1900, 2050, 1));

        jCalendar1.setBackground(new java.awt.Color(51, 102, 0));

        jLabel3.setFont(new java.awt.Font("Fira Code Medium", 0, 14)); // NOI18N
        jLabel3.setText("Pilih Tahun");

        HitungHari.setBackground(new java.awt.Color(238, 238, 233));
        HitungHari.setFont(new java.awt.Font("Fira Code Medium", 0, 14)); // NOI18N
        HitungHari.setText("Hitung Hari");
        HitungHari.setActionCommand("HitungHari");
        HitungHari.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                HitungHariActionPerformed(evt);
            }
        });

        jPanel3.setBackground(new java.awt.Color(244, 233, 215));
        jPanel3.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel6.setBackground(new java.awt.Color(229, 190, 181));
        jPanel6.setMaximumSize(new java.awt.Dimension(350, 260));
        jPanel6.setMinimumSize(new java.awt.Dimension(350, 260));
        jPanel6.setPreferredSize(new java.awt.Dimension(350, 260));

        Bulan.setFont(new java.awt.Font("Fira Code", 0, 14)); // NOI18N
        Bulan.setText("Bulan");

        javax.swing.GroupLayout jPanel6Layout = new javax.swing.GroupLayout(jPanel6);
        jPanel6.setLayout(jPanel6Layout);
        jPanel6Layout.setHorizontalGroup(
            jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel6Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(Bulan)
                .addContainerGap(401, Short.MAX_VALUE))
        );
        jPanel6Layout.setVerticalGroup(
            jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel6Layout.createSequentialGroup()
                .addGap(17, 17, 17)
                .addComponent(Bulan)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        jPanel3.add(jPanel6, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 50, 450, 55));

        jPanel7.setBackground(new java.awt.Color(229, 190, 181));

        JumlahHari.setFont(new java.awt.Font("Fira Code", 0, 14)); // NOI18N
        JumlahHari.setText("Jumlah Hari");

        javax.swing.GroupLayout jPanel7Layout = new javax.swing.GroupLayout(jPanel7);
        jPanel7.setLayout(jPanel7Layout);
        jPanel7Layout.setHorizontalGroup(
            jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel7Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(JumlahHari)
                .addContainerGap(99, Short.MAX_VALUE))
        );
        jPanel7Layout.setVerticalGroup(
            jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel7Layout.createSequentialGroup()
                .addContainerGap(19, Short.MAX_VALUE)
                .addComponent(JumlahHari)
                .addGap(18, 18, 18))
        );

        jPanel3.add(jPanel7, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 110, 200, -1));

        jLabel4.setBackground(new java.awt.Color(245, 236, 224));
        jLabel4.setFont(new java.awt.Font("Fira Code Medium", 0, 14)); // NOI18N
        jLabel4.setText("Hasil Perhitungan");
        jPanel3.add(jLabel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(18, 16, -1, -1));

        jPanel8.setBackground(new java.awt.Color(229, 190, 181));

        HariPertama.setFont(new java.awt.Font("Fira Code", 0, 14)); // NOI18N
        HariPertama.setText("Hari Pertama");

        javax.swing.GroupLayout jPanel8Layout = new javax.swing.GroupLayout(jPanel8);
        jPanel8.setLayout(jPanel8Layout);
        jPanel8Layout.setHorizontalGroup(
            jPanel8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel8Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(HariPertama)
                .addContainerGap(130, Short.MAX_VALUE))
        );
        jPanel8Layout.setVerticalGroup(
            jPanel8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel8Layout.createSequentialGroup()
                .addContainerGap(20, Short.MAX_VALUE)
                .addComponent(HariPertama)
                .addGap(17, 17, 17))
        );

        jPanel3.add(jPanel8, new org.netbeans.lib.awtextra.AbsoluteConstraints(220, 110, 240, -1));

        jPanel9.setBackground(new java.awt.Color(229, 190, 181));

        TahunKabisat.setFont(new java.awt.Font("Fira Code", 0, 14)); // NOI18N
        TahunKabisat.setText("Tahun Kabisat");

        javax.swing.GroupLayout jPanel9Layout = new javax.swing.GroupLayout(jPanel9);
        jPanel9.setLayout(jPanel9Layout);
        jPanel9Layout.setHorizontalGroup(
            jPanel9Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel9Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(TahunKabisat)
                .addContainerGap(81, Short.MAX_VALUE))
        );
        jPanel9Layout.setVerticalGroup(
            jPanel9Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel9Layout.createSequentialGroup()
                .addContainerGap(20, Short.MAX_VALUE)
                .addComponent(TahunKabisat)
                .addGap(17, 17, 17))
        );

        jPanel3.add(jPanel9, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 170, 200, 55));

        jPanel10.setBackground(new java.awt.Color(229, 190, 181));

        HariTerakhir.setFont(new java.awt.Font("Fira Code", 0, 14)); // NOI18N
        HariTerakhir.setText("Hari Terakhir");

        javax.swing.GroupLayout jPanel10Layout = new javax.swing.GroupLayout(jPanel10);
        jPanel10.setLayout(jPanel10Layout);
        jPanel10Layout.setHorizontalGroup(
            jPanel10Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel10Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(HariTerakhir)
                .addContainerGap(121, Short.MAX_VALUE))
        );
        jPanel10Layout.setVerticalGroup(
            jPanel10Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel10Layout.createSequentialGroup()
                .addGap(18, 18, 18)
                .addComponent(HariTerakhir)
                .addContainerGap(19, Short.MAX_VALUE))
        );

        jPanel3.add(jPanel10, new org.netbeans.lib.awtextra.AbsoluteConstraints(220, 170, 240, -1));

        jPanel4.setBackground(new java.awt.Color(244, 233, 215));
        jPanel4.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        HitungSelisih.setBackground(new java.awt.Color(238, 238, 233));
        HitungSelisih.setFont(new java.awt.Font("Fira Code Medium", 0, 14)); // NOI18N
        HitungSelisih.setText("Hitung Selisih");
        HitungSelisih.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                HitungSelisihActionPerformed(evt);
            }
        });
        jPanel4.add(HitungSelisih, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 120, -1, 40));

        TampilanSelisih.setBackground(new java.awt.Color(255, 244, 234));
        TampilanSelisih.setFont(new java.awt.Font("Fira Code", 0, 14)); // NOI18N
        jPanel4.add(TampilanSelisih, new org.netbeans.lib.awtextra.AbsoluteConstraints(300, 150, 120, 50));

        hasilselisih.setBackground(new java.awt.Color(245, 236, 224));
        hasilselisih.setFont(new java.awt.Font("Fira Code Medium", 0, 14)); // NOI18N
        hasilselisih.setText("Hasil Selisih");
        jPanel4.add(hasilselisih, new org.netbeans.lib.awtextra.AbsoluteConstraints(300, 130, -1, -1));

        btnResetSelisih.setBackground(new java.awt.Color(238, 238, 233));
        btnResetSelisih.setFont(new java.awt.Font("Fira Code Medium", 0, 14)); // NOI18N
        btnResetSelisih.setText("Reset");
        btnResetSelisih.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnResetSelisihActionPerformed(evt);
            }
        });
        jPanel4.add(btnResetSelisih, new org.netbeans.lib.awtextra.AbsoluteConstraints(180, 120, -1, 40));

        haripertama.setFont(new java.awt.Font("Fira Code Medium", 0, 14)); // NOI18N
        haripertama.setText("Hari Pertama");
        jPanel4.add(haripertama, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 20, -1, -1));

        hariterakhir.setFont(new java.awt.Font("Fira Code Medium", 0, 14)); // NOI18N
        hariterakhir.setText("Hari Terakhir");
        jPanel4.add(hariterakhir, new org.netbeans.lib.awtextra.AbsoluteConstraints(260, 20, -1, -1));

        TampilHariPertama.setBackground(new java.awt.Color(229, 190, 181));
        TampilHariPertama.setFont(new java.awt.Font("Fira Code", 0, 14)); // NOI18N
        jPanel4.add(TampilHariPertama, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 50, 240, 50));

        TampilHariTerakhir.setBackground(new java.awt.Color(229, 190, 181));
        TampilHariTerakhir.setFont(new java.awt.Font("Fira Code", 0, 14)); // NOI18N
        jPanel4.add(TampilHariTerakhir, new org.netbeans.lib.awtextra.AbsoluteConstraints(260, 50, 230, 50));

        btnResetHari.setBackground(new java.awt.Color(238, 238, 233));
        btnResetHari.setFont(new java.awt.Font("Fira Code Medium", 0, 14)); // NOI18N
        btnResetHari.setText("Reset");
        btnResetHari.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnResetHariActionPerformed(evt);
            }
        });

        jLabel5.setFont(new java.awt.Font("Fira Code SemiBold", 1, 14)); // NOI18N
        jLabel5.setText("Selisih Hari");
        jLabel5.setToolTipText("");

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(43, 43, 43)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(jLabel5)
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addGroup(jPanel1Layout.createSequentialGroup()
                                        .addGap(67, 67, 67)
                                        .addComponent(HitungHari)
                                        .addGap(61, 61, 61)
                                        .addComponent(btnResetHari))
                                    .addGroup(jPanel1Layout.createSequentialGroup()
                                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                            .addComponent(jLabel2)
                                            .addComponent(jLabel3))
                                        .addGap(35, 35, 35)
                                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                            .addComponent(SpinnerTahun)
                                            .addComponent(ComboBoxBulan, 0, 230, Short.MAX_VALUE)))
                                    .addComponent(jPanel3, javax.swing.GroupLayout.PREFERRED_SIZE, 470, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addGap(18, 18, 18)
                                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                    .addComponent(jPanel4, javax.swing.GroupLayout.DEFAULT_SIZE, 505, Short.MAX_VALUE)
                                    .addComponent(jCalendar1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(377, 377, 377)
                        .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(30, Short.MAX_VALUE))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(69, 69, 69)
                .addComponent(jLabel5, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                    .addComponent(jLabel2)
                                    .addComponent(ComboBoxBulan, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addGap(49, 49, 49))
                            .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                .addComponent(SpinnerTahun, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(jLabel3)))
                        .addGap(43, 43, 43)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(HitungHari, javax.swing.GroupLayout.PREFERRED_SIZE, 33, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(btnResetHari, javax.swing.GroupLayout.PREFERRED_SIZE, 33, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addComponent(jCalendar1, javax.swing.GroupLayout.PREFERRED_SIZE, 178, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jPanel3, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 235, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jPanel4, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 235, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(50, 50, 50))
        );

        getContentPane().add(jPanel1);

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void HitungHariActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_HitungHariActionPerformed
    int bulan = ComboBoxBulan.getSelectedIndex() + 1;
    int tahun = (int) SpinnerTahun.getValue();

    PerhitunganHariHelper.HasilHari hasil = PerhitunganHariHelper.hitungJumlahHari(bulan, tahun);

    Bulan.setText("Bulan: " + hasil.namaBulan + " " + tahun);
    JumlahHari.setText("Jumlah Hari: " + hasil.jumlahHari);
    HariPertama.setText("Hari Pertama: " + hasil.hariPertama);
    HariTerakhir.setText("Hari Terakhir: " + hasil.hariTerakhir);
    TahunKabisat.setText("Tahun Kabisat: " + (hasil.kabisat ? "Ya" : "Tidak"));
    }//GEN-LAST:event_HitungHariActionPerformed

    private void HitungSelisihActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_HitungSelisihActionPerformed
    if (tanggalPertama == null || tanggalTerakhir == null) {
        JOptionPane.showMessageDialog(this, "Pilih dua tanggal terlebih dahulu di kalender!");
        return;
    }

    long selisih = PerhitunganHariHelper.hitungSelisihHari(tanggalPertama, tanggalTerakhir);

    java.text.SimpleDateFormat sdf = new java.text.SimpleDateFormat("EEEE, dd MMMM yyyy", new java.util.Locale("id", "ID"));

    String tAwal = sdf.format(tanggalPertama);
    String tAkhir = sdf.format(tanggalTerakhir);

    TampilHariPertama.setText(tAwal);
    TampilHariTerakhir.setText(tAkhir);
    TampilanSelisih.setText(selisih + " hari");
    
    }//GEN-LAST:event_HitungSelisihActionPerformed

    private void btnResetSelisihActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnResetSelisihActionPerformed
    TampilHariPertama.setText("");
    TampilHariTerakhir.setText("");
    TampilanSelisih.setText("");
    tanggalPertama = null;
    tanggalTerakhir = null;
    memilihPertama = true;
    }//GEN-LAST:event_btnResetSelisihActionPerformed

    private void btnResetHariActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnResetHariActionPerformed
    ComboBoxBulan.setSelectedIndex(0);
    SpinnerTahun.setValue(java.time.LocalDate.now().getYear());

    Bulan.setText("Bulan");
    JumlahHari.setText("Jumlah Hari");
    HariPertama.setText("Hari Pertama");
    HariTerakhir.setText("Hari Terakhir");
    TahunKabisat.setText("Tahun Kabisat");
    }//GEN-LAST:event_btnResetHariActionPerformed

    private void formWindowClosing(java.awt.event.WindowEvent evt) {//GEN-FIRST:event_formWindowClosing
        int konfirmasi = JOptionPane.showConfirmDialog(
        this,
        "Apakah Anda yakin ingin keluar dari aplikasi?",
        "Konfirmasi Keluar",
        JOptionPane.YES_NO_OPTION,
        JOptionPane.QUESTION_MESSAGE
    );

    if (konfirmasi == JOptionPane.YES_OPTION) {
        System.exit(0);
    } else {
        setDefaultCloseOperation(javax.swing.WindowConstants.DO_NOTHING_ON_CLOSE);
    }
    }//GEN-LAST:event_formWindowClosing

    public static void main(String args[]) {
        java.awt.EventQueue.invokeLater(() -> {
        new PerhitunganHari().setVisible(true);
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel Bulan;
    private javax.swing.JComboBox<String> ComboBoxBulan;
    private javax.swing.JLabel HariPertama;
    private javax.swing.JLabel HariTerakhir;
    private javax.swing.JButton HitungHari;
    private javax.swing.JButton HitungSelisih;
    private javax.swing.JLabel JumlahHari;
    private javax.swing.JSpinner SpinnerTahun;
    private javax.swing.JLabel TahunKabisat;
    private javax.swing.JTextField TampilHariPertama;
    private javax.swing.JTextField TampilHariTerakhir;
    private javax.swing.JTextField TampilanSelisih;
    private javax.swing.JButton btnResetHari;
    private javax.swing.JButton btnResetSelisih;
    private javax.swing.JLabel haripertama;
    private javax.swing.JLabel hariterakhir;
    private javax.swing.JLabel hasilselisih;
    private com.toedter.calendar.JCalendar jCalendar1;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel10;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPanel jPanel4;
    private javax.swing.JPanel jPanel6;
    private javax.swing.JPanel jPanel7;
    private javax.swing.JPanel jPanel8;
    private javax.swing.JPanel jPanel9;
    // End of variables declaration//GEN-END:variables
}