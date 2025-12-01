// Hecho por Rebeca Cristóbal //

package com.centrocomputo.main;

import com.centrocomputo.gui.LoginFrame;
import com.centrocomputo.util.UIStyle;

public class AppMain {
    public static void main(String[] args) {

        UIStyle.applyGlobalStyle(); 
        new LoginFrame().setVisible(true);
    }
}
