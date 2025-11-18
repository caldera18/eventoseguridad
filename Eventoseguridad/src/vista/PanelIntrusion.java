package vista;

import java.awt.Color;
import javax.swing.*;

public class PanelIntrusion extends JPanel {

    private LibreriaUI ui = new LibreriaUI();

    // CAMPOS PÚBLICOS
    public JTextField txtCodigoIntrusion;
    public JTextField txtOrigen;        // Lo usaremos como Punto de Acceso (IP)
    public JTextField txtDetectadoPor;  // Lo usaremos como Usuario Afectado
    public JComboBox<String> cbGravedad;
    public JTextArea txtDetalles;

    // BOTONES
    public JButton btnRegistrarIntrusion;
    public JButton btnCancelar;

    public PanelIntrusion() {
        setLayout(null);
        setBackground(ui.panelIntermedio);

        JLabel titulo = ui.titulo("Reportar Intrusión de Seguridad");
        titulo.setBounds(40, 20, 450, 40);
        add(titulo);

        // Código
        JLabel lblCod = ui.label("Cód. Intrusión:");
        lblCod.setBounds(40, 80, 150, 30);
        add(lblCod);

        txtCodigoIntrusion = ui.textField(200, 30);
        txtCodigoIntrusion.setBounds(200, 80, 200, 30);
        add(txtCodigoIntrusion);

        // Origen / Punto Acceso
        JLabel lblOrigen = ui.label("Punto Acceso (IP):");
        lblOrigen.setBounds(40, 130, 150, 30);
        add(lblOrigen);

        txtOrigen = ui.textField(200, 30);
        txtOrigen.setBounds(200, 130, 200, 30);
        add(txtOrigen);

        // Usuario Afectado
        JLabel lblUser = ui.label("Usuario Afectado:");
        lblUser.setBounds(40, 180, 150, 30);
        add(lblUser);

        txtDetectadoPor = ui.textField(200, 30);
        txtDetectadoPor.setBounds(200, 180, 200, 30);
        add(txtDetectadoPor);

        // Gravedad / Riesgo
        JLabel lblGrav = ui.label("Gravedad:");
        lblGrav.setBounds(40, 230, 150, 30);
        add(lblGrav);

        cbGravedad = new JComboBox<>(new String[]{"1 - BAJA", "2 - MEDIA", "3 - CRÍTICA"});
        cbGravedad.setBounds(200, 230, 200, 30);
        cbGravedad.setFont(ui.fuenteNormal);
        add(cbGravedad);

        // Detalles
        JLabel lblDet = ui.label("Detalles Técnicos:");
        lblDet.setBounds(40, 280, 150, 30);
        add(lblDet);

        txtDetalles = ui.textArea();
        JScrollPane scroll = new JScrollPane(txtDetalles);
        scroll.setBounds(200, 280, 350, 100);
        add(scroll);

        // BOTONES
        btnRegistrarIntrusion = ui.botonPrincipal("CONFIRMAR ALERTA");
        btnRegistrarIntrusion.setBackground(new Color(200, 50, 50)); // Rojo Alerta
        btnRegistrarIntrusion.setBounds(200, 400, 180, 40);
        add(btnRegistrarIntrusion);

        btnCancelar = ui.boton("Cancelar");
        btnCancelar.setBounds(400, 400, 150, 40);
        add(btnCancelar);
    }
}