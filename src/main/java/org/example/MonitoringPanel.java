package org.example;

import Hospital.Bays;
import Hospital.HospitalInformation;
import Hospital.MedicalNotification;
import Services.*;

import javax.swing.*;
import java.awt.*;
import java.util.*;

public class MonitoringPanel extends javax.swing.JPanel{
    private final HospitalInformation hosp;
    private Map<String, Service> services;
    private Map<String, Bays> bays;
    private Queue<MedicalNotification> pendingNotifications;
    private JFrame frame;
    private JPanel gridPanel;
    private Map<String, JLabel> bayLabels;
    private int lastReportHour;

    private JLabel Nightingale, Barton, Seacole;
    private JLabel Dix, Henderson;
    private JLabel Cavell, Breckinridge, Sanger;

    public MonitoringPanel(HospitalInformation hosp){
        this.hosp = hosp;
        setLayout(new GridLayout(3, 2, 10, 10));
        setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        services.put("Ultrasound", new UltrasoundScanner("Nightingale"));
        services.put("ECG", new ECGRecorder("Seacole"));
        services.put("Massage", new Masseur("Seacole"));
        services.put("Dialysis", new DialysisMachine("Henderson"));

        Nightingale = new JLabel();
        Barton = new JLabel();
        Seacole = new JLabel();
        Dix = new JLabel();
        Henderson = new JLabel();
        Cavell = new JLabel();
        Breckinridge = new JLabel();
        Sanger = new JLabel();

        add(Nightingale);
        add(Barton);
        add(Seacole);
        add(Dix);
        add(Henderson);
        add(Cavell);
        add(Breckinridge);
        add(Sanger);

    }
    void updateGUI() {
        for (Bays bay : bays.values()) {
            StringBuilder content = new StringBuilder("<html><b>" + bay.getName() + "</b><br><br>");

            for (Service service : services.values()) {
                if (service.getCurrentBay().equals(bay.getName())) {
                    content.append(service.getStatusString()).append("<br>");
                }
            }

            content.append("</html>");
            bayLabels.get(bay.getName()).setText(content.toString());
        }
    }

    void processMedicalNotification(int currentHour) {
        MedicalNotification notification = HospitalInformation.getMedicalNotificationFromDoctor();

        if (!notification.getService().equals("None")) {
            Service service = services.get(notification.getService());

            if (service != null) {
                if (!service.isActive()) {
                    HospitalInformation.requestPorter(notification.getBay(), notification.getService());
                    service.deployTo(notification.getBay(), currentHour);
                }
                else {
                    pendingNotifications.add(notification);
                    java.lang.System.out.println("Service " + notification.getService() +
                            " is busy.");
                }
            }
        }
    }

    void updateServiceStatuses(int currentHour) {
        for (Service service : services.values()) {
            service.checkAndUpdateStatus(currentHour);
        }
    }

    void processPendingNotifications(int currentHour) {
        Queue<MedicalNotification> stillPending = new LinkedList<>();

        while (!pendingNotifications.isEmpty()) {
            MedicalNotification notification = pendingNotifications.poll();
            Service service = services.get(notification.getService());

            if (service != null && !service.isActive()) {
                HospitalInformation.requestPorter(notification.getBay(), notification.getService());
                service.deployTo(notification.getBay(), currentHour);
            } else {
                stillPending.add(notification);
            }
        }

        pendingNotifications = stillPending;
    }
}
