package modelo;

import java.util.Scanner;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;

public class Evento {

    // Atributos
    private String idevento;
    private String amenaza;
    private int nivelriesgo;
    private String fechadeteccion;
    private String descripcion;

    // Scanner único
    protected Scanner entrada = new Scanner(System.in);

    // Constructores
    public Evento(String idevento, String amenaza, int nivelriesgo, String fechadeteccion, String descripcion) {
        this.idevento = idevento;
        this.amenaza = amenaza;
        this.nivelriesgo = nivelriesgo;
        this.fechadeteccion = fechadeteccion;
        this.descripcion = descripcion;
    }

    public Evento() {
        this("N/A", "", 0, "", "");
    }

    // Getters y Setters
    public String getIdevento() { return idevento; }
    public String getAmenaza() { return amenaza; }
    public int getNivelriesgo() { return nivelriesgo; }
    public String getFechadeteccion() { return fechadeteccion; }
    public String getDescripcion() { return descripcion; }

    public void setIdevento(String idevento) { this.idevento = idevento; }
    public void setAmenaza(String amenaza) { this.amenaza = amenaza; }
    public void setNivelriesgo(int nivelriesgo) { this.nivelriesgo = nivelriesgo; }
    public void setFechadeteccion(String fechadeteccion) { this.fechadeteccion = fechadeteccion; }
    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }

    // Leer datos
    public void leerdatos() {

        do {
            System.out.print("Ingrese el ID del evento: ");
            idevento = entrada.nextLine().trim();
        } while (idevento.isEmpty());

        do {
            System.out.print("Ingrese el tipo de amenaza: ");
            amenaza = entrada.nextLine().trim();
        } while (amenaza.isEmpty());

        do {
            System.out.print("Ingrese el nivel de riesgo (1 = bajo, 2 = medio, 3 = alto): ");

            while (!entrada.hasNextInt()) {
                System.out.println("ERROR: Ingrese solo números.");
                entrada.next();
            }

            nivelriesgo = entrada.nextInt();
            entrada.nextLine(); // limpiar buffer

        } while (nivelriesgo < 1 || nivelriesgo > 3);

        do {
            System.out.print("Ingrese la descripción del evento: ");
            descripcion = entrada.nextLine().trim();
        } while (descripcion.isEmpty());

        // Fecha
        DateTimeFormatter formato = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        boolean fechaValida = false;

        while (!fechaValida) {
            System.out.print("Ingrese la fecha (dd/MM/yyyy): ");
            String fechaIngresada = entrada.nextLine().trim();

            try {
                LocalDate fecha = LocalDate.parse(fechaIngresada, formato);
                if (fecha.isAfter(LocalDate.now())) {
                    System.out.println("No puede ingresar fechas futuras.");
                } else {
                    fechadeteccion = fechaIngresada;
                    fechaValida = true;
                }
            } catch (DateTimeParseException e) {
                System.out.println("Formato de fecha inválido.");
            }
        }
    }

    // Reporte simple
    public void generarreporte() {
        System.out.println("\n--- REPORTE BÁSICO ---");
        System.out.println("ID Evento: " + idevento);
        System.out.println("Amenaza: " + amenaza);
        System.out.println("----------------------");
    }

    // Reporte detallado
    public void generarreporte(int reporte) {
        System.out.println("\n--- REPORTE DETALLADO ---");
        System.out.println("ID Evento: " + idevento);
        System.out.println("Amenaza: " + amenaza);

        switch (nivelriesgo) {
            case 1 -> System.out.println("Nivel de riesgo: Bajo");
            case 2 -> System.out.println("Nivel de riesgo: Medio");
            case 3 -> {
                System.out.println("Nivel de riesgo: CRÍTICO");
                analizarimpacto();
            }
        }

        System.out.println("Fecha: " + fechadeteccion);
        System.out.println("Descripción: " + descripcion);
        System.out.println("----------------------------");
    }

    public void analizarimpacto() {
        System.out.println("ALERTA: Amenaza crítica. ACCIÓN INMEDIATA REQUERIDA.");
    }

    public void mostrarinfo() {
        generarreporte(1);
    }
}
