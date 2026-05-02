package main.simulation;

import org.cloudbus.cloudsim.*;
import org.cloudbus.cloudsim.core.CloudSim;

import java.util.*;

public class SimulationRunner {

    public static void run(String schedulerType) {
        try {
            CloudSim.init(1, Calendar.getInstance(), false); // مهم جدا

            CloudSim.init(1, Calendar.getInstance(), false);

            Datacenter datacenter = DataCenterCreator.create("DC1");

            DatacenterBroker broker = new DatacenterBroker("Broker");
            int brokerId = broker.getId();

            List<Vm> vms = VMFactory.create(brokerId, schedulerType, 4);
            List<Cloudlet> cloudlets = CloudletFactory.create(brokerId, 8);

            broker.submitVmList(vms);
            broker.submitCloudletList(cloudlets);

            CloudSim.startSimulation();
            CloudSim.stopSimulation();

            ResultAnalyzer.print(broker.getCloudletReceivedList(), schedulerType);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}