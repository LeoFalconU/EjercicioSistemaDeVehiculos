public class Vehiculo {
    private String marca;
    private String modelo;
    private int anio;
    private double precio;

    public static int totalVehiculos = 0;

    public Vehiculo() {


    }

    public Vehiculo(String marca, String modelo, int anio, double precio) {
        this.marca = marca;
        this.modelo = modelo;
        this.anio = anio;
        this.precio = precio;
        totalVehiculos++;
    }




    public String getMarca() {
        return marca;
    }

    public String getModelo() {
        return modelo;
    }

    public int getAnio() {
        return anio;
    }

    public double getPrecio() {
        return precio;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public void setAnio(int anio) {
        this.anio = anio;
    }


    public void setPrecio(double precio) {
        this.precio = precio;
    }




    public void mostrarInfo() {
        System.out.println("------Información del Vehículo------");
        System.out.println("Marca: " + marca);
        System.out.println("Modelo: " + modelo);
        System.out.println("Año: " + anio);
        System.out.println("Precio: $" + precio + "mxn");
        System.out.println(" ");
    }

    public void encender() {
        System.out.println("El vehículo " + marca + " ha sido encendido.");
        System.out.println(" ");
    }

    public void aplicarDescuento() {
        precio = precio * 0.90;
        System.out.println("Nuevo precio de $" + precio + "por un descuento de 10%");
        System.out.println(" ");
    }
}