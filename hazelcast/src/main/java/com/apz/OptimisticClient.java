package com.apz;

import com.hazelcast.client.HazelcastClient;
import com.hazelcast.core.HazelcastInstance;
import com.hazelcast.map.IMap;

public class OptimisticClient {

    public static void main(String[] args) {

        HazelcastInstance client = HazelcastClient.newHazelcastClient();
        IMap<String, Integer> map = client.getMap("counter-map");

        map.putIfAbsent("key", 0);

        for (int k = 0; k < 10_000; k++) {

            boolean updated = false;

            while (!updated) {
                Integer oldValue = map.get("key");
                Integer newValue = oldValue + 1;

                updated = map.replace("key", oldValue, newValue);
            }
        }
        
        client.shutdown();
    }
}