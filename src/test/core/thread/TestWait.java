package test.core.thread;

public class TestWait {
	public static void main(String[] args) {

		Thread t1 = new Thread(new Runnable() {
			
			@Override
			public void run() {
				System.out.println("T1 : ");
				try {
					wait();
				} catch (InterruptedException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
			}
		});
		
		Thread t2 = new Thread(new Runnable() {
			
			@Override
			public void run() {
				System.out.println("T2 : ");
				notify();
			}
		});
		t1.start();
		t2.start();
		
	}
	
}
