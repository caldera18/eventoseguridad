package vista;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.Color;

public class PanelBloquearIP extends JPanel {

    private LibreriaUI ui = new LibreriaUI();

    // COMPONENTES PÚBLICOS
    public JTextField txtIP;
    public JTextArea txtMotivo;
    public JButton btnBloquear;
    public JButton btnLiberar; // <--- Nuevo botón
    
    // Tabla y Modelo para manejar los datos
    public JTable tablaBloqueos;
    public DefaultTableModel modeloBloqueos;

    public PanelBloquearIP() {
        setLayout(null);
        setBackground(ui.panelIntermedio);

        JLabel titulo = ui.titulo("Gestión de Bloqueo de IPs");
        titulo.setBounds(40, 20, 400, 40);
        add(titulo);

        // --- Formulario ---
        JLabel lblIP = ui.label("Dirección IP a Bloquear:");
        lblIP.setBounds(40, 80, 200, 30);
        add(lblIP);

        txtIP = ui.textField(250, 30);
        txtIP.setBounds(40, 115, 250, 30);
        add(txtIP);

        JLabel lblMotivo = ui.label("Motivo del bloqueo:");
        lblMotivo.setBounds(40, 160, 200, 30);
        add(lblMotivo);

        txtMotivo = ui.textArea();
        JScrollPane scrollTxt = new JScrollPane(txtMotivo);
        scrollTxt.setBounds(40, 195, 300, 100);
        add(scrollTxt);

        // Botón Bloquear
        btnBloquear = ui.botonPrincipal("BLOQUEAR ACCESO");
        btnBloquear.setBackground(new Color(200, 50, 50)); // Rojo
        btnBloquear.setBounds(40, 320, 300, 40);
        add(btnBloquear);

        // --- Lista de bloqueados ---
        JLabel lblLista = ui.label("IPs Actualmente Bloqueadas:");
        lblLista.setBounds(400, 80, 300, 30);
        add(lblLista);

        // Configuración de la Tabla (Igual que en PanelMostrarInfo)
        String[] cols = {"IP", "Fecha", "Motivo"};
        modeloBloqueos = new DefaultTableModel(null, cols) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false; // No editable
            }
        };
        
        tablaBloqueos = new JTable(modeloBloqueos);
        tablaBloqueos.setRowHeight(25);
        
        JScrollPane scrollTabla = new JScrollPane(tablaBloqueos);
        scrollTabla.setBounds(400, 115, 350, 250);
        add(scrollTabla);
        
        // Botón Liberar (Debajo de la tabla)
        btnLiberar = ui.boton("Liberar IP Seleccionada");
        btnLiberar.setBounds(400, 380, 350, 40);
        add(btnLiberar);
    }
}