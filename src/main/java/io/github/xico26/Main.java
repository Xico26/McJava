package io.github.xico26;

import io.github.xico26.data.DatabaseManager;
import io.github.xico26.ui.UIGlobal;

public class Main {
    public static void main(String[] args) {
        DatabaseManager.initialize();
        UIGlobal ui = new UIGlobal();

        ui.run();
    }
}