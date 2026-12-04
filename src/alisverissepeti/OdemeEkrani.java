package alisverissepeti;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */

/**
 *
 * @author CASPER
 */
public class OdemeEkrani extends javax.swing.JFrame {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(OdemeEkrani.class.getName());

    /**
     * Creates new form OdemeEKrani
     */
    public OdemeEkrani() {
        initComponents();
        jTextField2.addKeyListener(new java.awt.event.KeyAdapter() {
    @Override
    public void keyReleased(java.awt.event.KeyEvent e) {
        if (e.getKeyCode() == java.awt.event.KeyEvent.VK_BACK_SPACE) {
            return; // silerken karışmasın
        }
        String t = jTextField2.getText();
        if (t.length() == 2 && !t.contains("/")) {
            jTextField2.setText(t + "/");
        }
    }
});

        // Gizlenen kart alanları yerini korusun, düzen kaymasın
        ((javax.swing.GroupLayout) getContentPane().getLayout()).setHonorsVisibility(false);

        cmbYontem.setModel(new javax.swing.DefaultComboBoxModel<>(
                new String[]{"Kredi Kartı", "Havale/EFT", "Kapıda Ödeme"}));

        // Kart alanlarını temizle, ipucu ekle
        jTextField1.setText("");
        jPasswordField1.setEchoChar((char) 0);
        jTextField2.setText("");
        jPasswordField1.setText("");
        jPasswordField1.setColumns(10);
         ((javax.swing.text.AbstractDocument) jPasswordField1.getDocument()).setDocumentFilter(
                new javax.swing.text.DocumentFilter() {
            @Override
            public void replace(FilterBypass fb, int offset, int length, String text,
                    javax.swing.text.AttributeSet attrs) throws javax.swing.text.BadLocationException {
                String yeni = text == null ? "" : text;
                int yeniUzunluk = fb.getDocument().getLength() - length + yeni.length();
                if (yeni.matches("\\d*") && yeniUzunluk <= 3) {
                    super.replace(fb, offset, length, text, attrs);
                }
            }
        });
        jTextField1.setToolTipText("16 haneli kart numarası");
        jTextField2.setToolTipText("AA/YY şeklinde, örn. 08/28");
        jPasswordField1.setToolTipText("Kartın arkasındaki 3 haneli kod");

        lblToplam.setText(String.format("Toplam: %.2f TL", Veri.genelToplam()));

        // Ödeme yöntemine göre kart alanlarını göster/gizle
        cmbYontem.addActionListener(e -> kartAlanlariniGuncelle());
        kartAlanlariniGuncelle();

        btnGeri.addActionListener(e -> {
            new SepetEkrani().setVisible(true);
            dispose();
        });

        pack();
        setLocationRelativeTo(null);
    }

   // Sadece Kredi Kartı seçiliyken kart alanları görünür
private void kartAlanlariniGuncelle() {
    boolean kart = "Kredi Kartı".equals(cmbYontem.getSelectedItem());
    jLabel4.setVisible(kart);
    jTextField1.setVisible(kart);
    jLabel6.setVisible(kart);
    jTextField2.setVisible(kart);
    jLabel7.setVisible(kart);
    jPasswordField1.setVisible(kart);
}

    private void siparisiTamamla() {
        if (Veri.sepet.isEmpty()) {
            javax.swing.JOptionPane.showMessageDialog(this, "Sepetiniz boş.");
            return;
        }
        if (txtAd.getText().trim().isEmpty() || txtAdres.getText().trim().isEmpty()) {
            javax.swing.JOptionPane.showMessageDialog(this, "Lütfen ad ve adres alanlarını doldurun.");
            return;
        }

        String yontem = (String) cmbYontem.getSelectedItem();

        if ("Kredi Kartı".equals(yontem)) {
            String kartNo = jTextField1.getText().replace(" ", "");
            String skt = jTextField2.getText().trim();
            String cvv = new String(jPasswordField1.getPassword());

            if (!kartNo.matches("\\d{16}")) {
                javax.swing.JOptionPane.showMessageDialog(this, "Kart numarası 16 haneli olmalı.");
                return;
            }
            if (!skt.matches("(0[1-9]|1[0-2])/\\d{2}")) {
                javax.swing.JOptionPane.showMessageDialog(this, "Son kullanma tarihi AA/YY şeklinde olmalı. Örn: 08/28");
                return;
            }
            java.time.YearMonth sonTarih = java.time.YearMonth.of(
                    2000 + Integer.parseInt(skt.substring(3)),
                    Integer.parseInt(skt.substring(0, 2)));
            if (sonTarih.isBefore(java.time.YearMonth.now())) {
                javax.swing.JOptionPane.showMessageDialog(this, "Kartın son kullanma tarihi geçmiş.");
                return;
            }
            if (!cvv.matches("\\d{3}")) {
                javax.swing.JOptionPane.showMessageDialog(this, "CVV 3 haneli olmalı.");
                return;
            }
        }

        Veri.siparisler.add(new Veri.Siparis(
                txtAd.getText().trim(),
                txtAdres.getText().trim(),
                yontem,
                new java.util.ArrayList<>(Veri.sepet),
                Veri.genelToplam()));

        javax.swing.JOptionPane.showMessageDialog(this,
                "Siparişiniz alındı!\nTeşekkürler " + txtAd.getText().trim()
                + ".\nÖdeme yöntemi: " + yontem);
        Veri.sepet.clear();
        new UrunEkrani().setVisible(true);
        dispose();
    }
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        lblBaslik = new javax.swing.JLabel();
        jLabel1 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        lblYontem = new javax.swing.JLabel();
        lblToplam = new javax.swing.JLabel();
        cmbYontem = new javax.swing.JComboBox<>();
        btnTamamla = new javax.swing.JButton();
        btnGeri = new javax.swing.JButton();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        txtAd = new javax.swing.JTextField();
        txtAdres = new javax.swing.JTextField();
        jLabel4 = new javax.swing.JLabel();
        jTextField1 = new javax.swing.JTextField();
        jLabel6 = new javax.swing.JLabel();
        jTextField2 = new javax.swing.JTextField();
        jLabel7 = new javax.swing.JLabel();
        jPasswordField1 = new javax.swing.JPasswordField();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        lblBaslik.setText("Ödeme");

        jLabel1.setText("Ad Soyad:");

        jLabel5.setText("Adres:");

        lblYontem.setText("Ödeme Yöntemi:");

        lblToplam.setText("Toplam:          TL");

        cmbYontem.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Kredi Kartı", "Havale/EFT", "Kapıda Ödeme", " " }));

        btnTamamla.setText("Siparişi Tamamla");
        btnTamamla.addActionListener(this::btnTamamlaActionPerformed);

        btnGeri.setText("Sepete Dön");

        jLabel4.setText("Kart Numarası:");

        jLabel6.setText("Kart Son Kullanma:");

        jLabel7.setText("Kart CVV :");

        jPasswordField1.setText("jPasswordField1");

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(0, 29, Short.MAX_VALUE)
                .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 71, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(412, 412, 412))
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(143, 143, 143)
                        .addComponent(jLabel3, javax.swing.GroupLayout.PREFERRED_SIZE, 71, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(cmbYontem, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(32, 32, 32)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(lblBaslik, javax.swing.GroupLayout.PREFERRED_SIZE, 65, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(layout.createSequentialGroup()
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                    .addComponent(jLabel1, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.PREFERRED_SIZE, 98, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(jLabel5, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.PREFERRED_SIZE, 89, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(lblYontem, javax.swing.GroupLayout.Alignment.LEADING))
                                .addGap(55, 55, 55)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                    .addComponent(txtAdres, javax.swing.GroupLayout.DEFAULT_SIZE, 303, Short.MAX_VALUE)
                                    .addComponent(txtAd)))
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                    .addComponent(jLabel4, javax.swing.GroupLayout.PREFERRED_SIZE, 89, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(jLabel6, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                    .addComponent(jLabel7, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                    .addComponent(jTextField1, javax.swing.GroupLayout.DEFAULT_SIZE, 303, Short.MAX_VALUE)
                                    .addComponent(jTextField2)
                                    .addComponent(jPasswordField1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                            .addComponent(lblToplam, javax.swing.GroupLayout.PREFERRED_SIZE, 115, javax.swing.GroupLayout.PREFERRED_SIZE))))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addGroup(layout.createSequentialGroup()
                .addGap(67, 67, 67)
                .addComponent(btnTamamla)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(btnGeri, javax.swing.GroupLayout.PREFERRED_SIZE, 111, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(80, 80, 80))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addGroup(layout.createSequentialGroup()
                                .addGap(0, 0, Short.MAX_VALUE)
                                .addComponent(txtAdres, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(layout.createSequentialGroup()
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addGroup(layout.createSequentialGroup()
                                        .addGap(41, 41, 41)
                                        .addComponent(lblBaslik)
                                        .addGap(29, 29, 29)
                                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                            .addComponent(jLabel1)
                                            .addComponent(txtAd, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                                        .addGap(51, 51, 51))
                                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                                        .addGap(0, 159, Short.MAX_VALUE)
                                        .addComponent(jLabel5)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)))
                                .addComponent(jLabel2)))
                        .addGap(46, 46, 46)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel3)
                            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                .addComponent(lblYontem)
                                .addComponent(cmbYontem, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                        .addGap(25, 25, 25)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel4)
                            .addComponent(jTextField1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(23, 23, 23)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel6)
                            .addComponent(jTextField2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 35, Short.MAX_VALUE)
                        .addComponent(jLabel7))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(0, 0, Short.MAX_VALUE)
                        .addComponent(jPasswordField1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(18, 18, 18)
                .addComponent(lblToplam)
                .addGap(48, 48, 48)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnTamamla)
                    .addComponent(btnGeri))
                .addGap(70, 70, 70))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnTamamlaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnTamamlaActionPerformed
    siparisiTamamla();
    }//GEN-LAST:event_btnTamamlaActionPerformed

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ReflectiveOperationException | javax.swing.UnsupportedLookAndFeelException ex) {
            logger.log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(() -> new OdemeEkrani().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnGeri;
    private javax.swing.JButton btnTamamla;
    private javax.swing.JComboBox<String> cmbYontem;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JPasswordField jPasswordField1;
    private javax.swing.JTextField jTextField1;
    private javax.swing.JTextField jTextField2;
    private javax.swing.JLabel lblBaslik;
    private javax.swing.JLabel lblToplam;
    private javax.swing.JLabel lblYontem;
    private javax.swing.JTextField txtAd;
    private javax.swing.JTextField txtAdres;
    // End of variables declaration//GEN-END:variables
}
