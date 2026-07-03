package com.planmejoramiento.patrones.strategy;

public class TarifaBasicaStrategy implements CalculoTarifaStrategy{
    @Override
    public double calcularPrecio() {
        return 5.99;
    }
}
