package test.core.leetcode;

import java.util.HashSet;

public class TestDuplicate {
	 public boolean containsDuplicate(int[] nums) {
	       HashSet<Integer> intSet = new HashSet<Integer>();
	           for(int i=0;i<nums.length;i++){
	               if(intSet.contains(nums[i])) return true;
	                   intSet.add(nums[i]);
	           }
	        return false;
	    }
	}
