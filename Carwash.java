/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.carwash;

/**
 *
 * @author zbook
 */
import javax.swing.*;
import java.awt.*;

public class Carwash {

    

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            CustomerManager cm = new CustomerManager();
            VehicleManager vm = new VehicleManager(cm);

            JFrame menu = new JFrame("Car Wash - Main Menu");
            menu.setSize(300, 200);
            menu.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            menu.setLocationRelativeTo(null);
            menu.setLayout(new GridLayout(2, 1, 10, 10));

            JButton customersBtn = new JButton("Customers");
            JButton vehiclesBtn = new JButton("Vehicles");

            customersBtn.addActionListener(e -> new CustomerFrame(cm).setVisible(true));
            vehiclesBtn.addActionListener(e -> new VehicleFrame(cm, vm).setVisible(true));

            menu.add(customersBtn);
            menu.add(vehiclesBtn);
            menu.setVisible(true);
        });
    }
}



