package test.core.leetcode;

public class MaxSubArrUsingDC {

	public static int maxCrossingSubArr(int[] A,int p,int q,int r){
		System.out.println("MaxCrossingSubArray => P : "+p +", q :"+q+", R :"+r);
		int sumleft = 0;
		int left_sum = Integer.MIN_VALUE;
		//left subarray sum max
		for(int i=q;i>=0;i--){
			sumleft = sumleft + A[i];
			if(sumleft > left_sum)
				left_sum = sumleft;
		}
		
		int sumright = 0;
		int right_sum = Integer.MIN_VALUE;
		for(int i=q+1;i<=r;i++){
			sumright = sumright + A[i];
			if(sumright > right_sum)
				right_sum = sumright;
		}
		
		System.out.println("Math.max("+left_sum+"," +right_sum+"), ("+left_sum +","+right_sum+")"+"  : "+Math.max(Math.max(left_sum, right_sum), left_sum+right_sum));
		return Math.max(Math.max(left_sum, right_sum), left_sum+right_sum);
	}
	
  public static int maxSubArray(int[] A, int p, int r){
	  System.out.println("P : "+p +", R :"+r);
	// base condition
	  if(p == r)
		  return A[p];
	//find mid  
	  int q = (p+r)/2;
	  System.out.println("---------------------"+", Q : "+q );
	 int L = maxSubArray(A, p, q);
	 System.out.println("======================"+", Q : "+q);
	 int R = maxSubArray(A, q+1, r);
	 System.out.println("+++++++++++++++++++++");
	 int C = maxCrossingSubArr(A, p, q, r);
	 return Math.max(Math.max(L, R),C);
  }
  
  public static void main(String[] args) {
	//int[] A = {-1,3,4,-5,9,-2};
	int[] A = {-3,-2,-2,-3};
	System.out.println(maxSubArray(A, 0, A.length-1));
}
}
