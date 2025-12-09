import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;

public class main {

    public static void main(String[] args) {


        ArrayList<Bay> bays = new ArrayList<>();
        ArrayList<Service> services = new ArrayList<>();

        bays.add(new Bay("Nightingale", new ArrayList<Service>()));
        bays.add(new Bay("Barton", new ArrayList<Service>()));
        bays.add(new Bay("Seacole", new ArrayList<Service>()));
        bays.add(new Bay("Dix", new ArrayList<Service>()));
        bays.add(new Bay("Henderson", new ArrayList<Service>()));
        bays.add(new Bay("Cavell", new ArrayList<Service>()));
        bays.add(new Bay("Breckinbridge", new ArrayList<Service>()));
        bays.add(new Bay("Sanger", new ArrayList<Service>()));

        services.add(new Service("Nightingale", 3, "Ultrasound"));
        services.add(new Service("Seacole", 1, "ECG"));
        services.add(new Service("Seacole", 2, "Masseur"));
        services.add(new Service("Henderson", 4, "Dialysis"));

        for (Service service : services) {
            for (Bay bay : bays) {
                if (service.getLocation().equals(bay.getName())) {
                    bay.addServices(service);
                }
            }
        }

        JFrame frame = new JFrame();
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(400, 400);

        JPanel panel = new JPanel();
        frame.add(panel);
        panel.setLayout(new GridLayout(1, 8));
        JLabel[] labels = new JLabel[8];
        int i = 0;
        for (Bay bay : bays) {
            labels[i] = new JLabel();
            labels[i].setText(bay.displayBay());
            labels[i].setHorizontalAlignment(JLabel.CENTER);
            labels[i].setVerticalAlignment(JLabel.CENTER);
            panel.add(labels[i]);
            i++;
        }
        panel.setVisible(true);
        frame.setVisible(true);

        Timer timer = new Timer(1000, new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                UpdateLocation.UpdateLocation(bays, services);
                frame.repaint();
            }
        });
        timer.start();
    }
}

