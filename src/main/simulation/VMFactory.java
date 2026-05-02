package main.simulation;

import org.cloudbus.cloudsim.*;

import java.util.*;

public class VMFactory {

    public static List<Vm> create(int brokerId, String type, int count) {

        List<Vm> list = new ArrayList<>();

        for (int i = 0; i < count; i++) {

            CloudletScheduler scheduler =
                    type.equals("TimeShared")
                            ? new CloudletSchedulerTimeShared()
                            : new CloudletSchedulerSpaceShared();

            list.add(new Vm(
                    i, brokerId,
                    2000, 1,
                    2048, 10000, 100000,
                    "Xen", scheduler
            ));
        }

        return list;
    }
}