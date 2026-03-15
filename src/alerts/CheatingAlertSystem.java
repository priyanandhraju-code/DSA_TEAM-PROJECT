package alerts;

import java.util.Collections;
import java.util.PriorityQueue;

public class CheatingAlertSystem {

    // Max Heap → higher risk first
    private PriorityQueue<Integer> alerts =
            new PriorityQueue<>(Collections.reverseOrder());

    public void addAlert(int riskLevel){
        alerts.add(riskLevel);
    }

    public void processAlerts(){

        System.out.println("\nProcessing Cheating Alerts:");

        while(!alerts.isEmpty()){
            System.out.println("Handling Alert Level: " + alerts.poll());
        }
    }
}