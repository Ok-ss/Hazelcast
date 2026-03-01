package com.apz;

import com.hazelcast.config.Config;
import com.hazelcast.config.QueueConfig;
import com.hazelcast.core.Hazelcast;
import com.hazelcast.core.HazelcastInstance;
import com.hazelcast.map.IMap;

public class HazelcastNode {
    public static void main(String[] args) {

        Config config = new Config();

        // UNCOMMENT FOR DISTRIBUTED MAP CONFIGURATION
        // MapConfig mapConfig = new MapConfig("my-distributed-map");
        // mapConfig.setBackupCount(2);
        // config.addMapConfig(mapConfig);

        // UNCOMMENT FOR DISTRIBUTED QUEUE CONFIGURATION
        QueueConfig qc = new QueueConfig("my-queue");
        qc.setMaxSize(10);
        config.addQueueConfig(qc);


        
        HazelcastInstance hz = Hazelcast.newHazelcastInstance(config);

        IMap<Integer, String> map = hz.getMap("my-distributed-map");

        if (map.isEmpty()) {
            System.out.println("Adding 1000 values...");
            for (int i = 0; i < 1000; i++) {
                map.put(i, "Value-" + i);
            }
        }

        System.out.println("Node is up. Nodes in cluster: " 
                            + hz.getCluster().getMembers().size());
    }
}