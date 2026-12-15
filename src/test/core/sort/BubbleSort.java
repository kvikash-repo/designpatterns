package test.core.sort;

import java.util.Arrays;

// in ascending order
public class BubbleSort {

	public static int[] sort(int[] A){
		int size = A.length;
		for(int i=0;i<size-1;i++){
			boolean swapped = false;
			for(int j=0;j<size-1;j++){
				if(A[j+1]<A[j]){ // if next adjacent element is smaller swap it to previous. 
					int temp = A[j];
					A[j] = A[j+1];
					A[j+1] = temp;
					swapped = true;
				}
				System.out.println("Pass "+(i+1)+" :"+ Arrays.toString(A));
			}
			if(swapped == false) // bubble sort is optimized. If no swap is done no need to iterate further.
				break;
		}
		
		return A;
	}
	
	public static void main(String[] args) {
		//int[] nums = {6,5,4,3,2,1};
		int[] nums = {5,1,4,2,8};
		System.out.println("===========================");
		System.out.println(Arrays.toString(sort(nums)));
	}
	
}
