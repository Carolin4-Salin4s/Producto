//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        Producto producto1 = new Producto("Leche",30,10);
        Producto producto2 = new Producto("Cereal", 45, 0);
        Producto producto3 = new Producto("Azucar",30,6);

        //Mostrar informacion
        System.out.println("------Producto1------");
        producto1.mostrarInfo();
        System.out.println("Valor inventario: $" + producto1.calcularValorInventario());

        if (producto1.hayDisponibilidad()) {
            System.out.println("Hay disponibilidad");
        } else {
            System.out.println("No hay disponibilidad");
        }
        System.out.println("-----Descuento aplicado-------");
        producto1.aplicarDescuento(10);
        producto1.mostrarInfo();

        System.out.println("------Producto2------");
        producto2.mostrarInfo();
        System.out.println("Valor inventario: $" + producto2.calcularValorInventario());

        if (producto2.hayDisponibilidad()) {
            System.out.println("Hay disponibilidad");
        } else {
            System.out.println("No hay disponibilidad");
        }
        System.out.println("-----Descuento aplicado-------");
        producto2.aplicarDescuento(0);
        producto2.mostrarInfo();

        System.out.println("------Producto3------");
        producto3.mostrarInfo();
        System.out.println("Valor inventario: $" + producto3.calcularValorInventario());

        if (producto3.hayDisponibilidad()) {
            System.out.println("Hay disponibilidad");
        } else {
            System.out.println("No hay disponibilidad");
        }
        System.out.println("-----Descuento aplicado-------");
        producto3.aplicarDescuento(20);
        producto3.mostrarInfo();





    }
}