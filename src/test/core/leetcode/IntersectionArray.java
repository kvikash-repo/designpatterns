package test.core.leetcode;

import java.util.Arrays;
import java.util.HashMap;

public class IntersectionArray {
	public static int[] intersectArr(int[] nums1,int[] nums2){
		 int size1 = nums1.length;
		 int size2 = nums2.length;
	        int i = 0;
	        HashMap<Integer,Integer> map = new HashMap<Integer,Integer>(size2);
	        while(i<size1){
	            for(int j=0;j<size2;j++){
	                if(nums1[i] == nums2[j]){
	                    if(!map.containsKey(j)){
	                        map.put(j,i); 
	                        break;
	                    }
	                }
	            }
	            i++;
	        }
	        map.forEach((k,v)-> System.out.println("Key : "+k+" , Value : "+v));
	        int[] intersection = new int[map.size()];
	        int k = 0;
	        for(Integer key: map.keySet()){
	        	intersection[k] = nums2[key];
	        	k++;
	        }
		
		return intersection;
	}
	
	public static void main(String[] args) {
		int[] nums1 = {4,9,5}, nums2 = {9,4,9,8,4};
		System.out.println(Arrays.toString(intersectArr(nums1, nums2)));
	}
}
