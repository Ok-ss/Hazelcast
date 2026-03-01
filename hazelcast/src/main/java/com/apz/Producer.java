package com.apz;

import com.hazelcast.client.HazelcastClient;
import com.hazelcast.collection.IQueue;
import com.hazelcast.core.HazelcastInstance;

public class Producer {

    public static void main(String[] args) throws Exception {

        HazelcastInstance client = HazelcastClient.newHazelcastClient();
        IQueue<Integer> queue = client.getQueue("my-queue");

        for (int i = 1; i <= 100; i++) {
            queue.put(i);
            System.out.println("Produced: " + i);
        }

        client.shutdown();
    }
}