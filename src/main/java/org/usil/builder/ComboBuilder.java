package org.usil.builder;

import org.usil.model.Acompanamiento;
import org.usil.model.Bebida;
import org.usil.model.Combo;
import org.usil.model.Extra;

public class ComboBuilder {
    private final Combo combo;

    public ComboBuilder(Combo combo) {
        this.combo = combo;
    }

    public ComboBuilder conBebida(Bebida bebida) {
        combo.setBebida(bebida);
        return this;
    }

    public ComboBuilder conAcompanamiento(Acompanamiento acompanamiento) {
        combo.setAcompanamiento(acompanamiento);
        return this;
    }

    public ComboBuilder conExtra(Extra extra) {
        combo.setExtra(extra);
        return this;
    }

    public Combo build() {
        return combo;
    }
}

