import java.util.Collections;
import java.util.Scanner;

public class Principal {
    public static void main(String[] args) {
        Scanner lectura = new Scanner(System.in);
        System.out.println("Escriba el límite de la tarjeta de crédito: ");
        double limite = lectura.nextDouble();
        lectura.nextLine(); // Consume la nueva línea que queda en el buffer

        TarjetaDeCredito tarjeta = new TarjetaDeCredito(limite);

        int salir = 1;

        while (salir != 0) {
            System.out.println("Escriba la descripción de la compra:");
            String descripcion = lectura.nextLine(); // Usar nextLine() para leer la descripción

            System.out.println("Escriba el valor de la Compra:");
            double valor = Double.valueOf(lectura.nextLine()); // Usar nextLine() para leer el valor

            Compra compra = new Compra(valor, descripcion);
            boolean compraRealizada = tarjeta.lanzarCompra(compra);

            if (compraRealizada) {
                System.out.println("Compra Realizada!");
                System.out.println("Escribe 0 para salir o 1 para continuar");
                salir = lectura.nextInt();
                lectura.nextLine();
            } else {
                System.out.println("Saldo insuficiente!");
                salir = 0;
            }
        }
        System.out.println("**********************");
        System.out.println("COMPRAS REALIZADAS: \n");
        Collections.sort(tarjeta.getListaDeCompras());
        for (Compra compra : tarjeta.getListaDeCompras()) {
            System.out.println(compra.getDescripcion() + " - " + compra.getValor());
        }
        System.out.println("\n********************** ");
        System.out.println("\nSaldo de la tarjeta: " + tarjeta.getSaldo());
    }
}