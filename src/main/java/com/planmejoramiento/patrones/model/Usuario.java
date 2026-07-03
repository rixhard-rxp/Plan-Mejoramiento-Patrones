package com.planmejoramiento.patrones.model;

public class Usuario {
    private Long id;
    private String nombre;
    private String email;
    private String tipoPlan;
    private double costoSuscripcion;
    private int maxPantallas;

    public Usuario() {}

    public Usuario(Long id, String nombre, String email, String tipoPlan, double costoSuscripcion, int maxPantallas) {
        this.id = id;
        this.nombre = nombre;
        this.email = email;
        this.tipoPlan = tipoPlan;
        this.costoSuscripcion = costoSuscripcion;
        this.maxPantallas = maxPantallas;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    } 

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) { 
        this.nombre = nombre; 
    }

    public String getEmail() { 
        return email; 
    }

    public void setEmail(String email) { 
        this.email = email; 
    }

    public String getTipoPlan() { 
        return tipoPlan; 
    }

    public void setTipoPlan(String tipoPlan) { 
        this.tipoPlan = tipoPlan; 
    }

    public double getCostoSuscripcion() { 
        return costoSuscripcion; 
    }

    public void setCostoSuscripcion(double costoSuscripcion) { 
        this.costoSuscripcion = costoSuscripcion; 
    }

    public int getMaxPantallas() { 
        return maxPantallas; 
    }

    public void setMaxPantallas(int maxPantallas) { 
        this.maxPantallas = maxPantallas; 
    }
}
