public class Main {
    public static void main(String[] args) {
        PedirDatos pd = new PedirDatos();


        System.out.println("----SISTEMA DE REGISTRO DE VEHICULOS-----");
        System.out.println(" ");

        int opcion;

        do {
            System.out.println("----- MENU PRINCIPAL-----");
            System.out.println("1- Crear Auto");
            System.out.println("2- Crear Camion");
            System.out.println("3- Mostrar total de vehiculos");
            System.out.println("4- Salir");
            System.out.println(" ");

            opcion = pd.pedirEntero("Elige una opcion", 1, 4);

            switch (opcion) {
                case 1:
                    String marcaAuto = pd.pedirCadna("Ingresa la marca");
                    String modeloAuto = pd.pedirCadna("Ingresa el modelo");
                    int anioAuto = pd.pedirEntero("Año", 1900, 2025);
                    double precioAuto = pd.pedirDecimal("Ingresa el precio");
                    int puertas = pd.pedirEntero("Ingresa el numero de puertas", 2, 6);
                    String combustible = pd.pedirCadna("Tipo de combustible (Magan/Premium/Diesel)");
                    Auto auto = new Auto(marcaAuto, modeloAuto, anioAuto, precioAuto, puertas, combustible);
                    System.out.println(" ");
                    
                    auto.mostrarInfo();
                    auto.encender();
                    auto.tocarClaxon();
                    auto.mostrarPuertas();
                    auto.aplicarDescuento();
                    break;


                case 2:
                    String marcaCamion = pd.pedirCadna("Ingresa la marca");
                    String modeloCamion = pd.pedirCadna("Ingresa el modelo");
                    int anioCamion = pd.pedirEntero("Año", 1900, 2025);
                    double precioCamion = pd.pedirDecimal("Ingresa el precio");
                    int capacidad = pd.pedirEntero("Registra su capacidad de carga en Kilogramos", 1, 100000);
                    int ejes = pd.pedirEntero("Numero de ejes", 1, 10);
                    Camion camion = new Camion(marcaCamion, modeloCamion, anioCamion, precioCamion, capacidad, ejes);
                    System.out.println(" ");
                   
                    camion.mostrarInfo();
                    camion.encender();
                    camion.cargarMercancia();
                    camion.mostrarCapacidad();
                    camion.aplicarDescuento();
                    break;

                case 3:
                    System.out.println("Total de vehiculos : " + Vehiculo.totalVehiculos);
                    System.out.println(" ");
                    break;

                case 4:
                    System.out.println("Gracias por usar el sistema");
                    break;

                default:
                    System.out.println("Error, opcion no valida");
            }


        } while (opcion != 4);

    }
}

