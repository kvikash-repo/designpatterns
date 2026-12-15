package test.core.thread;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadPoolExecutor;

public class MyThread {
	
	
	public static void main(String[] args) throws InterruptedException {

		/*Thread t = new Thread(new Task());
		t.start();
		System.out.println("Thread Name inside main : "+Thread.currentThread().getName());*/
		
		/*for(int i=0;i<10;i++) {
			Thread t = new Thread(new Task()); // it will create 1000 threads if thousands tasks are there
			t.start(); // start new thread one by one, 
		}*/
		
		//what if 1000 threads are there, we will create thread pool and submits the task to the pool.
		// only 10 threads we will create and each thread picks the task one by one from the blocking queue.
/*		ExecutorService service = Executors.newFixedThreadPool(10); // 
		for(int i=0;i<10;i++) {
			service.execute(new Task()); // use blocking queue inside pool to store the task 
		}	*/							// and handles concurrency
		
		
		// ideal pool size? If 4 cpu cores are there no need to create 10 threads, only 4 thread is enough so 
		// that no other thread shall wait to get its turn to execute.
	/*	int coreCount = Runtime.getRuntime().availableProcessors();
		System.out.println("-------------------- Core count ----- "+coreCount);
		ExecutorService serviceCore = Executors.newFixedThreadPool(coreCount);  
		for(int i=0;i<100;i++) {
			serviceCore.execute(new CpuIntensiveTask()); // use blocking queue inside pool to store the task 
		}	*/	
		
		/** 
		 * Thread Pool Types : 1. FixedThread Pool		2. Cached Thread Pool
		 * 					   3. Scheduled Thread pool 4. Single Thread Executor
		 * 
		 * How to decide pool size ?
		 * 	
		 * Task Type		- 	Ideal Pool size		-	Consideration
		 * -----------			---------------			-------------
		 * 1. CPU Intensive		CPU core count			How many other applications(or other executors)
		 * 												are running on the same CPU
		 * 2. IO Intensive		High					- Exact number depends on rate of task submissions 
		 * 												  and average task wait time.
		 * 												- Too many threads will increase memory consumption too.
		 * 
		 */
		System.out.println("Thread Name inside main : "+Thread.currentThread().getName());
		Thread t1 = new Thread(new CpuIntensiveTask());
		t1.start();
		t1.wait(10000);
		Thread t2 = new Thread(new Task());
		t2.start();
		
	}
	
	static class CpuIntensiveTask implements Runnable{

		@Override
		public void run() {
			System.out.println("Cpu task Thread name : "+Thread.currentThread().getName());
			
		}
		
	}
	
	static class Task implements Runnable{

		@Override
		public void run() {
			System.out.println("Thread Name : "+Thread.currentThread().getName());
			
		}
		
	}
}
