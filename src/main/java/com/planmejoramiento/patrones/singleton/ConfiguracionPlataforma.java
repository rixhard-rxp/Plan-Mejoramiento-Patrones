package com.planmejoramiento.patrones.singleton;

public class ConfiguracionPlataforma {
    private static ConfiguracionPlataforma instancia;
    private int limitePantallasGlobal;
    private String regionServidor;

    private ConfiguracionPlataforma() {
        this.limitePantallasGlobal = 4;
        this.regionServidor = "LATAM-USA";
    }

    public static synchronized ConfiguracionPlataforma getInstancia() {
        if (instancia == null) {
            instancia= new ConfiguracionPlataforma();
        }
        return instancia;
    }

    public int getLimitePantallasGlobal() {
        return limitePantallasGlobal;
    }

    public void setLimitePantallasGlobal(int limite) {
        this.limitePantallasGlobal = limite;
    }

    public String getRegionServidor() {
        return regionServidor;
    }
}
