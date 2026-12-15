package test.core.leetcode;

//Kadane's Algorithm
public class TestMaxSubArray {
	
	//will return postitive max contiguous array sum
	public static int maxSubArray(int[] A){
		int max_so_far = 0, max_ending_here = 0;
		
		for(int i=0;i<A.length;i++){
			max_ending_here = max_ending_here + A[i];
			if(max_ending_here < 0)
				max_ending_here = 0;
			if(max_ending_here > max_so_far)
				max_so_far = max_ending_here;
		}
		
		return max_so_far;
	}
	
	public static void main(String[] args) {
		int A[] = {-2,-3,4,-1,-2,1,5,-3};
	
		System.out.println(maxSubArray(A));
	}
}
