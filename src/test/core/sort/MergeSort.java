package test.core.sort;

import java.util.Arrays;

public class MergeSort {

	public static int[] sort(int[] A){
		int size = A.length;
		
		if(size<2){
			return A;
		}
			
		
		int mid = size/2;
		
		int[] L = new int[mid];
		int[] R = new int[size-mid];
		int ri = 0;
		for(int i=0;i<mid;i++){
			L[i] = A[i];
		}
		System.out.println("Left Array :"+Arrays.toString(L));
		
		for(int j=mid;j<size;j++){
			R[ri] = A[j];
			ri++;
		}
		System.out.println("Right Array : "+Arrays.toString(R));
		sort(L);
		sort(R);
		
		Merge(L,R,A);
		return A;
		
	}
	
	
	public static void Merge(int A[],int B[],int C[]){ // if both the array is already sorted.
		int m = A.length,n = B.length;
		int i = 0, j=0, k=0;
		while(i<m && j <n){
			if(A[i]<B[j]){
				C[k++] = A[i++];
			}else{
				C[k++] = B[j++];
			}
		}
		while(i<m){
			C[k++] = A[i];
			i++;
		}
		while(j<n){
			C[k++] = B[j];
			j++;
		}
		
		System.out.println("---Merge--- :"+ Arrays.toString(C));
	}
	
	public static void main(String[] args) {
		int[] A = {4,2,6,8,1,10,3,5,12,11};
		/*TestMergeSort tm = new TestMergeSort();
		tm.MergeSort(A);*/
		System.out.println(Arrays.toString(sort(A)));
		
	}
}
