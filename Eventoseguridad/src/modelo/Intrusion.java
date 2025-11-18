package modelo;

import javax.swing.JOptionPane;

public class Intrusion extends Evento {
    
    private String puntoAcceso;
    private int intentoAcceso;
    private String usuarioAfectado;

    // Constructores
    public Intrusion(String puntoAcceso, int intentoAcceso, String usuarioAfectado, 
                     String idevento, String amenaza, int nivelriesgo, 
                     String fechadeteccion, String descripcion) {
        super(idevento, amenaza, nivelriesgo, fechadeteccion, descripcion);
        this.puntoAcceso = puntoAcceso;
        this.intentoAcceso = intentoAcceso;
        this.usuarioAfectado = usuarioAfectado;
    }

    public Intrusion() {
        this.puntoAcceso = "";
        this.intentoAcceso = 0;
        this.usuarioAfectado = "";
    }

    // Getters & Setters
    public String getPuntoAcceso() {
        return puntoAcceso;
    }

    public void setPuntoAcceso(String puntoAcceso) {
        this.puntoAcceso = puntoAcceso;
    }

    public int getIntentoAcceso() {
        return intentoAcceso;
    }

    public void setIntentoAcceso(int intentoAcceso) {
        this.intentoAcceso = intentoAcceso;
    }

    public String getUsuarioAfectado() {
        return usuarioAfectado;
    }

    public void setUsuarioAfectado(String usuarioAfectado) {
        this.usuarioAfectado = usuarioAfectado;
    }

    // Leer datos
    @Override
    public void leerdatos() {
        super.leerdatos();

        // LIMPIA EL BUFFER que dejó el nextInt() de la clase padre
        entrada.nextLine();

        System.out.print("Ingrese punto de acceso (IP): ");
        puntoAcceso = entrada.nextLine();

        System.out.print("Ingrese el número de intentos de acceso: ");
        while (!entrada.hasNextInt()) {
            System.out.println("Debe ingresar un número.");
            entrada.next();
        }
        intentoAcceso = entrada.nextInt();
        entrada.nextLine(); // limpiar buffer

        System.out.print("Ingrese el usuario afectado: ");
        usuarioAfectado = entrada.nextLine();
    }

    // Reporte básico sobrescrito
    @Override
    public void generarreporte() {
        super.generarreporte();
        System.out.println("Punto de Acceso: " + puntoAcceso);
        System.out.println("Número de intentos de acceso: " + intentoAcceso);
    }

    // Reporte especializado
    public void generarreporte(int intentos, String usuario) {
        super.generarreporte();

        System.out.println("Usuario afectado: " + usuario);

        if (intentos >= 1 && intentos <= 5) {
            System.out.println("Clasificación: Exploración");
        } else if (intentos >= 6 && intentos <= 15) {
            System.out.println("Clasificación: Ataque Coordinado");
        } else {
            System.out.println("Clasificación: Amenaza Persistente Avanzada");
        }
    }

    // Analizar impacto sobrescrito
    @Override
    public void analizarimpacto() {
        int analizis = getNivelriesgo();
        int intentos = getIntentoAcceso();

        if (analizis == 3 && intentos >= 10) {
            System.out.println("ALERTA CRÍTICA: POSIBLE COMPROMISO DEL SISTEMA");
            String op = notificarAdministrador();
            aislarSistema(op);
        } else {
            super.analizarimpacto();
        }
    }

    // Métodos adicionales
    public void bloquearPuntoAcceso(String IP) {
        System.out.println("Se ha bloqueado la IP: " + IP);
    }

    public String notificarAdministrador() {
        return JOptionPane.showInputDialog("EL SISTEMA ESTÁ COMPROMETIDO, ¿DESEAS AISLAR EL SISTEMA? (si/no)");
    }

    public void aislarSistema(String respuesta) {
        if (respuesta != null && respuesta.equalsIgnoreCase("si")) {
            System.out.println("El sistema ha sido aislado.");
        } else {
            System.out.println("No se aisló el sistema. Riesgo elevado.");
        }
    }
}
/////package modelo;

//import java.util.Scanner;
//import vista.Ventanaprincipal;

//public class Eventoseguridad {

   // /public static void main(String[] args) {
        //Ventanaprincipal ventana = new Ventanaprincipal();
        //ventana.setVisible(true);

        /*Scanner entrada = new Scanner(System.in);
        

        Evento evento = null;
        Intrusion eventoIntrusion = null;

        int opcion = -1;

        while (opcion != 0) {

            System.out.println("\n========= MENÚ =========");
            System.out.println("1. Registrar nuevo Evento");
            System.out.println("2. Generar Reporte Básico");
            System.out.println("3. Generar Reporte Detallado");
            System.out.println("4. Mostrar Información del Evento");
            System.out.println("5. Registrar Evento de Intrusión");
            System.out.println("6. Reporte Intrusión Básico");
            System.out.println("7. Reporte Intrusión Detallado");
            System.out.println("8. Analizar Impacto Intrusión");
            System.out.println("9. Bloquear IP");
            System.out.println("0. Salir");
            System.out.print("Seleccione: ");

            while (!entrada.hasNextInt()) {
                System.out.println("Debe ingresar un número.");
                entrada.next();
            }
            opcion = entrada.nextInt();
            entrada.nextLine();

            switch (opcion) {

                case 1:
                    evento = new Evento();
                    evento.leerdatos();
                    break;

                case 2:
                    if (evento == null)
                        System.out.println("No hay evento registrado.");
                    else
                        evento.generarreporte();
                    break;

                case 3:
                    if (evento == null)
                        System.out.println("No hay evento registrado.");
                    else
                        evento.generarreporte(1);
                    break;

                case 4:
                    if (evento == null)
                        System.out.println("No hay evento registrado.");
                    else
                        evento.mostrarinfo();
                    break;

                case 5:
                    eventoIntrusion = new Intrusion();
                    eventoIntrusion.leerdatos();
                    break;

                case 6:
                    if (eventoIntrusion == null)
                        System.out.println("No hay evento de intrusión registrado.");
                    else
                        eventoIntrusion.generarreporte();
                    break;

                case 7:
                    if (eventoIntrusion == null)
                        System.out.println("No hay evento de intrusión registrado.");
                    else
                        eventoIntrusion.generarreporte(eventoIntrusion.getIntentoAcceso(),
                                                       eventoIntrusion.getUsuarioAfectado());
                    break;

                case 8:
                    if (eventoIntrusion == null)
                        System.out.println("No hay evento de intrusión registrado.");
                    else
                        eventoIntrusion.analizarimpacto();
                    break;

                case 9:
                    if (eventoIntrusion == null) {
                        System.out.println("No hay evento de intrusión registrado.");
                    } else {
                        System.out.print("Ingrese IP a bloquear: ");
                        String ip = entrada.nextLine();
                        eventoIntrusion.bloquearPuntoAcceso(ip);
                    }
                    break;

                case 0:
                    System.out.println("Saliendo...");
                    break;

                default:
                    System.out.println("Opción inválida.");
            }
        }
    }*/
    //}
//}
