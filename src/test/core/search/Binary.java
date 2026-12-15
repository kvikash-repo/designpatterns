package test.core.search;

public class Binary {

	public static int searchUsingIteration(int[] A , int x){
		
		int low = 0;
		int high = A.length-1;
		int mid = (low + high)/2;
		while(low<=high){
			System.out.println("mid :"+mid);
			 if(x == A[mid])
					return mid;
			if(x>A[mid])
					low = mid+1;
			else
					high = mid-1;
			
			System.out.println("low : "+low+" , high :"+high);
			 mid = (low + high)/2;
		}
		
		
		
		return mid;
	}
	
	public static void main(String[] args) {
		int[] A = {2,3,6,7,9};
		System.out.println(searchUsingIteration(A, 2));
	}
}
