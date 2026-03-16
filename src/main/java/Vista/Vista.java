package Vista;

import java.util.Scanner;

public class Vista {

    private final Scanner scanner;

    public Vista() {
        scanner = new Scanner(System.in);
    }

    //metodo para  pedir  los numeros
    public int pedirNumero(String orden) {
        System.out.println("Ingresa el" + orden + "numero: ");
        return scanner.nextInt();

    }

    public void mostrarMayor(int mayor) {
        System.out.println("<................................>");
        System.out.println("<el número mayor de los tres números es: " + mayor);
        System.out.println("<................................>");
        System.out.println("cambio");
    }

    public void mostrarIguales(String igualdad) {
        System.out.println("<................................>");
        System.out.println(igualdad);
        System.out.println("<................................>");
    }

}
