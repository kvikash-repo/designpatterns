package test.core.leetcode;

import java.util.Arrays;

//You are given two integer arrays nums1 and nums2, sorted in non-decreasing order, 
//and two integers m and n, representing the number of elements in nums1 and nums2 respectively.
//Merge nums1 and nums2 into a single array sorted in non-decreasing order.

public class MergeSortedArray {

	public static void merge(int[] A,int[] B){
		int sizeA = A.length;
		int sizeB = B.length;
		
		int i = 0, j = 0 , totalLength = sizeA+sizeB;
		int k = 0;
		int[] C = new int[totalLength];
		
		while(i<sizeA && j<sizeB){
			System.out.println("i : "+i+" , j :"+j);
			if(A[i] < B[j]){
				C[k] = A[i];
				i++;
			}else{
				C[k] = B[j];
				j++;
			}
			k++;
		}
		for(int p=i;p<sizeA;p++){
			C[k] = A[p];
			k++;
		}
		for(int p=j;p<sizeB;p++){
			C[k] = B[p];
			k++;
		}
		System.out.println(Arrays.toString(C));
	}
	
	//merge in nums1 array
	public static void mergeToNums1(int[] nums1, int m, int[] nums2, int n) {
		 int i=0, j=0;
	        int nums1Size = nums1.length;
	        while(i<nums1Size && j<n){
	            if(n>0){
	        		 if(nums1[i]<nums2[j] && i<m){
	        			 System.out.println("i : "+i +" , j :"+j);
	                    i++;
	                }else{
	                	System.out.println("nums1Size-n+j-1 :"+(nums1Size-n+j-1));
	                	for(int k=nums1Size-n+j-1;k>=i && m>0 ;k--){
	                        nums1[k+1] = nums1[k];
	                    }
	                    nums1[i] = nums2[j];
	                    i++;
	                    j++;
	                    m++;
	                }   
	            }else{
	                i++;
	            }
	               
	        }
        System.out.println(Arrays.toString(nums1));
    }
	
	public static void main(String[] args) {
		int[] nums1 = {2,0}, nums2 = {1};
		int m = 1,  n = 1;
		//int[] A = {1,2,3,0,0,0};
		//int[] B = {2,5,6};
		//merge(A, B);
		//int[] nums1 = {1,2,3,0,0,0}, nums2={2,5,6};
		//int m = 3, n = 3;
		
		mergeToNums1(nums1, m, nums2, n);
	}
	
}
