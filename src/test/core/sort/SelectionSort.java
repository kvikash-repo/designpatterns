package test.core.sort;

import java.util.Arrays;

public class SelectionSort {

	public static int[] sort(int[] A){
		
		int size = A.length;
		for(int i=0;i<size;i++){
			
			int smallest = A[i];
			int sIndex = i;
			for(int j=i;j<size;j++){
				if(A[j]<smallest){ // find the smallest in the array and get the index
					smallest = A[j];
					sIndex = j;
				}
			}
			//System.out.println(smallest);
			if(smallest<A[i]){//swap
				int temp = A[i];
				A[i] = smallest;
				A[sIndex] = temp;
			}
		}
		return A;
	}
	
	public static void main(String[] args) {
		int nums[] = {9,1,4,2,3,7,5,6};
		System.out.println(Arrays.toString(sort(nums)));
	}
}
