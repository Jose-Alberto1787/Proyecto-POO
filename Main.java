import java.util.ArrayList;
import java.util.Scanner;
import java.util.InputMismatchException;
public class Main {
    // Codigo principal //
    public static void main(String[] args) {
        Usuario usuario = new Usuario("Luis", "WF3");
        Libro libro = new Libro("El Condor", "Francis Drake", "1567", "Abril", "12", 5);
        Prestamos prestamo = new Prestamos(libro, usuario, "Prestado");
        ArrayList<Libro> listalibros = new ArrayList<>();
        listalibros.add(libro);
        ArrayList<Usuario> listausuarios = new ArrayList<>();
        listausuarios.add(usuario);
        ArrayList<Prestamos> listaprestamos = new ArrayList<>();
        listaprestamos.add(prestamo);
        Scanner sc = new Scanner(System.in);
        int eleccion;
        boolean prueba = false;
        do {
            menu();
            do{
                    try{
                        eleccion = sc.nextInt();
                        sc.nextLine();
                        prueba=true;
                    } catch(InputMismatchException e){
                        sc.nextLine();
                        eleccion = 6;
                        break;
                    }
                } while(!prueba);
            switch (eleccion) {
                case 1 -> menuadministrador(listalibros, listaprestamos, listausuarios, verificaradmin(sc),sc);
                case 2 -> menubibliotecario(verificarbibliotecario(sc), sc, listalibros);
                case 3 -> menuusuario(listalibros, listaprestamos, verificarusuario(listausuarios, sc), sc);
                case 4 -> menuregistro(listausuarios, sc);
                case 5 -> System.out.println("SALIR");
                default -> System.out.println("No aceptado intente otra vez");
            }
        } while (eleccion != 5);
        sc.close();
    }

    public static void menu() {
        System.out.println("1. Ingresar como administrador");
        System.out.println("2. Ingresar como bibiliotecario");
        System.out.println("3. Ingresar como usuario");
        System.out.println("4. Crear nuevo usuario");
        System.out.println("5. Salir");
        System.out.println("Escoga una opcion(Ingrese el numero)");
    }
    public static void listalibro(ArrayList<Libro> lista){
        for (Libro i : lista){
            System.out.println(i.titulo);
        }
    }
//OPCIONES ADMINISTRADOR//
    public static boolean verificaradmin(Scanner sc){
        String contraseña;
        System.out.println("Ingrese la contraseña");
        contraseña = sc.nextLine();
        return contraseña.equals("Admin27");
    }
    //Menu de administrador//
    public static void menuadministrador(ArrayList<Libro> libro, ArrayList<Prestamos> prestamos, ArrayList<Usuario> usuario, boolean verificar, Scanner sc){
        int control;
        boolean prueba=false;
        if(verificar==true){
            System.out.println("Acceso aceptado");
            do{
                System.out.println("1. Reporte libros");
                System.out.println("2. Reporte prestamos");
                System.out.println("3. Reporte usuarios");
                System.out.println("4. Salir");
                do{
                    try{
                        control = sc.nextInt();
                        sc.nextLine();
                        prueba=true;
                    } catch(InputMismatchException e){
                        sc.nextLine();
                        control = 6;
                        break;
                    }
                } while(!prueba);
                switch(control){
                    case 1-> reportelibro(libro);
                    case 2-> reporteprestamos(prestamos);
                    case 3-> reporteusuarios(usuario);
                    case 4-> System.out.println("Saliendo..");
                    default-> System.out.println("Ingreso no valido");

                }
            } while(control!=4);
        } else if(verificar == false) {
            System.out.println("Acceso denegado");
        }
    }
    //REPORTES//
    public static void reportelibro(ArrayList<Libro> lista){
        for(Libro i : lista){
            System.out.println("Libro");
            System.out.println("Titulo: " + i.titulo);
            System.out.println("Autor: " + i.autor);
            System.out.println("Año: " + i.año);
            System.out.println("Mes: " + i.mes);
            System.out.println("Dia: " + i.dia);
            System.out.println("Cantidad total: " + i.cantidad_total);
            System.out.println("Cantidad en stock: " + i.cantidad_stock);
            System.out.println("Cantidad en prestamo: " + i.cantidad_prestamo);
        }
    }
    public static void reporteprestamos(ArrayList<Prestamos> lista){
        for(Prestamos i: lista){
            System.out.println("Prestamo");
            System.out.println("Libro: " + i.libro.titulo);
            System.out.println("Usuario en prestamo: " + i.prestado.nombre);
            System.out.println("Estado: " + i.estado);
        }
    }
    public static void reporteusuarios(ArrayList<Usuario> lista){
        for(Usuario i: lista){
            System.out.println("Usuario");
            System.out.println("Nombre: " + i.nombre);
            System.out.println("Contraseña: " + i.contraseña);
            System.out.println("Cantidad de prestamos: " + i.cantidad_prestados);
        }
    }
//OPCIONES DE BIBLIOTECARIO
    //Verifica que el usuario ingrese la contraseña correcta y da acceso//
    public static boolean verificarbibliotecario(Scanner sc){
        String contraseña;
        System.out.println("Ingrese contraseña");
        contraseña = sc.nextLine();
        return contraseña.equals("1234");
    }
    //Despliega el menu del bibliotecario//
    public static void menubibliotecario(boolean acceso, Scanner sc, ArrayList<Libro> lista){
        boolean prueba = false;
        int eleccion;
        if (acceso){
            System.out.println("Acceso permitido");
            do{
                System.out.println("1. Agregar Libro");
                System.out.println("2. Verificar Stock");
                System.out.println("3. Agregar Stock");
                System.out.println("4. Salir");
                do{
                    try{
                        eleccion = sc.nextInt();
                        sc.nextLine();
                        prueba=true;
                    } catch(InputMismatchException e){
                        sc.nextLine();
                        eleccion=6;
                        break;
                    }
                } while(!prueba);
                switch(eleccion){
                    case 1-> agregarlibro(sc, lista);
                    case 2-> verificarstock(lista, sc);
                    case 3-> agregarstock(sc, lista);
                    case 4-> System.out.println("Saliendo....");
                    default -> System.out.println("Opcion invalida, intente de nuevo");
                }
            } while (eleccion != 4);
        } else {
            System.out.println("Acceso denegado");
        }
    }
    //Permite registrar un nuevo libro
    public static void agregarlibro(Scanner sc, ArrayList<Libro> lista){
        String titulo, autor, año, mes, dia;
        int cantidad_total;
        System.out.println("Titulo del libro");
        titulo = sc.nextLine();
        boolean existe = false;
        boolean entrada = false;
        for (Libro i : lista) {
            if (i.titulo.equals(titulo)) {
                System.out.println("Libro ya registrado");
                existe = true;
                break;
            }
        }
        if (!existe) {
            System.out.println("Autor del libro");
            autor = sc.nextLine();
            System.out.println("Año de publicacion");
            año = sc.nextLine();
            System.out.println("Mes de publicacion");
            mes = sc.nextLine();
            System.out.println("Dia de publicacion");
            dia = sc.nextLine();
            do{
                try{
                    System.out.println("Cantidad de libros");
                    cantidad_total = sc.nextInt();
                    sc.nextLine();
                    entrada = true;
                } catch(InputMismatchException e){
                    System.out.println("Ingrese un numero valido(entero)");
                    sc.nextLine();
                    cantidad_total = 1;
                } 
            } while(!entrada);
            Libro nuevoLibro = new Libro(titulo, autor, año, mes, dia, cantidad_total);
            lista.add(nuevoLibro);
        }
    }
    //Permite verificar el stock de un libro especifico//
    public static void verificarstock(ArrayList<Libro> lista, Scanner sc){
        Boolean verificar= false;
        String titulo;
        System.out.println("¿Qué libro desea buscar?");
        titulo = sc.nextLine();
        for (Libro i: lista)
          if (i.titulo.equals(titulo)){
            System.out.println("El libro tiene " + i.cantidad_stock + " existencias en stock");
            System.out.println("Hay un total de " + i.cantidad_prestamo + " existencias en prestamo");
            verificar=false;
          }
        if (verificar==true){
            System.out.println("Libro no encontrado");
        }
   }
   //Permite agregar stock//
   public static void agregarstock(Scanner sc, ArrayList<Libro> lista){
        String titulo;
        int cantidad;
        boolean verificar = false;
        System.out.println("Titulo del libro");
        titulo = sc.nextLine();
        for (Libro i: lista)
          if (i.titulo.equals(titulo)){
            do{
                try{
                    System.out.println("Cantidad de libros");
                    cantidad= sc.nextInt();
                    sc.nextLine();
                    verificar = true;
                } catch(InputMismatchException e){
                    System.out.println("Ingrese un numero valido(entero)");
                    sc.nextLine();
                    cantidad = 1;
                } 
            } while(!verificar);
            i.cantidad_stock += cantidad;
          }
   }
//Permite registrar un nuevo usuario//
    public static void menuregistro(ArrayList<Usuario> listausuarios, Scanner sc) {
        System.out.println("Nombre de usuario: ");
        String nombre = sc.nextLine();
        System.out.println("Contraseña del usuario: ");
        String contraseña = sc.nextLine();
        listausuarios.add(new Usuario(nombre, contraseña));
    }
//FUNCIONES USUARIO//
    //Verifica que la infromacion del usuario sea correcta y da acceso
    public static Usuario verificarusuario(ArrayList<Usuario> listausuarios, Scanner sc) {
        System.out.println("Nombre de usuario");
        String nombreusuario = sc.nextLine();
        for (Usuario in : listausuarios) {
            if (in.nombre.equals(nombreusuario)) {
                System.out.println("Contraseña: ");
                String contraseñauser = sc.nextLine();
                if (in.contraseña.equals(contraseñauser)) {
                    System.out.println("Ingreso Exitoso");
                    return in;
                } else {
                    System.out.println("Contraseña incorrecta");
                    return null; 
                }
            }
        }
        return null;
    }
    //Desplega el menu del usuario
    public static void menuusuario(ArrayList<Libro> listalibros, ArrayList<Prestamos> listaprestamos, Usuario user, Scanner sc) {
        if (user == null) {
            System.out.println("Acceso denegado");
        } else {
            boolean prueba = false;
            int eleccion;
            do {
                System.out.println("1.Pedir prestamo");
                System.out.println("2.Devolver prestamo");
                System.out.println("3.Consultar prestamos");
                System.out.println("4.Consultar libros");
                System.out.println("5.Salir");
                do{
                    try{
                        eleccion = sc.nextInt();
                        sc.nextLine();
                        prueba=true;
                    } catch(InputMismatchException e){
                        sc.nextLine();
                        eleccion = 6;
                    }
                } while(!prueba); 
                switch (eleccion) {
                    case 1 -> pedirprestamo(listalibros, listaprestamos, user, sc);
                    case 2 -> devolverprestamo(listalibros, listaprestamos, user, sc);
                    case 3 -> consultarprestamos(listaprestamos, user);
                    case 4 -> listalibro(listalibros);
                    case 5 -> System.out.println("Saliendo");
                    default -> System.out.println("Opcion incorrecta vuelva a intentar");
                }
            } while (eleccion != 5);
        }
    }
    //Permite pedir un prestamo//
    public static void pedirprestamo(ArrayList<Libro> lista, ArrayList<Prestamos> lista2, Usuario usuario, Scanner sc) {
        System.out.println("¿Qué libro tomara prestado?");
        String titulo = sc.nextLine();
        for (Libro i : lista) {
            if (i.titulo.equals(titulo)) {
                if (i.cantidad_stock == 0) {
                    System.out.println("Libro no en stock");
                } else {
                    System.out.println(i.titulo + " ha sido prestado");
                    i.cantidad_prestamo += 1;
                    i.cantidad_stock -= 1;
                    usuario.cantidad_prestados += 1;
                    lista2.add(new Prestamos(i, usuario, "Prestado"));
                }
            }
        }
        System.out.println("Libro no encontrado");
    }
    //Permite al usuario devolver un prestamo//
    public static void devolverprestamo(ArrayList<Libro> lista, ArrayList<Prestamos> lista2, Usuario usuario, Scanner sc) {
        System.out.println("¿Qué libro devolvera?");
        String titulo = sc.nextLine();
        for (int j = 0; j < lista2.size(); j++) {
            Prestamos e = lista2.get(j);
            if (e.libro.titulo.equals(titulo) && e.prestado.nombre.equals(usuario.nombre)) {
                for (Libro i : lista) {
                    if (i.titulo.equals(titulo)) {
                        System.out.println(i.titulo + " ha sido devuelto");
                        i.cantidad_prestamo -= 1;
                        i.cantidad_stock += 1;
                        usuario.cantidad_prestados -= 1;
                        lista2.remove(j);
                        return;
                    }
                }
            }
        }
    }
    //Permite consultar los prestamos del usuario//
    public static void consultarprestamos(ArrayList<Prestamos> listaprestamos, Usuario user) {
        for (Prestamos i : listaprestamos) {
            if (i.prestado.nombre.equals(user.nombre)) {
                System.out.println("--- Prestamo ---");
                System.out.println("Libro: " + i.libro.titulo);
                System.out.println("Usuario: " + i.prestado.nombre);
                System.out.println("Estado: " + i.estado);
            }
        }
        System.out.println("Total prestados: " + user.cantidad_prestados);
    }
}