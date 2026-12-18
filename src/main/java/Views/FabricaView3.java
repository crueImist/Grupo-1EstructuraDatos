/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package Views;

import avance1.Cinta;
import avance1.Fabrica;
import avance1.LineaProduccion;
import avance1.ColaMaterial;
import avance1.ColaOrden;
import avance1.GeneracionOrdenes;
import avance1.Material;
import avance1.Orden;
import avance1.Torneo;
import javax.swing.table.DefaultTableModel;

/**
 *
 * @author Manny
 */
public class FabricaView3 extends javax.swing.JFrame {
    
    DefaultTableModel modelo;
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(FabricaView3.class.getName());
    private javax.swing.JPanel panelSeleccionado = null;
    private javax.swing.JLabel materialseleccionado = null;
    private javax.swing.JLabel  precioSeleccionado = null;
    Cinta cinta = new Cinta();
    GeneracionOrdenes generacion = new GeneracionOrdenes();
    ColaMaterial cola = cinta.materiaAleatorio(10,3);
    ColaOrden orden;
    
    // Seccion de construccion: meta de dinero de la fabrica 3
    Fabrica fabrica = new Fabrica(275000, 0);
    // Texto que se muestra dentro de cada linea de produccion
    javax.swing.JTextArea txtLinea1 = new javax.swing.JTextArea();
    javax.swing.JTextArea txtLinea2 = new javax.swing.JTextArea();
    javax.swing.JTextArea txtLinea3 = new javax.swing.JTextArea();
    int perdidas = 0;
    
    Torneo torneo;

    /**
     * Creates new form FabricaView
     */
    public FabricaView3(Torneo torneo) {

    this.torneo = torneo;

    if (torneo.esDificil()) {
        orden = generacion.ordenAleatorio(19, 3);
    } else {
        orden = generacion.ordenAleatorio(21, 3);
    }

    initComponents();
    setLocationRelativeTo(null);

    modelo = (DefaultTableModel) jTableOrdenes3.getModel();

    cintaView();

    prepararLinea(jPanel2, txtLinea1);
    prepararLinea(jPanel3, txtLinea2);
    prepararLinea(jPanel4, txtLinea3);

    mostrarOrdenes();
    mostrarLineas();
}
    public void cintaView(){
        // Panel de perdidas
        jLabelPerdidas.setText("" + perdidas);
        
        Material material1 = cola.desencolar();
        Material material2 = cola.desencolar();
        Material material3 = cola.desencolar();
        Material material4 = cola.desencolar();
        Material material5 = cola.desencolar();
        // MATERIAL CAMPO 1
        Material1Lb.setText(material1.getNombre());
        jlbelCosto1.setText("" + material1.getValor());
        // MATERIAL CAMPO 2
        Material2Lb.setText(material2.getNombre());
        jlbelCosto2.setText("" + material2.getValor());
        // MATERIAL CAMPO 3
        Material3Lb.setText(material3.getNombre());
        jlbelCosto3.setText("" + material3.getValor());
        
        Material4Lb.setText(material4.getNombre());
        jlbelCosto4.setText("" + material4.getValor());
        
        Material5Lb.setText(material5.getNombre());
        jlbelCosto5.setText("" + material5.getValor());
               
    }
    
    public void mostrarOrdenes(){
        modelo.setRowCount(0);
        if (orden.esVacia()) {
            return;
        }
        Orden actual = orden.getFrente();
        
        while (actual != null)  {            
            if (!actual.getEstado().equals("Completada")) {
                modelo.addRow(new Object[]{actual.getNumero(),
                    actual.getNombre(), actual.getEstado(),
                    "$" + actual.getGanancia()});
            }
            
            actual = actual.getSiguiente();
        }
        
    }

    //Seccion de construccion
    
    // Pone un area de texto dentro del panel rojo de la linea
    public void prepararLinea(javax.swing.JPanel panel, javax.swing.JTextArea texto) {
        panel.setPreferredSize(panel.getPreferredSize());
        panel.setLayout(new java.awt.BorderLayout());
        texto.setEditable(false);
        texto.setLineWrap(true);
        texto.setWrapStyleWord(true);
        texto.setForeground(java.awt.Color.WHITE);
        panel.add(texto);
    }
    
    // Muestra el estado de las 3 lineas, las perdidas y el dinero
    public void mostrarLineas() {
        mostrarLinea(txtLinea1, fabrica.getLinea(1));
        mostrarLinea(txtLinea2, fabrica.getLinea(2));
        mostrarLinea(txtLinea3, fabrica.getLinea(3));
        
        jLabelPerdidas.setText("$" + fabrica.getPerdidas());
        
        String titulo = "Fabrica 3   |   Dinero: $" + fabrica.getDinero() + " / $" + fabrica.getMetaDinero();
        if (fabrica.metaCumplida()) {
            titulo = titulo + "   |   META CUMPLIDA!";
        }
        javax.swing.border.TitledBorder borde = (javax.swing.border.TitledBorder) jPanel1.getBorder();
        borde.setTitle(titulo);
        jPanel1.repaint();
    }
    
    public void mostrarLinea(javax.swing.JTextArea texto, LineaProduccion linea) {
        texto.setText(linea.mostrar());
        if (linea.estaLibre()) {
            texto.setBackground(new java.awt.Color(255, 0, 51)); // rojo: libre
        } else {
            texto.setBackground(new java.awt.Color(204, 102, 0)); // naranja: construyendo
        }
    }
    
    // Orden seleccionada en la tabla (o null si no hay)
    public Orden ordenSeleccionada() {
        int fila = jTableOrdenes3.getSelectedRow();
        if (fila == -1) {
            return null;
        }
        String numero = "" + modelo.getValueAt(fila, 0);
        return orden.buscar(numero);
    }
    
    // Boton Asignar de una linea:
    // si la linea esta libre se le asigna la orden seleccionada,
    // si esta construyendo se le coloca el material seleccionado de la cinta
    public void asignarLinea(int numeroLinea) {
        if (fabrica.getLinea(numeroLinea).estaLibre()) {
            fabrica.asignarOrden(ordenSeleccionada(), numeroLinea);
        } else if (materialseleccionado == null) {
            fabrica.getLinea(numeroLinea).setMensaje("Seleccione un material");
        } else if (fabrica.colocarMaterial(materialseleccionado.getText(), numeroLinea)) {
            reponerMaterial();
        }
        mostrarOrdenes();
        mostrarLineas();
        
        // Si se cumplio la meta de dinero se pasa a la siguiente fabrica
        if (fabrica.metaCumplida()) {
            pasarSiguienteFabrica();
        }else if (orden.todasCompletadas()) {
            pantallaPerder();
        }
    }
    
    public void pantallaPerder(){
        Perder pantallaPerder = new Perder();
        pantallaPerder.setVisible(true);
        this.dispose();
    }
    
    // Ultima fabrica: el jugador gana el juego
    public void pasarSiguienteFabrica() {
        javax.swing.border.TitledBorder borde = (javax.swing.border.TitledBorder) jPanel1.getBorder();
        borde.setTitle("GANASTE! Cumpliste las 3 fabricas y eres Gerente General   |   Dinero: $" + fabrica.getDinero());
        jPanel1.repaint();
        // Se desactivan los botones porque el juego termino
        btnAsignar1.setEnabled(false);
        btnAsignar2.setEnabled(false);
        btnAsignar3.setEnabled(false);
        jButton1.setEnabled(false);
        Buttonbasurero.setEnabled(false);
        
        torneo.avanzarRonda();
        AscensoView ascenso = new AscensoView(torneo, 4);
        ascenso.setVisible(true);
    }
    
    // Saca el siguiente material de la cola; si se acabo genera mas
    public Material siguienteMaterial() {
        if (cola.esVacia()) {
            cola = cinta.materiaAleatorio(10,3);
        }
        return cola.desencolar();
    }
    
    // Llena el espacio seleccionado de la cinta con un material nuevo
    public void reponerMaterial() {
        Material nuevo = siguienteMaterial();
        materialseleccionado.setText(nuevo.getNombre());
        precioSeleccionado.setText("" + nuevo.getValor());
        panelSeleccionado.setBackground(java.awt.Color.WHITE);
        panelSeleccionado = null;
        materialseleccionado = null;
        precioSeleccionado = null;
    }

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jTextField1 = new javax.swing.JTextField();
        jTextField5 = new javax.swing.JTextField();
        jPanel1 = new javax.swing.JPanel();
        jPanel2 = new javax.swing.JPanel();
        jPanel3 = new javax.swing.JPanel();
        jPanel4 = new javax.swing.JPanel();
        jPanel5 = new javax.swing.JPanel();
        jTextField6 = new javax.swing.JTextField();
        jpanelMaterial1 = new javax.swing.JPanel();
        Material1Lb = new javax.swing.JLabel();
        jlbelCosto1 = new javax.swing.JLabel();
        jpanelMaterial3 = new javax.swing.JPanel();
        Material3Lb = new javax.swing.JLabel();
        jlbelCosto3 = new javax.swing.JLabel();
        jpanelMaterial2 = new javax.swing.JPanel();
        Material2Lb = new javax.swing.JLabel();
        jlbelCosto2 = new javax.swing.JLabel();
        Buttonbasurero = new javax.swing.JButton();
        jpanelMaterial4 = new javax.swing.JPanel();
        Material4Lb = new javax.swing.JLabel();
        jlbelCosto4 = new javax.swing.JLabel();
        jpanelMaterial5 = new javax.swing.JPanel();
        Material5Lb = new javax.swing.JLabel();
        jlbelCosto5 = new javax.swing.JLabel();
        jTextField2 = new javax.swing.JTextField();
        jTextField3 = new javax.swing.JTextField();
        jTextField4 = new javax.swing.JTextField();
        jTextField7 = new javax.swing.JTextField();
        jScrollPane1 = new javax.swing.JScrollPane();
        jTableOrdenes3 = new javax.swing.JTable();
        jButton1 = new javax.swing.JButton();
        jPanelPerdidas = new javax.swing.JPanel();
        jLabelPerdidas = new javax.swing.JLabel();
        btnAsignar3 = new javax.swing.JButton();
        btnAsignar2 = new javax.swing.JButton();
        btnAsignar1 = new javax.swing.JButton();
        jLabel1 = new javax.swing.JLabel();

        jTextField1.setText("jTextField1");

        jTextField5.setBackground(new java.awt.Color(0, 51, 153));
        jTextField5.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jTextField5.setForeground(new java.awt.Color(255, 255, 255));
        jTextField5.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        jTextField5.setText("jTextField2");

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jPanel1.setBackground(new java.awt.Color(51, 51, 51));
        jPanel1.setBorder(javax.swing.BorderFactory.createTitledBorder(new javax.swing.border.LineBorder(new java.awt.Color(0, 51, 153), 3, true), "Fabrica 1", javax.swing.border.TitledBorder.CENTER, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Segoe UI", 1, 18), new java.awt.Color(255, 255, 255))); // NOI18N

        jPanel2.setBackground(new java.awt.Color(255, 0, 51));
        jPanel2.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(255, 255, 0), 2, true));

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 193, Short.MAX_VALUE)
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 200, Short.MAX_VALUE)
        );

        jPanel3.setBackground(new java.awt.Color(255, 0, 51));
        jPanel3.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(255, 255, 0), 2, true));

        javax.swing.GroupLayout jPanel3Layout = new javax.swing.GroupLayout(jPanel3);
        jPanel3.setLayout(jPanel3Layout);
        jPanel3Layout.setHorizontalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 193, Short.MAX_VALUE)
        );
        jPanel3Layout.setVerticalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 200, Short.MAX_VALUE)
        );

        jPanel4.setBackground(new java.awt.Color(255, 0, 51));
        jPanel4.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(255, 255, 0), 2, true));

        javax.swing.GroupLayout jPanel4Layout = new javax.swing.GroupLayout(jPanel4);
        jPanel4.setLayout(jPanel4Layout);
        jPanel4Layout.setHorizontalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 193, Short.MAX_VALUE)
        );
        jPanel4Layout.setVerticalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 200, Short.MAX_VALUE)
        );

        jPanel5.setBackground(new java.awt.Color(0, 102, 102));

        jTextField6.setBackground(new java.awt.Color(0, 51, 153));
        jTextField6.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jTextField6.setForeground(new java.awt.Color(255, 255, 255));
        jTextField6.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        jTextField6.setText("Cinta de materiales ");
        jTextField6.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jTextField6ActionPerformed(evt);
            }
        });

        jpanelMaterial1.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mousePressed(java.awt.event.MouseEvent evt) {
                jpanelMaterial1MousePressed(evt);
            }
        });

        Material1Lb.setFont(new java.awt.Font("Arial Rounded MT Bold", 1, 12)); // NOI18N
        Material1Lb.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        Material1Lb.setText("jLabel1");

        jlbelCosto1.setFont(new java.awt.Font("Arial Rounded MT Bold", 1, 12)); // NOI18N
        jlbelCosto1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jlbelCosto1.setText("jLabel1");

        javax.swing.GroupLayout jpanelMaterial1Layout = new javax.swing.GroupLayout(jpanelMaterial1);
        jpanelMaterial1.setLayout(jpanelMaterial1Layout);
        jpanelMaterial1Layout.setHorizontalGroup(
            jpanelMaterial1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jpanelMaterial1Layout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addComponent(jlbelCosto1, javax.swing.GroupLayout.PREFERRED_SIZE, 128, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(20, Short.MAX_VALUE))
            .addComponent(Material1Lb, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        jpanelMaterial1Layout.setVerticalGroup(
            jpanelMaterial1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jpanelMaterial1Layout.createSequentialGroup()
                .addGap(21, 21, 21)
                .addComponent(Material1Lb, javax.swing.GroupLayout.PREFERRED_SIZE, 59, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jlbelCosto1)
                .addContainerGap(34, Short.MAX_VALUE))
        );

        jpanelMaterial3.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mousePressed(java.awt.event.MouseEvent evt) {
                jpanelMaterial3MousePressed(evt);
            }
        });

        Material3Lb.setFont(new java.awt.Font("Arial Rounded MT Bold", 1, 12)); // NOI18N
        Material3Lb.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        Material3Lb.setText("jLabel1");

        jlbelCosto3.setFont(new java.awt.Font("Arial Rounded MT Bold", 1, 12)); // NOI18N
        jlbelCosto3.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jlbelCosto3.setText("jLabel1");

        javax.swing.GroupLayout jpanelMaterial3Layout = new javax.swing.GroupLayout(jpanelMaterial3);
        jpanelMaterial3.setLayout(jpanelMaterial3Layout);
        jpanelMaterial3Layout.setHorizontalGroup(
            jpanelMaterial3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(Material3Lb, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jpanelMaterial3Layout.createSequentialGroup()
                .addContainerGap(32, Short.MAX_VALUE)
                .addComponent(jlbelCosto3, javax.swing.GroupLayout.PREFERRED_SIZE, 108, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(28, 28, 28))
        );
        jpanelMaterial3Layout.setVerticalGroup(
            jpanelMaterial3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jpanelMaterial3Layout.createSequentialGroup()
                .addGap(23, 23, 23)
                .addComponent(Material3Lb, javax.swing.GroupLayout.PREFERRED_SIZE, 42, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jlbelCosto3, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(36, Short.MAX_VALUE))
        );

        jpanelMaterial2.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mousePressed(java.awt.event.MouseEvent evt) {
                jpanelMaterial2MousePressed(evt);
            }
        });

        Material2Lb.setFont(new java.awt.Font("Arial Rounded MT Bold", 1, 12)); // NOI18N
        Material2Lb.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        Material2Lb.setText("jLabel1");

        jlbelCosto2.setFont(new java.awt.Font("Arial Rounded MT Bold", 1, 12)); // NOI18N
        jlbelCosto2.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jlbelCosto2.setText("jLabel1");

        javax.swing.GroupLayout jpanelMaterial2Layout = new javax.swing.GroupLayout(jpanelMaterial2);
        jpanelMaterial2.setLayout(jpanelMaterial2Layout);
        jpanelMaterial2Layout.setHorizontalGroup(
            jpanelMaterial2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(Material2Lb, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jpanelMaterial2Layout.createSequentialGroup()
                .addContainerGap(33, Short.MAX_VALUE)
                .addComponent(jlbelCosto2, javax.swing.GroupLayout.PREFERRED_SIZE, 108, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(27, 27, 27))
        );
        jpanelMaterial2Layout.setVerticalGroup(
            jpanelMaterial2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jpanelMaterial2Layout.createSequentialGroup()
                .addGap(22, 22, 22)
                .addComponent(Material2Lb, javax.swing.GroupLayout.PREFERRED_SIZE, 42, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(jlbelCosto2)
                .addContainerGap(38, Short.MAX_VALUE))
        );

        Buttonbasurero.setBackground(new java.awt.Color(255, 153, 51));
        Buttonbasurero.setFont(new java.awt.Font("Arial Rounded MT Bold", 1, 14)); // NOI18N
        Buttonbasurero.setForeground(new java.awt.Color(51, 51, 255));
        Buttonbasurero.setText("Botar");
        Buttonbasurero.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                ButtonbasureroActionPerformed(evt);
            }
        });

        jpanelMaterial4.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mousePressed(java.awt.event.MouseEvent evt) {
                jpanelMaterial4MousePressed(evt);
            }
        });

        Material4Lb.setFont(new java.awt.Font("Arial Rounded MT Bold", 1, 12)); // NOI18N
        Material4Lb.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        Material4Lb.setText("jLabel1");

        jlbelCosto4.setFont(new java.awt.Font("Arial Rounded MT Bold", 1, 12)); // NOI18N
        jlbelCosto4.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jlbelCosto4.setText("jLabel1");

        javax.swing.GroupLayout jpanelMaterial4Layout = new javax.swing.GroupLayout(jpanelMaterial4);
        jpanelMaterial4.setLayout(jpanelMaterial4Layout);
        jpanelMaterial4Layout.setHorizontalGroup(
            jpanelMaterial4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(Material4Lb, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jpanelMaterial4Layout.createSequentialGroup()
                .addContainerGap(34, Short.MAX_VALUE)
                .addComponent(jlbelCosto4, javax.swing.GroupLayout.PREFERRED_SIZE, 108, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(26, 26, 26))
        );
        jpanelMaterial4Layout.setVerticalGroup(
            jpanelMaterial4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jpanelMaterial4Layout.createSequentialGroup()
                .addGap(23, 23, 23)
                .addComponent(Material4Lb, javax.swing.GroupLayout.PREFERRED_SIZE, 42, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jlbelCosto4, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(36, Short.MAX_VALUE))
        );

        jpanelMaterial5.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mousePressed(java.awt.event.MouseEvent evt) {
                jpanelMaterial5MousePressed(evt);
            }
        });

        Material5Lb.setFont(new java.awt.Font("Arial Rounded MT Bold", 1, 12)); // NOI18N
        Material5Lb.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        Material5Lb.setText("jLabel1");

        jlbelCosto5.setFont(new java.awt.Font("Arial Rounded MT Bold", 1, 12)); // NOI18N
        jlbelCosto5.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jlbelCosto5.setText("jLabel1");

        javax.swing.GroupLayout jpanelMaterial5Layout = new javax.swing.GroupLayout(jpanelMaterial5);
        jpanelMaterial5.setLayout(jpanelMaterial5Layout);
        jpanelMaterial5Layout.setHorizontalGroup(
            jpanelMaterial5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(Material5Lb, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jpanelMaterial5Layout.createSequentialGroup()
                .addContainerGap(35, Short.MAX_VALUE)
                .addComponent(jlbelCosto5, javax.swing.GroupLayout.PREFERRED_SIZE, 108, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(25, 25, 25))
        );
        jpanelMaterial5Layout.setVerticalGroup(
            jpanelMaterial5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jpanelMaterial5Layout.createSequentialGroup()
                .addContainerGap(31, Short.MAX_VALUE)
                .addComponent(Material5Lb, javax.swing.GroupLayout.PREFERRED_SIZE, 42, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jlbelCosto5, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(28, 28, 28))
        );

        javax.swing.GroupLayout jPanel5Layout = new javax.swing.GroupLayout(jPanel5);
        jPanel5.setLayout(jPanel5Layout);
        jPanel5Layout.setHorizontalGroup(
            jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel5Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jTextField6, javax.swing.GroupLayout.PREFERRED_SIZE, 162, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(103, 1003, Short.MAX_VALUE))
            .addGroup(jPanel5Layout.createSequentialGroup()
                .addGap(15, 15, 15)
                .addComponent(jpanelMaterial1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(jpanelMaterial2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(jpanelMaterial3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(jpanelMaterial4, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(jpanelMaterial5, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(Buttonbasurero, javax.swing.GroupLayout.PREFERRED_SIZE, 131, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(47, 47, 47))
        );

        jPanel5Layout.linkSize(javax.swing.SwingConstants.HORIZONTAL, new java.awt.Component[] {jpanelMaterial1, jpanelMaterial2, jpanelMaterial3});

        jPanel5Layout.setVerticalGroup(
            jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel5Layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jTextField6, javax.swing.GroupLayout.PREFERRED_SIZE, 49, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(jpanelMaterial1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jpanelMaterial2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jpanelMaterial4, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jpanelMaterial3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jpanelMaterial5, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(Buttonbasurero, javax.swing.GroupLayout.PREFERRED_SIZE, 135, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(79, 79, 79))
        );

        jPanel5Layout.linkSize(javax.swing.SwingConstants.VERTICAL, new java.awt.Component[] {jpanelMaterial1, jpanelMaterial2, jpanelMaterial3, jpanelMaterial4, jpanelMaterial5});

        jTextField2.setBackground(new java.awt.Color(0, 51, 153));
        jTextField2.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jTextField2.setForeground(new java.awt.Color(255, 255, 255));
        jTextField2.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        jTextField2.setText("Linea 1");

        jTextField3.setBackground(new java.awt.Color(0, 51, 153));
        jTextField3.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jTextField3.setForeground(new java.awt.Color(255, 255, 255));
        jTextField3.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        jTextField3.setText("Linea 2");
        jTextField3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jTextField3ActionPerformed(evt);
            }
        });

        jTextField4.setBackground(new java.awt.Color(0, 51, 153));
        jTextField4.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jTextField4.setForeground(new java.awt.Color(255, 255, 255));
        jTextField4.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        jTextField4.setText("Linea 3");
        jTextField4.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jTextField4ActionPerformed(evt);
            }
        });

        jTextField7.setBackground(new java.awt.Color(0, 51, 153));
        jTextField7.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jTextField7.setForeground(new java.awt.Color(255, 255, 255));
        jTextField7.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        jTextField7.setText("Ordenes de construccion");

        jTableOrdenes3.setBackground(new java.awt.Color(0, 0, 102));
        jTableOrdenes3.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jTableOrdenes3.setForeground(new java.awt.Color(255, 255, 255));
        jTableOrdenes3.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "Orden", "Auto", "Estado", "Ganancia"
            }
        ));
        jScrollPane1.setViewportView(jTableOrdenes3);

        jButton1.setBackground(new java.awt.Color(102, 255, 102));
        jButton1.setFont(new java.awt.Font("Arial Rounded MT Bold", 1, 14)); // NOI18N
        jButton1.setForeground(new java.awt.Color(51, 51, 255));
        jButton1.setText("Asignar");
        jButton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton1ActionPerformed(evt);
            }
        });

        jLabelPerdidas.setText("jLabel1");

        javax.swing.GroupLayout jPanelPerdidasLayout = new javax.swing.GroupLayout(jPanelPerdidas);
        jPanelPerdidas.setLayout(jPanelPerdidasLayout);
        jPanelPerdidasLayout.setHorizontalGroup(
            jPanelPerdidasLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanelPerdidasLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabelPerdidas, javax.swing.GroupLayout.PREFERRED_SIZE, 108, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(20, Short.MAX_VALUE))
        );
        jPanelPerdidasLayout.setVerticalGroup(
            jPanelPerdidasLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanelPerdidasLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabelPerdidas, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );

        btnAsignar3.setBackground(new java.awt.Color(102, 255, 102));
        btnAsignar3.setFont(new java.awt.Font("Arial Rounded MT Bold", 1, 12)); // NOI18N
        btnAsignar3.setText("Asignar");
        btnAsignar3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnAsignar3ActionPerformed(evt);
            }
        });

        btnAsignar2.setBackground(new java.awt.Color(102, 255, 102));
        btnAsignar2.setFont(new java.awt.Font("Arial Rounded MT Bold", 1, 12)); // NOI18N
        btnAsignar2.setText("Asignar");
        btnAsignar2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnAsignar2ActionPerformed(evt);
            }
        });

        btnAsignar1.setBackground(new java.awt.Color(102, 255, 102));
        btnAsignar1.setFont(new java.awt.Font("Arial Rounded MT Bold", 1, 12)); // NOI18N
        btnAsignar1.setText("Asignar");
        btnAsignar1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnAsignar1ActionPerformed(evt);
            }
        });

        jLabel1.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(255, 0, 0));
        jLabel1.setText("Perdidas");

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                        .addComponent(jTextField7, javax.swing.GroupLayout.PREFERRED_SIZE, 167, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGroup(jPanel1Layout.createSequentialGroup()
                            .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 680, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGap(10, 10, 10)
                            .addComponent(jButton1, javax.swing.GroupLayout.PREFERRED_SIZE, 98, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                .addComponent(jPanelPerdidas, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                                    .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 92, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addGap(8, 8, 8))))
                        .addComponent(jPanel5, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                            .addComponent(jPanel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(jTextField2, javax.swing.GroupLayout.DEFAULT_SIZE, 175, Short.MAX_VALUE)
                            .addComponent(btnAsignar1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                        .addGap(181, 181, 181)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addComponent(jTextField3, javax.swing.GroupLayout.PREFERRED_SIZE, 197, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(jTextField4, javax.swing.GroupLayout.PREFERRED_SIZE, 182, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                    .addComponent(jPanel3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                    .addComponent(btnAsignar2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                                .addGap(235, 235, 235)
                                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                    .addComponent(jPanel4, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                    .addComponent(btnAsignar3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))))))
                .addContainerGap(14, Short.MAX_VALUE))
        );

        jPanel1Layout.linkSize(javax.swing.SwingConstants.HORIZONTAL, new java.awt.Component[] {jPanel2, jPanel3, jPanel4});

        jPanel1Layout.linkSize(javax.swing.SwingConstants.HORIZONTAL, new java.awt.Component[] {jTextField2, jTextField3, jTextField4});

        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jTextField7, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel1))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(jButton1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addGap(116, 116, 116))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jPanelPerdidas, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 182, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                        .addComponent(jTextField3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jPanel3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                        .addComponent(jTextField2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                        .addComponent(jTextField4, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jPanel4, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(btnAsignar3)
                    .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(btnAsignar2)
                        .addComponent(btnAsignar1, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(30, 30, 30)
                .addComponent(jPanel5, javax.swing.GroupLayout.PREFERRED_SIZE, 234, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(24, 24, 24))
        );

        jPanel1Layout.linkSize(javax.swing.SwingConstants.VERTICAL, new java.awt.Component[] {jPanel2, jPanel3, jPanel4});

        jPanel1Layout.linkSize(javax.swing.SwingConstants.VERTICAL, new java.awt.Component[] {jTextField2, jTextField3, jTextField4});

        jPanel1Layout.linkSize(javax.swing.SwingConstants.VERTICAL, new java.awt.Component[] {btnAsignar1, btnAsignar2, btnAsignar3});

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(92, 92, 92)
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(12, 12, 12))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void jTextField3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jTextField3ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jTextField3ActionPerformed

    private void jTextField4ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jTextField4ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jTextField4ActionPerformed

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
        // Asigna la orden seleccionada a la primera linea libre
        LineaProduccion libre = fabrica.lineaLibre();
        if (libre != null) {
            asignarLinea(libre.getNumero());
        }
    }//GEN-LAST:event_jButton1ActionPerformed

    private void jTextField6ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jTextField6ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jTextField6ActionPerformed

    private void jpanelMaterial1MousePressed(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jpanelMaterial1MousePressed
        
        if (panelSeleccionado != null) {
        panelSeleccionado.setBackground(java.awt.Color.WHITE);
    }
    panelSeleccionado = jpanelMaterial1;
    materialseleccionado = Material1Lb;
    precioSeleccionado = jlbelCosto1;
    panelSeleccionado.setBackground(java.awt.Color.CYAN);
    
    
        
    }//GEN-LAST:event_jpanelMaterial1MousePressed

    private void jpanelMaterial2MousePressed(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jpanelMaterial2MousePressed
        // TODO add your handling code here:
        if (panelSeleccionado != null) {
        panelSeleccionado.setBackground(java.awt.Color.WHITE);
    }
    
   
    panelSeleccionado = jpanelMaterial2; 
    materialseleccionado = Material2Lb;
    precioSeleccionado = jlbelCosto2;
    
    panelSeleccionado.setBackground(java.awt.Color.CYAN);
    }//GEN-LAST:event_jpanelMaterial2MousePressed

    private void jpanelMaterial3MousePressed(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jpanelMaterial3MousePressed
        // TODO add your handling code here:
        if (panelSeleccionado != null) {
        panelSeleccionado.setBackground(java.awt.Color.WHITE);
    }
    
   
    panelSeleccionado = jpanelMaterial3; 
    materialseleccionado = Material3Lb;
    precioSeleccionado = jlbelCosto3;
    
    panelSeleccionado.setBackground(java.awt.Color.CYAN);
    }//GEN-LAST:event_jpanelMaterial3MousePressed

    private void ButtonbasureroActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ButtonbasureroActionPerformed
        if (materialseleccionado == null) {
            return;
        }
        // La perdida es el valor del material * 0.6
        int valor = Integer.parseInt(precioSeleccionado.getText());
        fabrica.desecharMaterial(valor);
        reponerMaterial();
        mostrarLineas();
    }//GEN-LAST:event_ButtonbasureroActionPerformed

    private void btnAsignar3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAsignar3ActionPerformed
        asignarLinea(3);
    }//GEN-LAST:event_btnAsignar3ActionPerformed

    private void btnAsignar2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAsignar2ActionPerformed
        asignarLinea(2);
    }//GEN-LAST:event_btnAsignar2ActionPerformed

    private void btnAsignar1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAsignar1ActionPerformed
        asignarLinea(1);
    }//GEN-LAST:event_btnAsignar1ActionPerformed

    private void jpanelMaterial4MousePressed(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jpanelMaterial4MousePressed
        // TODO add your handling code here:
        if (panelSeleccionado != null) {
        panelSeleccionado.setBackground(java.awt.Color.WHITE);
    }
    
   
    panelSeleccionado = jpanelMaterial4; 
    materialseleccionado = Material4Lb;
    precioSeleccionado = jlbelCosto4;
    
    panelSeleccionado.setBackground(java.awt.Color.CYAN);
    }//GEN-LAST:event_jpanelMaterial4MousePressed

    private void jpanelMaterial5MousePressed(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jpanelMaterial5MousePressed
        // TODO add your handling code here:
        if (panelSeleccionado != null) {
        panelSeleccionado.setBackground(java.awt.Color.WHITE);
    }
    
   
    panelSeleccionado = jpanelMaterial5; 
    materialseleccionado = Material5Lb;
    precioSeleccionado = jlbelCosto5;
    
    panelSeleccionado.setBackground(java.awt.Color.CYAN);
    }//GEN-LAST:event_jpanelMaterial5MousePressed

    /**
     * @param args the command line arguments
     */
    

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton Buttonbasurero;
    private javax.swing.JLabel Material1Lb;
    private javax.swing.JLabel Material2Lb;
    private javax.swing.JLabel Material3Lb;
    private javax.swing.JLabel Material4Lb;
    private javax.swing.JLabel Material5Lb;
    private javax.swing.JButton btnAsignar1;
    private javax.swing.JButton btnAsignar2;
    private javax.swing.JButton btnAsignar3;
    private javax.swing.JButton jButton1;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabelPerdidas;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPanel jPanel4;
    private javax.swing.JPanel jPanel5;
    private javax.swing.JPanel jPanelPerdidas;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable jTableOrdenes3;
    private javax.swing.JTextField jTextField1;
    private javax.swing.JTextField jTextField2;
    private javax.swing.JTextField jTextField3;
    private javax.swing.JTextField jTextField4;
    private javax.swing.JTextField jTextField5;
    private javax.swing.JTextField jTextField6;
    private javax.swing.JTextField jTextField7;
    private javax.swing.JLabel jlbelCosto1;
    private javax.swing.JLabel jlbelCosto2;
    private javax.swing.JLabel jlbelCosto3;
    private javax.swing.JLabel jlbelCosto4;
    private javax.swing.JLabel jlbelCosto5;
    private javax.swing.JPanel jpanelMaterial1;
    private javax.swing.JPanel jpanelMaterial2;
    private javax.swing.JPanel jpanelMaterial3;
    private javax.swing.JPanel jpanelMaterial4;
    private javax.swing.JPanel jpanelMaterial5;
    // End of variables declaration//GEN-END:variables
}
