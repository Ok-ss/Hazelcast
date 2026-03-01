package com.apz;

import com.hazelcast.client.HazelcastClient;
import com.hazelcast.core.HazelcastInstance;
import com.hazelcast.map.IMap;

public class ReadValue {
    public static void main(String[] args) {

        HazelcastInstance client = HazelcastClient.newHazelcastClient();

        IMap<String, Integer> map = client.getMap("counter-map");

        Integer value = map.get("key");

        System.out.println("Final value = " + value);

        client.shutdown();
    }
}