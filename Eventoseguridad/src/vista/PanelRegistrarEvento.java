package vista;

import javax.swing.*;

public class PanelRegistrarEvento extends JPanel {

    private LibreriaUI ui = new LibreriaUI();

    // CAMPOS PÚBLICOS (Para que el Controlador los lea)
    public JTextField txtId;
    public JTextField txtAmenaza;
    public JComboBox<String> cbRiesgo;
    public JTextField txtFecha;
    public JTextArea txtDescripcion;

    // BOTONES PÚBLICOS
    public JButton btnGuardar;
    public JButton btnLimpiar;

    public PanelRegistrarEvento() {
        setLayout(null);
        setBackground(ui.panelIntermedio);

        // Título
        JLabel titulo = ui.titulo("Registro de Evento Regular");
        titulo.setBounds(40, 20, 400, 40);
        add(titulo);

        // --- FORMULARIO ---
        
        // ID
        JLabel lblId = ui.label("ID Evento:");
        lblId.setBounds(40, 80, 150, 30);
        add(lblId);

        txtId = ui.textField(200, 30);
        txtId.setBounds(200, 80, 200, 30);
        add(txtId);

        // Amenaza
        JLabel lblAmenaza = ui.label("Tipo Amenaza:");
        lblAmenaza.setBounds(40, 130, 150, 30);
        add(lblAmenaza);

        txtAmenaza = ui.textField(200, 30);
        txtAmenaza.setBounds(200, 130, 200, 30);
        add(txtAmenaza);

        // Riesgo
        JLabel lblRiesgo = ui.label("Nivel Riesgo:");
        lblRiesgo.setBounds(40, 180, 150, 30);
        add(lblRiesgo);

        // El controlador espera estos textos para parsearlos (1, 2 o 3)
        cbRiesgo = new JComboBox<>(new String[]{"1 - Bajo", "2 - Medio", "3 - Alto"});
        cbRiesgo.setBounds(200, 180, 200, 30);
        cbRiesgo.setFont(ui.fuenteNormal);
        add(cbRiesgo);

        // Fecha
        JLabel lblFecha = ui.label("Fecha (dd/MM/aaaa):");
        lblFecha.setBounds(40, 230, 150, 30);
        add(lblFecha);

        txtFecha = ui.textField(200, 30);
        txtFecha.setBounds(200, 230, 200, 30);
        add(txtFecha);

        // Descripción
        JLabel lblDesc = ui.label("Descripción:");
        lblDesc.setBounds(40, 280, 150, 30);
        add(lblDesc);

        txtDescripcion = ui.textArea();
        JScrollPane scroll = new JScrollPane(txtDescripcion);
        scroll.setBounds(200, 280, 350, 100);
        add(scroll);

        // --- BOTONES ---
        btnGuardar = ui.botonPrincipal("Guardar Evento");
        btnGuardar.setBounds(200, 400, 150, 40);
        add(btnGuardar);

        btnLimpiar = ui.boton("Limpiar");
        btnLimpiar.setBounds(370, 400, 150, 40);
        add(btnLimpiar);
    }
}