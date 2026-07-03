package com.planmejoramiento.patrones.factory;

import com.planmejoramiento.patrones.model.Usuario;
import com.planmejoramiento.patrones.strategy.*;

public class SuscripcionFactory {
    
    public static Usuario crearUsuarioConPlan(Long id, String nombre, String email, String tipoPlan) {
        CalculoTarifaStrategy estrategia;
        int maxPantallas;

        switch (tipoPlan.toUpperCase()) {
            case "PREMIUM":
                estrategia = new TarifaPremiumStrategy();
                maxPantallas = 4;
                break;
            case "ESTUDIANTE":
                estrategia = new TarifaEstudianteStrategy();
                maxPantallas = 1;
                break;
            default:
            case "BASICO":
                estrategia = new TarifaBasicaStrategy();
                maxPantallas = 2;
                tipoPlan = "BASICO";
                break;
        }

        double precioFinal = estrategia.calcularPrecio();

        return new Usuario(id, nombre, email, tipoPlan, precioFinal, maxPantallas);
    }
}
