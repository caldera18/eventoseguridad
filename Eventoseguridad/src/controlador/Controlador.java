package controlador;

import java.util.ArrayList;
import javax.swing.JOptionPane;
import modelo.Evento;
import modelo.Intrusion;
import vista.*;

public class Controlador {

    // MODELO: colecciones en memoria
    private ArrayList<Evento> listaEventos;
    private ArrayList<Intrusion> listaIntrusiones;

    // VISTA: ventana y paneles
    private Ventanaprincipal ventana;
    private PanelSelectorRegistro panelSelectorRegistro;
    private PanelRegistrarEvento panelRegistrarEvento;
    private PanelIntrusion panelIntrusion;
    private PanelListarEventos panelListarEventos;
    private PanelSelectorReporte panelSelectorReporte;
    private PanelAnalisisImpacto panelAnalisisImpacto;
    private PanelBloquearIP panelBloquearIP;
    private PanelMostrarInfo panelMostrarInfo;

    public Controlador(Ventanaprincipal ventana) {
        this.ventana = ventana;

        // Inicializar listas de memoria
        listaEventos = new ArrayList<>();
        listaIntrusiones = new ArrayList<>();

        // Crear paneles
        panelSelectorRegistro = new PanelSelectorRegistro();
        panelRegistrarEvento = new PanelRegistrarEvento();
        panelIntrusion = new PanelIntrusion();
        panelListarEventos = new PanelListarEventos();
        panelSelectorReporte = new PanelSelectorReporte();
        panelAnalisisImpacto = new PanelAnalisisImpacto();
        panelBloquearIP = new PanelBloquearIP();
        panelMostrarInfo = new PanelMostrarInfo();

        // Aquí vamos a conectar los botones
        configurarAccionesMenu();
        configurarAccionesRegistroEvento();
        configurarAccionesIntrusion();
        configurarAccionesListar();
        // Luego añadimos análisis y bloqueo
    }
    
    private void configurarAccionesMenu (){
        //registrar evento
        ventana.btnRegistrar.addActionListener(e-> {
        ventana.mostrarPanel(panelSelectorRegistro);
            });
        
        //Generar reportes
        ventana.btnReportes.addActionListener(e-> {
        ventana.mostrarPanel(panelSelectorReporte);
            });
        
        //Mostrar informacion
        ventana.btnInfo.addActionListener(e-> {
        ventana.mostrarPanel(panelMostrarInfo);
            });
        
        //analizar impactop
        ventana.btnAnalizar.addActionListener(e-> {
        ventana.mostrarPanel(panelAnalisisImpacto);
            });
        
        //bloquear ip
        ventana.btnBloquear.addActionListener(e-> {
        ventana.mostrarPanel(panelBloquearIP);
            });
        
        ventana.btnSalir.addActionListener(e-> {
        System.exit(0);
            });
    }
    
    private void configurarAccionesRegistroEvento() {

    
        panelSelectorRegistro.btnOpcionRegular.addActionListener(e -> {
            ventana.mostrarPanel(panelRegistrarEvento);
        });

        
        panelSelectorRegistro.btnOpcionIntrusion.addActionListener(e -> {
            ventana.mostrarPanel(panelIntrusion);
        });

    
        panelRegistrarEvento.btnGuardar.addActionListener(e -> {
            registrarEventoRegular();
        });

        panelRegistrarEvento.btnLimpiar.addActionListener(e -> {
            limpiarFormularioEvento();
        });
    }

    private void registrarEventoRegular() {

        String id = panelRegistrarEvento.txtId.getText().trim();
        String amenaza = panelRegistrarEvento.txtAmenaza.getText().trim();
        String fecha = panelRegistrarEvento.txtFecha.getText().trim();
        String descripcion = panelRegistrarEvento.txtDescripcion.getText().trim();
        String riesgoTexto = (String) panelRegistrarEvento.cbRiesgo.getSelectedItem();

        // 1. Validaciones básicas
        if (id.isEmpty() || amenaza.isEmpty() || fecha.isEmpty() || descripcion.isEmpty()) {
            JOptionPane.showMessageDialog(ventana, "Todos los campos son obligatorios.", 
                                        "Error de validación", JOptionPane.ERROR_MESSAGE);
            return;
        }

        // 2. Parsear nivel de riesgo (ej: "1 - Bajo" → 1)
        int nivel = 0;
        try {
            nivel = Integer.parseInt(riesgoTexto.substring(0, 1));
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(ventana, "Nivel de riesgo inválido.", 
                                        "Error de validación", JOptionPane.ERROR_MESSAGE);
            return;
        }

        if (nivel < 1 || nivel > 3) {
            JOptionPane.showMessageDialog(ventana, "El nivel de riesgo debe ser 1, 2 o 3.", 
                                        "Error de validación", JOptionPane.ERROR_MESSAGE);
            return;
        }

        // 3. Validar fecha (misma lógica que usabas en consola)
        if (!fechaValida(fecha)) {
            JOptionPane.showMessageDialog(ventana, "La fecha es inválida o futura. Use formato dd/MM/yyyy.", 
                                        "Error de fecha", JOptionPane.ERROR_MESSAGE);
            return;
        }

        // 4. Si todo OK, creamos el objeto Evento
        Evento ev = new Evento(id, amenaza, nivel, fecha, descripcion);
        listaEventos.add(ev);

        JOptionPane.showMessageDialog(ventana, "Evento registrado correctamente.");

        limpiarFormularioEvento();
    }
    
    private boolean fechaValida(String fechaTexto) {
        try {
            java.time.format.DateTimeFormatter formato = 
                    java.time.format.DateTimeFormatter.ofPattern("dd/MM/yyyy");
            java.time.LocalDate fecha = java.time.LocalDate.parse(fechaTexto, formato);
            return !fecha.isAfter(java.time.LocalDate.now());
        } catch (java.time.format.DateTimeParseException e) {
            return false;
        }
    }
    
    private void limpiarFormularioEvento() {
        panelRegistrarEvento.txtId.setText("");
        panelRegistrarEvento.txtAmenaza.setText("");
        panelRegistrarEvento.txtFecha.setText("");
        panelRegistrarEvento.txtDescripcion.setText("");
        panelRegistrarEvento.cbRiesgo.setSelectedIndex(0);
    }

    private void configurarAccionesIntrusion(){
        
    }
    
    private void configurarAccionesListar(){
        
    }
    
    
    
    
    
}
