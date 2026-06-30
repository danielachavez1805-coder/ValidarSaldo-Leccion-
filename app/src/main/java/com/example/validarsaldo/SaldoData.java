package com.example.validarsaldo;

public class SaldoData {
    private String saldo;
    private String estado;

    // Constructor vacío (requerido por Firebase)
    public SaldoData() {}

    // Constructor con parámetros
    public SaldoData(String saldo, String estado) {
        this.saldo = saldo;
        this.estado = estado;
    }

    // Getters y Setters
    public String getSaldo() {
        return saldo;
    }

    public void setSaldo(String saldo) {
        this.saldo = saldo;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }
}
