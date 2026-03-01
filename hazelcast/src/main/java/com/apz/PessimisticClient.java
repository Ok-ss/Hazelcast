package com.apz;

import com.hazelcast.client.HazelcastClient;
import com.hazelcast.core.HazelcastInstance;
import com.hazelcast.map.IMap;

public class PessimisticClient {

    public static void main(String[] args) throws Exception {

        HazelcastInstance client = HazelcastClient.newHazelcastClient();
        IMap<String, Integer> map = client.getMap("counter-map");

        map.putIfAbsent("key", 0);

        for (int k = 0; k < 10_000; k++) {

            map.lock("key");

            try {
                Integer value = map.get("key");
                value++;
                map.put("key", value);
            } finally {
                map.unlock("key");
            }
        }

        client.shutdown();
    }
}