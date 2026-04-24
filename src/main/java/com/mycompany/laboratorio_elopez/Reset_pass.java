package com.mycompany.laboratorio_elopez;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.PrintWriter;
import javax.swing.JOptionPane;
/**
 *
 * @author erick
 */

public class Reset_pass extends javax.swing.JFrame {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(Reset_pass.class.getName());
    private String user;
    private String rol;
    
    public Reset_pass() {
        
        initComponents();

        jTextField1.setText("");
        jPasswordField1.setText("");
        jPasswordField2.setText("");

        setLocationRelativeTo(null);
        
    }
    
    public Reset_pass(String usuario, String rol) {
        initComponents();

        this.user = usuario;
        this.rol = rol;

        jTextField1.setText(usuario);

        if (rol.equals("USER")) {
            jTextField1.setEditable(false);
        }

        jPasswordField1.setText("");
        jPasswordField2.setText("");

        setLocationRelativeTo(null);
    }
    
    private boolean validarPassword(String password) {

        if (password.length() < 13) return false;

        boolean mayuscula = password.matches(".*[A-Z].*");
        boolean simbolo = password.matches(".*[^a-zA-Z0-9].*");

        return mayuscula && simbolo;
    }
    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jButton5 = new javax.swing.JButton();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        jPasswordField2 = new javax.swing.JPasswordField();
        jPasswordField1 = new javax.swing.JPasswordField();
        jButton1 = new javax.swing.JButton();
        jTextField1 = new javax.swing.JTextField();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jButton5.setFont(new java.awt.Font("Source Code Pro Black", 0, 12)); // NOI18N
        jButton5.setText("CLOSE");
        jButton5.setActionCommand("CERRAR");
        jButton5.addActionListener(this::jButton5ActionPerformed);

        jLabel2.setFont(new java.awt.Font("Swis721 Blk BT", 1, 36)); // NOI18N
        jLabel2.setText("RESET PASSWORD");

        jLabel3.setText("USER: ");

        jLabel4.setText("PASSWORD: ");

        jLabel6.setText("CONFIRM PASSWORD:");

        jPasswordField1.addActionListener(this::jPasswordField1ActionPerformed);

        jButton1.setText("RESET");
        jButton1.addActionListener(this::jButton1ActionPerformed);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                        .addComponent(jButton5)
                        .addGap(21, 21, 21))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                        .addComponent(jLabel2)
                        .addGap(122, 122, 122))))
            .addGroup(layout.createSequentialGroup()
                .addGap(154, 154, 154)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(jLabel6)
                    .addComponent(jLabel4)
                    .addComponent(jLabel3))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jPasswordField1, javax.swing.GroupLayout.DEFAULT_SIZE, 130, Short.MAX_VALUE)
                    .addComponent(jPasswordField2)
                    .addComponent(jTextField1))
                .addGap(178, 178, 178))
            .addGroup(layout.createSequentialGroup()
                .addGap(256, 256, 256)
                .addComponent(jButton1)
                .addGap(0, 0, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(14, 14, 14)
                .addComponent(jButton5)
                .addGap(14, 14, 14)
                .addComponent(jLabel2)
                .addGap(41, 41, 41)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel3)
                    .addComponent(jTextField1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel4)
                    .addComponent(jPasswordField1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel6)
                    .addComponent(jPasswordField2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(67, 67, 67)
                .addComponent(jButton1)
                .addContainerGap(110, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void jPasswordField1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jPasswordField1ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jPasswordField1ActionPerformed

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
        
     String usuarioBuscar = jTextField1.getText().trim();
String pass1 = new String(jPasswordField1.getPassword()).trim();
String pass2 = new String(jPasswordField2.getPassword()).trim();

if (usuarioBuscar.isEmpty() || pass1.isEmpty() || pass2.isEmpty()) {
    JOptionPane.showMessageDialog(this, "Complete all fields");
    return;
}

if (!pass1.equals(pass2)) {
    JOptionPane.showMessageDialog(this, "The passwords do not match");
    return;
}


if (!validarPassword(pass1)) {
    JOptionPane.showMessageDialog(this,
        "The password must contain:\n" +
        "- Minimum 13 characters\n" +
        "- At least 1 capital letter\n" +
        "- At least 1 symbol");
    return;
}

String nuevoTexto = "";
boolean encontrado = false;

try {

    BufferedReader br = new BufferedReader(new FileReader("user.txt"));
    String linea;

    while ((linea = br.readLine()) != null) {

        String[] datos = linea.split(",");

        String user = datos[0];
        String rolArchivo = datos[2];

        if (user.equals(usuarioBuscar)) {
            linea = user + "," + pass1 + "," + rolArchivo;
            encontrado = true;
        }

        nuevoTexto += linea + "\n";
    }

    br.close();

    if (encontrado) {

        PrintWriter pw = new PrintWriter(new FileWriter("user.txt"));
        pw.print(nuevoTexto);
        pw.close();

        JOptionPane.showMessageDialog(this,
                "updated password");

        Main_menu men = new Main_menu();
        men.setVisible(true);
        this.dispose();

    } else {
        JOptionPane.showMessageDialog(this,
                "User dont found");
    }

} catch (Exception e) {
    JOptionPane.showMessageDialog(this,
            "EError updating file");

     }   
    }//GEN-LAST:event_jButton1ActionPerformed

    private void jButton5ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton5ActionPerformed
        
        Login log = new Login();
        log.setVisible(true);
        this.dispose();
        
    }//GEN-LAST:event_jButton5ActionPerformed

    public static void main(String args[]) {
        
        java.awt.EventQueue.invokeLater(() -> new Reset_pass("admin", "ADMIN").setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton jButton1;
    private javax.swing.JButton jButton5;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JPasswordField jPasswordField1;
    private javax.swing.JPasswordField jPasswordField2;
    private javax.swing.JTextField jTextField1;
    // End of variables declaration//GEN-END:variables
}
