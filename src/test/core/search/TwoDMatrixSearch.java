package test.core.search;

public class TwoDMatrixSearch {
	public static boolean search2D(int[][] A,int x){
		int m = A.length;
		int n = A[0].length;
		
		for(int i=0;i<m;i++){
			System.out.println(A[i][n-1]);
			if(x == A[i][n-1])
				return true;
			if(x<A[i][n-1]){
				System.out.println(x + " < "+A[i][n-1]);
				int l = 0;
				int h = n-1;
				while(l<=h){
					int mid = (l+h)/2;
					System.out.println("l :"+l+", h :"+h+", mid :"+mid);
					if(A[i][mid] == x)
						return true;
					if(x>A[i][mid])
						l = mid+1;
					else
						h = mid-1;
				}
			}
		}
		return false;
	}
	public static void main(String[] args) {
		 int[][] A = new int[][] {
		        new int[] {  1,  3,  5,  7 },
		        new int[] { 10, 11, 16, 20 },
		        new int[] { 23, 30, 34, 60 }
		    };
		 System.out.println(search2D(A, 10));
	}
}
