package test.core.sort;

import java.util.Arrays;

public class InsertionSort {

	public static int[]  sortUsingForLoop(int[] A){
		
		int size = A.length;
		
		for(int i=1;i<size;i++){
			int key = i;
			int curVal = A[i];
			System.out.println("For i = "+i);
			for(int j=i-1;(j>=0 && A[j] > curVal);j--){
				System.out.println(j);
				A[j+1] = A[j];
				key = j;
				
			}
			A[key] = curVal;
			System.out.println(Arrays.toString(A));
		}
		
		System.out.println("================");
		return A;	
	}
	
	public static int[]  sortUsingWhileLoop(int[] A){
		
		int size = A.length;
		
		for(int i=1;i<size;i++){
			System.out.println("For i = "+i);
			
			//int key = i;
			int curVal = A[i];
			int j = i-1;
			
			while(j>=0 && A[j] > curVal){
				A[j+1] = A[j];
				//key = j;
				j--;
			}
			
			//A[key] = curVal;
			A[j+1] = curVal;
			System.out.println(Arrays.toString(A));
		}
		
		System.out.println("================");
		return A;	
	}
	
	public static void main(String[] args) {
		int A[] = {3,4,1,6};
	
		System.out.println(Arrays.toString(sortUsingWhileLoop(A)));
	}
}
