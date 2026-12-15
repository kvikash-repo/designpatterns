package test.core.leetcode;

import java.util.Arrays;
import java.util.HashMap;

//Given an array of integers nums and an integer target, return indices of the two numbers such that they add up to target.
//You may assume that each input would have exactly one solution, and you may not use the same element twice.
//You can return the answer in any order.

public class TwoSum {

	public static int[] findIndex(int[] A, int target){
		int size = A.length;
		for(int i=0;i<size-1;i++){
			
			for(int j=i+1;j<size;j++){
				if(A[i]+A[j] == target)
					return new int[]{i,j};
			}
			
		}
		return new int[]{};
	}
	
	public static int[] findIndexSumUsingHashMap(int[] A, int target){
		int size = A.length;
		HashMap<Integer, Integer> mapValue = new HashMap<>(size);
		
		for(int i=0;i<size;i++){
			if(mapValue.containsKey(target-A[i]))
				return new int[]{mapValue.get(target-A[i]),i};
			mapValue.put(A[i], i);
		}
		
		return new int[]{};
	}
	
	public static void main(String[] args) {
		//int[] A = {2,7,11,15};
		//int[] A = {3,2,4};
		int[] A = {2,3,3,4,1,5};
		//System.out.println(Arrays.toString(findIndex(A,6)));
		System.out.println(Arrays.toString(findIndexSumUsingHashMap(A,5)));
	}
	
}
