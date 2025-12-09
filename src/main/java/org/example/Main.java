package org.example;

import Hospital.HospitalInformation;

import javax.swing.*;

public class Main {
    static void main() {
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("Royal Free Hospital ICU Monitoring");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setSize(900, 600);
            HospitalInformation hosp = new HospitalInformation();
            MonitoringPanel Moni = new MonitoringPanel(hosp);
            frame.add(Moni);

            frame.setVisible(true);

            int currentHour = HospitalInformation.getHourCount();
            Moni.processMedicalNotification(currentHour);
            Moni.updateServiceStatuses(currentHour);
            Moni.processPendingNotifications(currentHour);
            Moni.updateGUI();
            HospitalInformation.waitAnHour();
        });
    }
}
