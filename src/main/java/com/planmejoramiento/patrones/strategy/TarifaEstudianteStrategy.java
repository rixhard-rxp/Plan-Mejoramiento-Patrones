package com.planmejoramiento.patrones.strategy;

public class TarifaEstudianteStrategy implements CalculoTarifaStrategy {
    @Override
    public double calcularPrecio() {
        return 2.99;
    }
}
