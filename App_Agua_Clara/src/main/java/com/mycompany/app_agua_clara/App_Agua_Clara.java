
package com.mycompany.app_agua_clara;

import Vista.FrmLogin;

public class App_Agua_Clara {

    public static void main(String[] args) {
        // Se ejecuta en el hilo de eventos de Swing
        java.awt.EventQueue.invokeLater(() -> {
            FrmLogin login = new FrmLogin();
            login.setLocationRelativeTo(null); // Centra la ventana en pantalla
            login.setVisible(true); // Muestra la ventana
        });
    }
}
