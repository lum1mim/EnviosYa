package com.hachimakidev.envioya.model;

public class EnvioNacional extends Envio {

    public static final int RECARGO_FRAGIL = 3500;

    private int distanciaKm;
    private boolean esFragil;

    public EnvioNacional(int id, String destinatario, int tarifaBase, int pesoKg,
                         int distanciaKm, boolean esFragil) {
        super(id, destinatario, tarifaBase, pesoKg);
        this.distanciaKm = distanciaKm;
        this.esFragil = esFragil;
    }

    public EnvioNacional(String destinatario, int tarifaBase, int pesoKg,
                         int distanciaKm, boolean esFragil) {
        super(destinatario, tarifaBase, pesoKg);
        this.distanciaKm = distanciaKm;
        this.esFragil = esFragil;
    }

    @Override
    public String getTipo() {
        return "NACIONAL";
    }

    @Override
    public int calcularCostoTotal() {
        return getTarifaBase() + (esFragil ? RECARGO_FRAGIL : 0);
    }

    @Override
    public String getDetalle() {
        return distanciaKm + " km · Frágil: " + (esFragil ? "Sí" : "No");
    }

    public int getDistanciaKm() {
        return distanciaKm;
    }

    public void setDistanciaKm(int distanciaKm) {
        this.distanciaKm = distanciaKm;
    }

    public boolean isEsFragil() {
        return esFragil;
    }

    public void setEsFragil(boolean esFragil) {
        this.esFragil = esFragil;
    }
}

