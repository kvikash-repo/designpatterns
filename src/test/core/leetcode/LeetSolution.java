package test.core.leetcode;

public class LeetSolution {
	
	    public static void main(String[] args) {
	    	//int[] nums = {-1,3,4};
	    	int[] nums = {-3,-2,-2,-3};
	       System.out.println(computeMaxSubArray(nums,0,nums.length-1));
	    }
	    
	    public static int computeMaxSubArray(int[] A,int p, int r){
	        if(p == r)
	            return A[p];
	        int q = (p+r)/2;
	        
	        int L = computeMaxSubArray(A,p,q);
	        int R = computeMaxSubArray(A,q+1,r);
	        int C = maxSubCrossingArray(A,p,q,r);
	        
	        if(L>R && L>C)
	            return L;
	        else if(R>L && R>C)
	            return R;
	        else return C;
	       // return Math.max((Math.max(L, R)),C);
	    }
	    
	    public static int maxSubCrossingArray(int[] A,int p, int q, int r){
	        int sumLeft = 0;
	        int Left_sum = Integer.MIN_VALUE;
	        for(int i=q;i>=0;i--){
	            sumLeft = sumLeft + A[i];
	            if(sumLeft > Left_sum)
	                Left_sum = sumLeft;
	        }
	        
	        int sumRight = 0;
	        int Right_sum = Integer.MIN_VALUE;
	        for(int j=q+1;j<=r;j++){
	            sumRight = sumRight + A[j];
	            if(sumRight > Right_sum)
	                Right_sum = sumRight;
	        }
	        
	        int LRSum = Left_sum+Right_sum;
	        if(Left_sum > Right_sum && Left_sum > LRSum)
	            return Left_sum;
	        else if(Right_sum > Left_sum && Right_sum > LRSum)
	            return Right_sum;
	        else return LRSum;        
	       // return Math.max((Math.max(Left_sum, Right_sum)),Left_sum+Right_sum);
	    }
	
}
