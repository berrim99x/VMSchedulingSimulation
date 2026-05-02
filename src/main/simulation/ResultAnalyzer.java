package main.simulation;

import org.cloudbus.cloudsim.Cloudlet;
import java.util.List;

public class ResultAnalyzer {

    public static void print(List<Cloudlet> list, String type) {

        System.out.println("\n=== نتائج: " + type + " ===");

        double totalExec = 0;
        double totalWait = 0;

        for (Cloudlet c : list) {

            double exec = c.getFinishTime() - c.getExecStartTime();
            double wait = c.getExecStartTime() - c.getSubmissionTime();

            totalExec += exec;
            totalWait += wait;

            System.out.printf("ID:%d | VM:%d | Start:%.2f | Finish:%.2f\n",
                    c.getCloudletId(),
                    c.getVmId(),
                    c.getExecStartTime(),
                    c.getFinishTime());
        }

        System.out.println("متوسط التنفيذ: " + totalExec / list.size());
        System.out.println("متوسط الانتظار: " + totalWait / list.size());
    }
}