# ☁️ VM Scheduling Simulation using CloudSim

## 👤 Author

**Abdelhakim Berrim**

---

## 📌 Project Overview

This project presents a simulation and comparison of **Virtual Machine (VM) scheduling algorithms** in cloud computing environments using the CloudSim framework.

The goal is to evaluate how different scheduling strategies affect task execution, resource utilization, and system performance.

---

## 🎯 Objectives

* Simulate cloud computing environment using CloudSim
* Implement and compare VM scheduling algorithms
* Analyze performance metrics such as:

    * Execution Time
    * Waiting Time
    * Resource Utilization
* Provide insights into scheduling efficiency

---

## ⚙️ Technologies Used

* ☕ Java (JDK 8/11)
* ☁️ CloudSim
* 🧠 Object-Oriented Design

---

## 🧱 Project Structure

```
VMSchedulingSimulation
│
├── src/main/simulation
│   ├── MainSimulation.java
│   ├── SimulationRunner.java
│   ├── VMFactory.java
│   ├── CloudletFactory.java
│   ├── DataCenterCreator.java
│   └── ResultAnalyzer.java
│
└── results
```

---

## 🚀 Implemented Algorithms

### 1️⃣ TimeShared Scheduling

* Shares CPU time among multiple VMs
* Allows concurrent execution
* Better responsiveness

### 2️⃣ SpaceShared Scheduling

* Allocates CPU exclusively to one VM at a time
* Tasks are executed sequentially
* Reduces contention but may increase waiting time

---

## 🖥️ Simulation Setup

* Number of VMs: **4**
* Number of Cloudlets: **8**
* VM MIPS: **2000**
* Host RAM: **16 GB**
* Scheduling Policy: TimeShared / SpaceShared

---

## 📊 Performance Metrics

The simulation evaluates:

* ⏱️ **Execution Time**
* ⌛ **Waiting Time**
* 📈 **Overall System Performance**

---

## 📋 Sample Output

```
Cloudlet | VM | Start Time | Finish Time
----------------------------------------
0        | 1  | 0.00       | 5.00
1        | 0  | 0.00       | 6.50
...

Average Execution Time: X.XX
Average Waiting Time: X.XX
```

---

## 📈 Results & Analysis

* **TimeShared** provides better responsiveness due to parallel execution
* **SpaceShared** ensures dedicated resources but may increase waiting time
* Trade-off exists between fairness and performance

---

## 🧠 Key Insights

* Scheduling strategy significantly impacts system efficiency
* Parallelism improves throughput but may increase overhead
* Proper VM allocation enhances performance

---

## ▶️ How to Run

1. Open project in IntelliJ IDEA
2. Add CloudSim JARs to dependencies
3. Run:

```
MainSimulation.java
```

4. View results in the console

---

## 📌 Future Improvements

* Implement custom scheduling algorithm
* Export results to CSV for visualization
* Integrate with Python (matplotlib) for graphs
* Use CloudSim Plus for advanced features

---

## 📚 References

* CloudSim Documentation
* Cloud Computing Scheduling Research Papers

---

## 🏁 Conclusion

This project demonstrates how VM scheduling algorithms influence cloud system performance and highlights the importance of selecting appropriate strategies for efficient resource management.

---

 *Developed by Abdelhakim Berrim*
