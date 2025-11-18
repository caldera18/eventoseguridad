package vista;

import javax.swing.*;
import java.awt.Color;

public class PanelBloquearIP extends JPanel {

    private LibreriaUI ui = new LibreriaUI();

    public JTextField txtIP;
    public JTextArea txtMotivo;
    public JButton btnBloquear;
    public JTable tablaBloqueos; // Para ver las ya bloqueadas

    public PanelBloquearIP() {
        setLayout(null);
        setBackground(ui.panelIntermedio);

        JLabel titulo = ui.titulo("Gestión de Bloqueo de IPs");
        titulo.setBounds(40, 20, 400, 40);
        add(titulo);

        // Formulario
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

        btnBloquear = ui.botonPrincipal("BLOQUEAR ACCESO");
        btnBloquear.setBackground(new Color(200, 50, 50)); // Rojo peligro
        btnBloquear.setBounds(40, 320, 300, 40);
        add(btnBloquear);

        // Lista de bloqueados (Visual solamente)
        JLabel lblLista = ui.label("IPs Actualmente Bloqueadas:");
        lblLista.setBounds(400, 80, 300, 30);
        add(lblLista);

        String[] cols = {"IP", "Fecha", "Motivo"};
        Object[][] data = {}; // Vacío por ahora
        JScrollPane scrollTabla = ui.tabla(cols, data);
        scrollTabla.setBounds(400, 115, 350, 250);
        add(scrollTabla);
    }
}