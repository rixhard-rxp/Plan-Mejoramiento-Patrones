package com.planmejoramiento.patrones.strategy;

public class TarifaPremiumStrategy implements CalculoTarifaStrategy {
    @Override
    public double calcularPrecio() {
        return 12.99;
    }
}
