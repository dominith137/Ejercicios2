package org.usil.controller;

import org.usil.builder.ComboBuilder;
import org.usil.factory.ComboFactory;
import org.usil.factory.HamburguesaComboFactory;
import org.usil.factory.PolloComboFactory;
import org.usil.factory.VegetarianoComboFactory;
import org.usil.model.Acompanamiento;
import org.usil.model.Bebida;
import org.usil.model.Combo;
import org.usil.model.Extra;
import org.usil.view.ConsoleView;

public class OrderController {
    private final ConsoleView view;

    public OrderController(ConsoleView view) {
        this.view = view;
    }

    public void iniciarFlujoPedido() {
        int opcionTipo = view.mostrarMenuPrincipal();
        ComboFactory factorySeleccionada;
        switch (opcionTipo) {
            case 1:
                factorySeleccionada = new HamburguesaComboFactory();
                break;
            case 2:
                factorySeleccionada = new PolloComboFactory();
                break;
            case 3:
                factorySeleccionada = new VegetarianoComboFactory();
                break;
            default:
                factorySeleccionada = new HamburguesaComboFactory();
        }

        Combo comboBase = factorySeleccionada.crearComboBase();
        ComboBuilder builder = new ComboBuilder(comboBase);

        int opcionBebida = view.mostrarMenuBebida();
        Bebida bebida = switch (opcionBebida) {
            case 1 -> Bebida.COLA;
            case 2 -> Bebida.LIMONADA;
            case 3 -> Bebida.AGUA;
            default -> Bebida.COLA;
        };
        builder.conBebida(bebida);

        int opcionAcomp = view.mostrarMenuAcompanamiento();
        Acompanamiento acompanamiento = switch (opcionAcomp) {
            case 1 -> Acompanamiento.PAPAS_FRITAS;
            case 2 -> Acompanamiento.ENSALADA;
            case 3 -> Acompanamiento.AROS_CEBOLLA;
            default -> Acompanamiento.PAPAS_FRITAS;
        };
        builder.conAcompanamiento(acompanamiento);

        int opcionExtra = view.mostrarMenuExtra();
        Extra extra = switch (opcionExtra) {
            case 1 -> Extra.QUESO;
            case 2 -> Extra.TOCINO;
            case 3 -> Extra.SALSA_EXTRA;
            default -> Extra.QUESO;
        };
        builder.conExtra(extra);

        Combo comboFinal = builder.build();
        view.mostrarResumen(comboFinal.resumen());
    }
}
