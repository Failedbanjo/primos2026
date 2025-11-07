package service;

import models.NumeroPrimo;
import java.util.List;

/**
 * Interfaz del servicio de números primos
 */
public interface PrimoService {
    
    /**
     * Obtiene números primos en un rango
     * @param inicio Número inicial
     * @param fin Número final
     * @return Lista de números primos
     */
    List<NumeroPrimo> obtenerPrimos(int inicio, int fin);
    
    /**
     * Verifica si un número es primo
     * @param numero Número a verificar
     * @return true si es primo
     */
    boolean esPrimo(int numero);
}
