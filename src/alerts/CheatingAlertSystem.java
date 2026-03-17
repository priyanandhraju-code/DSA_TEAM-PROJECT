package alerts;

import java.util.Collections;
import java.util.PriorityQueue;
import java.util.Random;

public class CheatingAlertSystem {

    private PriorityQueue<Integer> alerts =
            new PriorityQueue<>(Collections.reverseOrder());

    private String alertMessages[] = {
            "Multiple tabs detected",
            "Face not detected",
            "Screen sharing detected",
            "Looking away from camera"
    };

    public void simulateMonitoring(){

        Random rand = new Random();

        System.out.println("\n--- Proctor Monitoring Started ---");

        // simulate random cheating alerts
        for(int i=0;i<5;i++){

            int riskLevel = rand.nextInt(10) + 1;
            alerts.add(riskLevel);

            String message = alertMessages[rand.nextInt(alertMessages.length)];

            System.out.println("Alert Generated: " + message +
                    " | Risk Level: " + riskLevel);
        }
    }

    public void processAlerts(){

        System.out.println("\n--- Processing Cheating Alerts ---");

        while(!alerts.isEmpty()){

            int level = alerts.poll();

            System.out.println("Handling Alert with Risk Level: " + level);
        }
    }
}