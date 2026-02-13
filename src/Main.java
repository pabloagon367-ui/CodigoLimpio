/*
====================================================
CLASE MAIN
====================================================

Esta clase contiene el método main, que es el punto
de entrada del programa. Desde aquí probamos el
funcionamiento de la clase CuentaBancaria.

En este ejemplo se aplican dos principios:

1) Tell, Don't Ask (Dile, no preguntes)
2) Separación entre comandos y consultas
*/

public class Main {

    public static void main(String[] args) {

        // Creamos un objeto CuentaBancaria con 300€ de saldo inicial
        CuentaBancaria cuenta = new CuentaBancaria(300);

        // CONSULTA:
        // Llamamos al método getSaldo(), que solo devuelve información
        // y NO modifica el estado del objeto.
        System.out.println("Saldo inicial: " + cuenta.getSaldo() + "€");

        // TELL, DON'T ASK:
        // En lugar de preguntar el saldo y modificarlo desde fuera,
        // le decimos directamente al objeto que realice la acción.
        // El propio objeto se encarga de comprobar si hay saldo suficiente.
        cuenta.retirar(100);

        // Otra CONSULTA (no cambia el estado)
        System.out.println("Saldo después de retirar 100€: " + cuenta.getSaldo() + "€");

        // Intentamos retirar más dinero del disponible
        // El propio objeto controla la regla del negocio
        try {
            cuenta.retirar(500);
        } catch (IllegalStateException e) {
            System.out.println("Error: " + e.getMessage());
        }

        // Consulta final
        System.out.println("Saldo final: " + cuenta.getSaldo() + "€");
    }
}