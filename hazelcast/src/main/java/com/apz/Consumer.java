package com.apz;

import com.hazelcast.client.HazelcastClient;
import com.hazelcast.collection.IQueue;
import com.hazelcast.core.HazelcastInstance;

public class Consumer {

    public static void main(String[] args) throws Exception {

        HazelcastInstance client = HazelcastClient.newHazelcastClient();
        IQueue<Integer> queue = client.getQueue("my-queue");

        while (true) {
            Integer value = queue.take();
            System.out.println(Thread.currentThread().getName() + " got: " + value);
        }
    }
}