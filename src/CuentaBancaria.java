/*
====================================================
CLASE CuentaBancaria
====================================================

Esta clase representa una cuenta bancaria simple.

PRINCIPIOS APLICADOS:

1) TELL, DON'T ASK (Dile, no preguntes)
   - La lógica de negocio (comprobar saldo y descontar dinero)
     está dentro de la propia clase.
   - Desde fuera no se modifica directamente el saldo.

2) SEPARACIÓN ENTRE COMANDOS Y CONSULTAS
   - Un método debe hacer solo una cosa:
     * CONSULTA → devuelve información y no cambia el estado.
     * COMANDO  → cambia el estado y no devuelve información relevante.
*/

public class CuentaBancaria {

    // Atributo privado: solo la propia clase puede modificarlo
    // Esto protege la encapsulación
    private double saldo;

    // Constructor: se ejecuta cuando creamos la cuenta
    // Inicializa el saldo
    public CuentaBancaria(double saldoInicial) {

        // Validación para evitar datos incorrectos
        if (saldoInicial < 0) {
            throw new IllegalArgumentException("El saldo inicial no puede ser negativo.");
        }

        this.saldo = saldoInicial;
    }

    /*
    ========================================
    MÉTODO CONSULTA
    ========================================

    Este método devuelve el saldo actual.
    No modifica el estado del objeto.
    Cumple el principio de separación
    entre comandos y consultas.
    */
    public double getSaldo() {
        return saldo;
    }

    /*
    ========================================
    MÉTODO COMANDO
    ========================================

    Este método modifica el estado del objeto
    (reduce el saldo).

    - No devuelve ningún valor.
    - Se encarga internamente de validar
      las reglas del negocio.
    - Aplica el principio Tell, Don't Ask.
    */
    public void retirar(double cantidad) {

        // Validamos que la cantidad sea correcta
        if (cantidad <= 0) {
            throw new IllegalArgumentException("La cantidad debe ser mayor que 0.");
        }

        // La propia clase controla si hay saldo suficiente
        if (saldo < cantidad) {
            throw new IllegalStateException("Saldo insuficiente. Saldo actual: " + saldo + "€");
        }

        // Modificamos el estado del objeto (COMANDO)
        saldo -= cantidad;
    }
}