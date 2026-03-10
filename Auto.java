public class Auto extends Vehiculo {
    protected int numeroPuertas;
    protected String tipoCombustible;

    

    public Auto(String marca, String modelo, int anio, double precio, int numeroPuertas, String tipoCombustible) {
        super(marca, modelo, anio, precio); 
        this.numeroPuertas = numeroPuertas;
        this.tipoCombustible = tipoCombustible;
    }


    public void tocarClaxon() {
        System.out.println("El auto " + getMarca() + " toca el calxon.");
        System.out.println(" ");
    }

    public void mostrarPuertas() {
        System.out.println("Numero de puertas: " + numeroPuertas);
        System.out.println(" ");
    }



    @Override
    public void mostrarInfo() {
        super.mostrarInfo();
        System.out.println("Numero de puertas: " + numeroPuertas);
        System.out.println("Tipo de combustible: " + tipoCombustible);
        System.out.println(" ");
    }
}
