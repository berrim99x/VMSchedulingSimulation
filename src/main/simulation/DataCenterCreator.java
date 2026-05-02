package main.simulation;

import org.cloudbus.cloudsim.*;
import org.cloudbus.cloudsim.provisioners.*;

import java.util.*;

public class DataCenterCreator {

    public static Datacenter create(String name) throws Exception {

        List<Host> hosts = new ArrayList<>();

        List<Pe> peList = new ArrayList<>();

        for (int i = 0; i < 4; i++) {
            peList.add(new Pe(i, new PeProvisionerSimple(10000)));
        }

        hosts.add(new Host(
                0,
                new RamProvisionerSimple(16384),
                new BwProvisionerSimple(100000),
                1000000,
                peList,
                new VmSchedulerTimeShared(peList)
        ));

        DatacenterCharacteristics characteristics = new DatacenterCharacteristics(
                "x86", "Linux", "Xen",
                hosts, 10.0, 3.0, 0.05, 0.001, 0.0
        );

        return new Datacenter(name, characteristics,
                new VmAllocationPolicySimple(hosts),
                new ArrayList<>(), 0);
    }
}