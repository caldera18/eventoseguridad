import vista.Ventanaprincipal;
import controlador.Controlador;

public class Main {
    public static void main(String[] args) {
        Ventanaprincipal v = new Ventanaprincipal();
        Controlador c = new Controlador(v);
    }
}
