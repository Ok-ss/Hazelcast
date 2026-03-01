package com.apz;

import com.hazelcast.client.HazelcastClient;
import com.hazelcast.client.config.ClientConfig;
import com.hazelcast.core.HazelcastInstance;
import com.hazelcast.map.IMap;

public class HazelcastClientApp {

    public static void main(String[] args) {

        ClientConfig config = new ClientConfig();
        HazelcastInstance client = HazelcastClient.newHazelcastClient(config);

        IMap<String, Integer> map = client.getMap("test-map");

        map.clear();

        map.putIfAbsent("key", 0);

        for (int k = 0; k < 10_000; k++) {
            Integer value = map.get("key");
            value++;
            map.put("key", value);
        }

        System.out.println("Client finished");

        client.shutdown();
    }
}