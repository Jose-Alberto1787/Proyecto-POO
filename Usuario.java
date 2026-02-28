import java.util.ArrayList;
public class Usuario {
    String nombre;
    String contraseña;
    int cantidad_prestados;
    public Usuario(String nombre, String contraseña) {
        this.nombre = nombre;
        this.contraseña = contraseña;
    }
    public static void consultarprestamos(ArrayList<Prestamos> prestamos){
        System.out.println(prestamos);
    }
    public Usuario(){
        this.nombre="Guest";
        this.contraseña="";
    }
}
