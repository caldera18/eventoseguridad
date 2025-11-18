package vista;

import java.awt.*;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.JTableHeader;

public class LibreriaUI {

    // Paleta de colores centralizada
    public final Color fondoOscuro = new Color(30, 30, 30);
    public final Color panelIntermedio = new Color(46, 46, 46);
    public final Color botonColor = new Color(62, 62, 62);
    public final Color botonHover = new Color(80, 80, 80);
    public final Color botonPrincipal = new Color(0, 102, 255);
    public final Color textoBlanco = new Color(255, 255, 255);

    // Fuente estándar
    public Font fuenteNormal = new Font("Segoe UI", Font.PLAIN, 14);
    public Font fuenteTitulo = new Font("Segoe UI", Font.BOLD, 22);

    
    //      MÉTODOS PARA CREAR UI
    

    // Panel genérico
    public JPanel panel(int w, int h) {
        JPanel panel = new JPanel();
        panel.setPreferredSize(new Dimension(w, h));
        panel.setBackground(panelIntermedio);
        panel.setLayout(null);
        return panel;
    }

    // Label genérico
    public JLabel label(String texto) {
        JLabel lbl = new JLabel(texto);
        lbl.setForeground(textoBlanco);
        lbl.setFont(fuenteNormal);
        return lbl;
    }

    // Label título
    public JLabel titulo(String texto) {
        JLabel lbl = new JLabel(texto);
        lbl.setForeground(textoBlanco);
        lbl.setFont(fuenteTitulo);
        return lbl;
    }

    // TextField
    public JTextField textField(int width, int height) {
        JTextField txt = new JTextField();
        txt.setPreferredSize(new Dimension(width, height));
        txt.setBackground(Color.white);
        txt.setForeground(Color.black);
        txt.setFont(fuenteNormal);
        txt.setBorder(new EmptyBorder(5,5,5,5));
        return txt;
    }

    // TextArea estilizada
    public JTextArea textArea() {
        JTextArea ta = new JTextArea();
        ta.setBackground(panelIntermedio);
        ta.setForeground(textoBlanco);
        ta.setFont(fuenteNormal);
        ta.setBorder(new EmptyBorder(10,10,10,10));
        ta.setLineWrap(true);
        ta.setWrapStyleWord(true);
        return ta;
    }

    // Botón estándar
    public JButton boton(String texto) {
        JButton btn = new JButton(texto);
        btn.setFocusPainted(false);
        btn.setBackground(botonColor);
        btn.setForeground(textoBlanco);
        btn.setFont(fuenteNormal);

        // Efecto hover
        btn.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                btn.setBackground(botonHover);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                btn.setBackground(botonColor);
            }
        });

        return btn;
    }

    // Botón principal (acción importante)
    public JButton botonPrincipal(String texto) {
        JButton btn = boton(texto);
        btn.setBackground(botonPrincipal);
        return btn;
    }

    // Crear tablas estandarizadas
    public JScrollPane tabla(String[] columnas, Object[][] datos) {
        JTable tabla = new JTable(datos, columnas);
        tabla.setFont(fuenteNormal);
        tabla.setRowHeight(25);
        tabla.setBackground(Color.white);
        tabla.setForeground(Color.black);

        // Encabezado estilizado
        JTableHeader th = tabla.getTableHeader();
        th.setBackground(botonPrincipal);
        th.setForeground(Color.white);
        th.setFont(fuenteNormal);

        // Centrar texto
        DefaultTableCellRenderer center = new DefaultTableCellRenderer();
        center.setHorizontalAlignment(JLabel.CENTER);
        tabla.setDefaultRenderer(Object.class, center);

        return new JScrollPane(tabla);
    }

    // Mostrar alertas rápidas
    public void alerta(String mensaje) {
        JOptionPane.showMessageDialog(null, mensaje);
    }

    // Validación genérica
    public boolean campoVacio(String texto) {
        return texto == null || texto.trim().isEmpty();
    }
}

//Guia de uso
/*LibreriaUI ui = new LibreriaUI();

JPanel panel = ui.panel(800, 600);

JLabel lbl = ui.label("Nombre del evento:");
lbl.setBounds(50, 40, 200, 30);
panel.add(lbl);

JTextField txt = ui.textField(200, 30);
txt.setBounds(250, 40, 200, 30);
panel.add(txt);

JButton btnGuardar = ui.botonPrincipal("Guardar");
btnGuardar.setBounds(250, 100, 120, 40);
panel.add(btnGuardar);*/
