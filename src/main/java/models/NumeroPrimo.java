package models;

/**
 * Clase que representa un Número Primo
 * Contiene la información básica de un número primo
 */
public class NumeroPrimo {
    
    // Atributo privado: el número primo
    private int numero;
    
    /**
     * Constructor vacío
     */
    public NumeroPrimo() {
    }
    
    /**
     * Constructor con parámetro
     * @param numero El valor del número primo
     */
    public NumeroPrimo(int numero) {
        this.numero = numero;
    }
    
    /**
     * Obtiene el valor del número primo
     * @return El número primo
     */
    public int getNumero() {
        return numero;
    }
    
    /**
     * Establece el valor del número primo
     * @param numero El nuevo valor
     */
    public void setNumero(int numero) {
        this.numero = numero;
    }
}
