package com.hachimakidev.envioya.model;

public abstract class Envio {

    private int id;
    private String destinatario;
    private int tarifaBase;
    private int pesoKg;

    // Constructor con id (para SELECT desde Oracle y UPDATE)
    public Envio(int id, String destinatario, int tarifaBase, int pesoKg) {
        this.id = id;
        this.destinatario = destinatario;
        this.tarifaBase = tarifaBase;
        this.pesoKg = pesoKg;
    }

    // Constructor sin id (para INSERT en Oracle; el id lo genera IDENTITY)
    public Envio(String destinatario, int tarifaBase, int pesoKg) {
        this.destinatario = destinatario;
        this.tarifaBase = tarifaBase;
        this.pesoKg = pesoKg;
    }

    public abstract String getTipo();

    public abstract int calcularCostoTotal();

    public abstract String getDetalle();

    // Getter auxiliar para enlazar la columna "Costo Total" en TableView
    public int getCostoTotal() {
        return calcularCostoTotal();
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getDestinatario() {
        return destinatario;
    }

    public void setDestinatario(String destinatario) {
        this.destinatario = destinatario;
    }

    public int getTarifaBase() {
        return tarifaBase;
    }

    public void setTarifaBase(int tarifaBase) {
        this.tarifaBase = tarifaBase;
    }

    public int getPesoKg() {
        return pesoKg;
    }

    public void setPesoKg(int pesoKg) {
        this.pesoKg = pesoKg;
    }
}

