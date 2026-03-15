package main;

import java.util.LinkedList;
import java.util.Queue;

public class ThreadHandler {

	int capacity;

	ThreadHandler(int capacity) {
		this.capacity = capacity; // 10
	}

	Queue<Integer> sharedMemory = new LinkedList<>();

	public void createThread() {

		Thread producerThread = new Thread(() -> {
			try {
				for (int i = 1; i <= 20; i++) { //loop runs 20 times to simulate queue full scenario
					produce(i);
					Thread.sleep(100); //sleeping less than consumer to ensure more values are produced than consumed
				}
			} catch (InterruptedException e) {
			}
		});

		Thread consumerThread = new Thread(() -> {
			try {
				for (int i = 1; i <= 10; i++) {
					consume();
					Thread.sleep(250);	//sleeping more than producer to ensure less values are consumed than produced 
				}
			} catch (InterruptedException e) {
			}
		});

		producerThread.start();
		consumerThread.start();

	}

	public synchronized void produce(int value) {
		try {
			while (sharedMemory.size() == capacity) {
				System.out.println("producer thread waiting as queue is full");
				wait();	//wait until queue is empty to produce more values
			}
		} catch (InterruptedException e) {
			System.out.println("Thread got interrupted");
		}
		sharedMemory.add(value);
		System.out.println("Produced value: " + value);
		notifyAll();
	}

	public synchronized void consume() {
		try {
			while (sharedMemory.isEmpty()) {
				System.out.println("consumer thread waiting as queue is empty");
				wait(); //wait until values are not produced 
			}
		} catch (InterruptedException e) {
			System.out.println("Thread got interrupted");
		}
		int value = sharedMemory.poll();
		System.out.println("Consumed value: " + value);
		notifyAll();	//notify waiting thread(producer) after consuming 
	}

}

//Increase the sleeping time of threads as required to check the behavior of producer/consumer thread

