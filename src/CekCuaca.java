
import org.json.*;
import java.net.*;
import java.io.*;
import java.util.*;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.io.File;
import java.io.IOException;
import java.awt.Image;
import javax.swing.ImageIcon;


public class CekCuaca extends javax.swing.JFrame {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(CekCuaca.class.getName());
    private static final String API_KEY = "861ca25377737b54ec1c5f2e21ebf1ad";
    private static final String FAVORITES_FILE = "favorites.txt";
    private DefaultTableModel modelRiwayat;

    
    public CekCuaca() {
        initComponents();
        modelRiwayat = new DefaultTableModel(new String[]{"Waktu", "Kota", "Suhu (°C)", "Deskripsi"}, 0);
    tblRiwayat.setModel(modelRiwayat);
    muatFavorit();
    }

   private void setIkonCuaca(String kondisi) {
    String file = "default.png";
    String key = kondisi.toLowerCase();

    if (key.contains("clear")) file = "clear.png";
    else if (key.contains("cloud")) file = "clouds.png";
    else if (key.contains("rain")) file = "rain.png";
    else if (key.contains("snow")) file = "snow.png";
    else if (key.contains("thunder")) file = "thunder.png";
    else if (key.contains("mist") || key.contains("fog")) file = "mist.png";

    java.net.URL imgURL = getClass().getResource("/Icon/" + file);
    if (imgURL != null) {
        ImageIcon icon = new ImageIcon(new ImageIcon(imgURL).getImage()
                .getScaledInstance(100, 100, Image.SCALE_SMOOTH));
        lblIcon.setIcon(icon);
    } else {
        lblIcon.setText("Icon tidak ditemukan");
        lblIcon.setIcon(null);
    }
}

   private void muatFavorit() {
    File file = new File(FAVORITES_FILE);
    if (!file.exists()) return;
    try {
        for (String line : java.nio.file.Files.readAllLines(file.toPath())) {
            cbFavorit.addItem(line.trim());
        }
    } catch (IOException e) {
        e.printStackTrace();
    }
}

    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        lblKota = new javax.swing.JLabel();
        tfKota = new javax.swing.JTextField();
        btnCek = new javax.swing.JButton();
        lblNamaKota = new javax.swing.JLabel();
        lblSuhu = new javax.swing.JLabel();
        lblDeskripsi = new javax.swing.JLabel();
        lblIcon = new javax.swing.JLabel();
        lblFavorit = new javax.swing.JLabel();
        cbFavorit = new javax.swing.JComboBox<>();
        btnSimpan = new javax.swing.JButton();
        jScrollPane2 = new javax.swing.JScrollPane();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblRiwayat = new javax.swing.JTable();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jPanel1.setBackground(new java.awt.Color(204, 255, 255));

        jLabel1.setText("Aplikasi Cek Cuaca Sederhana");

        lblKota.setText("KOTA                  :");

        btnCek.setText("Cek Cuaca");
        btnCek.addActionListener(this::btnCekActionPerformed);

        lblFavorit.setText("Favorit               :");

        btnSimpan.setText("Simpan Favorit");
        btnSimpan.addActionListener(this::btnSimpanActionPerformed);

        tblRiwayat.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null},
                {null},
                {null},
                {null}
            },
            new String [] {
                "menampilkan riwayat cuaca"
            }
        ));
        jScrollPane1.setViewportView(tblRiwayat);

        jScrollPane2.setViewportView(jScrollPane1);

        jLabel2.setText("Nama Kota          :");

        jLabel3.setText("Suhu                    :");

        jLabel4.setText("Deskripsi Cuaca  :");

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(34, 34, 34)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 0, Short.MAX_VALUE)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(9, 9, 9)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addGap(1, 1, 1)
                                .addComponent(lblKota)
                                .addGap(20, 20, 20)
                                .addComponent(tfKota)
                                .addGap(58, 58, 58))
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addGroup(jPanel1Layout.createSequentialGroup()
                                        .addGap(7, 7, 7)
                                        .addComponent(lblFavorit)
                                        .addGap(18, 18, 18)
                                        .addComponent(cbFavorit, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                                    .addGroup(jPanel1Layout.createSequentialGroup()
                                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                            .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                                .addComponent(lblIcon)
                                                .addComponent(lblDeskripsi)
                                                .addGroup(jPanel1Layout.createSequentialGroup()
                                                    .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 94, javax.swing.GroupLayout.PREFERRED_SIZE)
                                                    .addGap(18, 18, 18)
                                                    .addComponent(lblNamaKota)))
                                            .addGroup(jPanel1Layout.createSequentialGroup()
                                                .addComponent(jLabel4, javax.swing.GroupLayout.PREFERRED_SIZE, 94, javax.swing.GroupLayout.PREFERRED_SIZE)
                                                .addGap(19, 19, 19)
                                                .addComponent(lblSuhu)))
                                        .addGap(106, 106, 106)
                                        .addComponent(jLabel3)))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 9, Short.MAX_VALUE)))
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(btnSimpan)
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addGap(14, 14, 14)
                                .addComponent(btnCek)))
                        .addGap(55, 55, 55)))
                .addGap(27, 27, 27))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jLabel1)
                .addGap(172, 172, 172))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel1)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(37, 37, 37)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(lblKota)
                            .addComponent(tfKota, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(btnCek))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 36, Short.MAX_VALUE)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(lblNamaKota)
                            .addComponent(jLabel2)
                            .addComponent(jLabel3))
                        .addGap(18, 18, 18)
                        .addComponent(lblSuhu, javax.swing.GroupLayout.PREFERRED_SIZE, 16, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(jLabel4)))
                .addGap(18, 18, 18)
                .addComponent(lblDeskripsi)
                .addGap(61, 61, 61)
                .addComponent(lblIcon)
                .addGap(47, 47, 47)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblFavorit)
                    .addComponent(cbFavorit, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnSimpan))
                .addGap(33, 33, 33)
                .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 206, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(112, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnCekActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCekActionPerformed
        String kota = tfKota.getText().trim();
        if (kota.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Masukkan nama kota terlebih dahulu!");
            return;
        }

        try {
            String url = "https://api.openweathermap.org/data/2.5/weather?q="
        + URLEncoder.encode(kota, "UTF-8")
        + "&appid=" + API_KEY
        + "&units=metric"
        + "&lang=id";
            HttpURLConnection conn = (HttpURLConnection) new URL(url).openConnection();
            conn.setRequestMethod("GET");

            int responseCode = conn.getResponseCode();

            if (responseCode != 200) {
                BufferedReader errorReader = new BufferedReader(
                        new InputStreamReader(conn.getErrorStream()));
                StringBuilder error = new StringBuilder();
                String line;
                while ((line = errorReader.readLine()) != null) {
                    error.append(line);
                }
                errorReader.close();

                JOptionPane.showMessageDialog(this, "Error API:\n" + error.toString());
                return;
            }

            BufferedReader reader = new BufferedReader(new InputStreamReader(conn.getInputStream()));
            StringBuilder result = new StringBuilder();
            String line;
            while ((line = reader.readLine()) != null) result.append(line);
            reader.close();

            JSONObject json = new JSONObject(result.toString());
            JSONObject main = json.getJSONObject("main");
            JSONArray weather = json.getJSONArray("weather");

            double tempC = main.getDouble("temp");
            String kondisi = weather.getJSONObject(0).getString("main");
            String deskripsi = weather.getJSONObject(0).getString("description");

            lblNamaKota.setText(json.getString("name"));
            lblSuhu.setText(String.format("%.1f °C", tempC));
            lblDeskripsi.setText(kondisi + " - " + deskripsi);

            setIkonCuaca(kondisi);

            // Tambahkan ke tabel riwayat
            modelRiwayat.addRow(new Object[]{new Date().toString(), kota, String.format("%.1f", tempC), deskripsi});

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Gagal mengambil data cuaca!");
            e.printStackTrace();
        }
    }//GEN-LAST:event_btnCekActionPerformed

    private void btnSimpanActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSimpanActionPerformed
        String kota = tfKota.getText().trim();
        if (kota.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Masukkan nama kota dulu!");
            return;
        }
        try {
            Set<String> favorit = new LinkedHashSet<>();
            File file = new File(FAVORITES_FILE);
            if (file.exists()) {
                favorit.addAll(java.nio.file.Files.readAllLines(file.toPath()));
            }
            if (favorit.add(kota)) {
                java.nio.file.Files.write(file.toPath(), favorit);
                cbFavorit.addItem(kota);
                JOptionPane.showMessageDialog(this, "Kota disimpan ke favorit!");
            } else {
                JOptionPane.showMessageDialog(this, "Kota sudah ada di favorit!");
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }//GEN-LAST:event_btnSimpanActionPerformed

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
        java.awt.EventQueue.invokeLater(() -> new CekCuaca().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnCek;
    private javax.swing.JButton btnSimpan;
    private javax.swing.JComboBox<String> cbFavorit;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JLabel lblDeskripsi;
    private javax.swing.JLabel lblFavorit;
    private javax.swing.JLabel lblIcon;
    private javax.swing.JLabel lblKota;
    private javax.swing.JLabel lblNamaKota;
    private javax.swing.JLabel lblSuhu;
    private javax.swing.JTable tblRiwayat;
    private javax.swing.JTextField tfKota;
    // End of variables declaration//GEN-END:variables
}
