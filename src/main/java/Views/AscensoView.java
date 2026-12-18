package Views;

import avance1.Torneo;

public class AscensoView extends javax.swing.JFrame {

    private Torneo torneo;
    private int siguienteFabrica;

    public AscensoView(Torneo torneo, int siguienteFabrica) {
        initComponents();
        this.torneo = torneo;
        this.siguienteFabrica = siguienteFabrica;
        mostrarProgreso();
        setLocationRelativeTo(null);
    }

    public void mostrarProgreso() {
        if (torneo.getRonda() == 0) {
            lblTitulo.setText("Inicias como Supervisor de produccion");
        } else if (torneo.getRonda() == 3) {
            lblTitulo.setText("GANASTE! Ahora eres Gerente General");
        } else {
            lblTitulo.setText("Ascendiste a " + torneo.puestoJugador() + "!");
        }
        txtLlave.setText(torneo.mostrar());

        if (siguienteFabrica == 4) {
            btnContinuar.setText("Salir del juego");
        } else {
            btnContinuar.setText("Ir a la fabrica " + siguienteFabrica);
        }
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        lblTitulo = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        txtLlave = new javax.swing.JTextArea();
        btnContinuar = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Ascensos en la empresa");

        lblTitulo.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        lblTitulo.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblTitulo.setText("Ascensos en la empresa");
        getContentPane().add(lblTitulo, java.awt.BorderLayout.PAGE_START);

        txtLlave.setEditable(false);
        txtLlave.setColumns(40);
        txtLlave.setFont(new java.awt.Font("Monospaced", 0, 14)); // NOI18N
        txtLlave.setRows(18);
        jScrollPane1.setViewportView(txtLlave);

        getContentPane().add(jScrollPane1, java.awt.BorderLayout.CENTER);

        btnContinuar.setText("Continuar");
        btnContinuar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnContinuarActionPerformed(evt);
            }
        });
        getContentPane().add(btnContinuar, java.awt.BorderLayout.PAGE_END);

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnContinuarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnContinuarActionPerformed
        if (siguienteFabrica == 1) {
            new FabricaView(torneo).setVisible(true);
        } else if (siguienteFabrica == 2) {
            new FabricaView2(torneo).setVisible(true);
        } else if (siguienteFabrica == 3) {
            new FabricaView3(torneo).setVisible(true);
        } else {
            System.exit(0);
        }
        this.dispose();
    }//GEN-LAST:event_btnContinuarActionPerformed

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnContinuar;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel lblTitulo;
    private javax.swing.JTextArea txtLlave;
    // End of variables declaration//GEN-END:variables
}
