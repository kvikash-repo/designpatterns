package test.core.stack;

import java.util.Arrays;
import java.util.stream.IntStream;
import java.util.stream.Stream;

public class MyStack {
	
	private static int maxSize = 5;
	private static int stackSize = 0;
	private static int[] stackArray = new int[maxSize];
	
	public static void push(int data) {
		if(!isStackFull()) {
			stackArray[stackSize] = data;
			stackSize++;
		}else {
			System.out.println("Stack size is full");
		}
	}
	
	public static int pop() {
		if(isStackEmpty()) {
			System.out.println("Stack is empty");
		}else {
			int data = stackArray[stackSize-1];
				stackSize--;
			return data;
			
		}
		return 0;
	}
	
	private static boolean isStackFull() {
		if(stackSize == maxSize)
		return true;
		else
		return false;
	}
	
	private static boolean isStackEmpty() {
		if(stackSize == 0){
			return true;
		}else {
			return false;
		}
	}
	
	public static void main(String[] args) {
	/*	MyStack stack = new MyStack();
		stack.push(3);
		stack.push(4);
		stack.push(2);
		stack.push(6);
		stack.push(1);
		stack.push(8);
		System.out.println(Arrays.toString(stackArray));
		System.out.println("Element popped : "+stack.pop());
		System.out.println(Arrays.toString(stackArray));
		stack.push(8);
		System.out.println(Arrays.toString(stackArray));*/
		IntStream.range(1, 100).forEach(n ->{
		 int num =	(n%3 == 0 && n%5 == 0)?35:(n%3 == 0 ? 3: (n%5 == 0 ? 5:n));
		 
		 if(num == 3) System.out.println("fizz");
		 else if(num == 5) System.out.println("buzz");
		 else if(num == 35) System.out.println("fizzBuzz");
		 else System.out.println(n);
		});
		
		
		
	}
	
	
}
