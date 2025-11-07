package service;

import models.NumeroPrimo;
import java.util.ArrayList;
import java.util.List;

/**
 * Implementación del servicio de números primos
 */
public class PrimoServiceImplement implements PrimoService {
    
    @Override
    public List<NumeroPrimo> obtenerPrimos(int inicio, int fin) {
        List<NumeroPrimo> primos = new ArrayList<>();
        
        // Recorrer el rango y agregar los primos
        for (int i = inicio; i <= fin; i++) {
            if (esPrimo(i)) {
                primos.add(new NumeroPrimo(i));
            }
        }
        
        return primos;
    }
    
    @Override
    public boolean esPrimo(int numero) {
        // 0 y 1 no son primos
        if (numero <= 1) {
            return false;
        }
        
        // 2 es primo
        if (numero == 2) {
            return true;
        }
        
        // Números pares no son primos
        if (numero % 2 == 0) {
            return false;
        }
        
        // Verificar divisibilidad hasta la raíz cuadrada
        for (int i = 3; i <= Math.sqrt(numero); i += 2) {
            if (numero % i == 0) {
                return false;
            }
        }
        
        return true;
    }
}
