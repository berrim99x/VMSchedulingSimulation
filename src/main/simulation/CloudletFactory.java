package main.simulation;

import org.cloudbus.cloudsim.*;

import java.util.*;

public class CloudletFactory {

    public static List<Cloudlet> create(int brokerId, int count) {

        List<Cloudlet> list = new ArrayList<>();
        UtilizationModel model = new UtilizationModelFull();

        for (int i = 0; i < count; i++) {

            long length = 10000 + i * 5000;

            Cloudlet c = new Cloudlet(
                    i, length, 1,
                    300, 300,
                    model, model, model
            );

            c.setUserId(brokerId);
            list.add(c);
        }

        return list;
    }
}