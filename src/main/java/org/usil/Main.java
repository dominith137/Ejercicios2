package org.usil;

import org.usil.controller.OrderController;
import org.usil.view.ConsoleView;

public class Main {
    public static void main(String[] args) {
        ConsoleView view = new ConsoleView();
        OrderController controller = new OrderController(view);
        controller.iniciarFlujoPedido();
    }
}