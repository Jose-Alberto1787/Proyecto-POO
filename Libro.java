
public class Libro {
   String titulo;
   String autor;
   String año;
   String mes;
   String dia;
   int cantidad_total;
   int cantidad_stock;
   int cantidad_prestamo;
   public Libro(String titulo) {
    this.titulo = titulo;
    this.autor = "ND";
    this.año = "ND";
    this.mes = "ND";
    this.dia = "ND";
    this.cantidad_total +=1;
   }
   public Libro(String titulo, String autor, int cantidad) {
    this.titulo = titulo;
    this.autor = autor;
    this.año = "ND";
    this.mes = "ND";
    this.dia = "ND";
    this.cantidad_total =cantidad;
    this.cantidad_stock = cantidad;
   }
   public Libro(String titulo, String autor, String año, int cantidad) {
    this.titulo = titulo;
    this.autor = autor;
    this.año = año;
    this.mes = "ND";
    this.dia = "ND";
    this.cantidad_total =cantidad;
    this.cantidad_stock = cantidad;
   }
   public Libro(String titulo, String autor, String año, String mes, int cantidad) {
    this.titulo = titulo;
    this.autor = autor;
    this.año = año;
    this.mes = mes;
    this.dia = "ND";
    this.cantidad_total =cantidad;
    this.cantidad_stock = cantidad;
   }
   public Libro(String titulo, String autor, String año, String mes, String dia, int cantidad) {
    this.titulo = titulo;
    this.autor = autor;
    this.año = año;
    this.mes = mes;
    this.dia = dia;
    this.cantidad_total =cantidad;
    this.cantidad_stock = cantidad;
   }
   
}

