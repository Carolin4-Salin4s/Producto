import javax.sound.midi.Soundbank;

public class Producto {
    private String nombre;
    private double precio;
    private int stock;

    //constructor
    public Producto(String nombre, double precio, int stock){
        this.nombre=nombre;
        this.precio=precio;
        this.stock=stock;
    }

    public void mostrarInfo(){
        System.out.println("Producto: "+nombre);
        System.out.println("Precio: "+precio);
        System.out.println("Stock: "+stock);
    }
    public double calcularValorInventario(){
        return precio*stock;
    }
    public void aplicarDescuento(double descuento){
        precio=precio-(precio*descuento/100);

    }
    public boolean hayDisponibilidad(){
        return stock>0;
    }


}
