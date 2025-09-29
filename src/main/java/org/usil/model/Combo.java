package org.usil.model;

public class Combo {
    private final ComboType tipo;
    private Bebida bebida;
    private Acompanamiento acompanamiento;
    private Extra extra;

    public Combo(ComboType tipo) {
        this.tipo = tipo;
    }

    public ComboType getTipo() {
        return tipo;
    }

    public Bebida getBebida() {
        return bebida;
    }

    public void setBebida(Bebida bebida) {
        this.bebida = bebida;
    }

    public Acompanamiento getAcompanamiento() {
        return acompanamiento;
    }

    public void setAcompanamiento(Acompanamiento acompanamiento) {
        this.acompanamiento = acompanamiento;
    }

    public Extra getExtra() {
        return extra;
    }

    public void setExtra(Extra extra) {
        this.extra = extra;
    }

    public String resumen() {
        return "Combo base: " + tipo.name() + "\n" +
                "Bebida: " + (bebida != null ? bebida.name() : "(sin seleccionar)") + "\n" +
                "Acompañamiento: " + (acompanamiento != null ? acompanamiento.name() : "(sin seleccionar)") + "\n" +
                "Extra: " + (extra != null ? extra.name() : "(sin seleccionar)");
    }
}
