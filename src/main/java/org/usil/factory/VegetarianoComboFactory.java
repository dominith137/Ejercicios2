package org.usil.factory;

import org.usil.model.Combo;
import org.usil.model.ComboType;

public class VegetarianoComboFactory implements ComboFactory {
    @Override
    public Combo crearComboBase() {
        return new Combo(ComboType.VEGETARIANO);
    }
}
