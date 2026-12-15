package test.core.leetcode;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class PascalsTriangle {
 public static int[][] pascalTriangle(int n){
	 int[][] ar = new int[n][n];
	 
	 for(int i=0;i<n;i++){
		 //System.out.println("---------------For i :"+i);
		 for(int j=0;j<i+1;j++){
			 if(j==0 || j==i){
				 ar[i][j] = 1;
			 }else{
					 ar[i][j] = ar[i-1][j-1]+ar[i-1][j];
			 }
		 }
		 System.out.println(Arrays.toString(ar[i]));
		 
	 }
	 
	 return ar;
 }
 
 public static List<List<Integer>> pascalTriangleUsingList(int n){
	 List<List<Integer>> outerList = new ArrayList<List<Integer>>();
	 for(int i=0;i<n;i++){
		 List<Integer> innerList = new ArrayList<>();
		 for(int j=0;j<i+1;j++){
			 if(j==0 || j==i){
				 innerList.add(1);
			 }else{
				 int size = outerList.size();
				 List<Integer> prevList = outerList.get(size-1);
				// System.out.println("prevList :"+prevList);
				 innerList.add(prevList.get(j-1)+prevList.get(j));
					 //ar[i][j] = ar[i-1][j-1]+ar[i-1][j];
			 }
		 }
		 outerList.add(innerList);
		 System.out.println(innerList);
		 
	 }
	 return outerList;
 }
 public static void main(String[] args) {
	// int[][] ar = pascalTriangle(2);
	 List<List<Integer>> outerList = pascalTriangleUsingList(6);
	
 }
}
