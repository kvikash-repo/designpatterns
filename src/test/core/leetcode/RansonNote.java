package test.core.leetcode;

import java.util.Arrays;

//Given two strings ransomNote and magazine, return true if ransomNote can be constructed from magazine and false otherwise.
public class RansonNote {
	public static boolean canConstruct(String ransomNote, String magazine) {
	       int[] occurences = new int[26]; 
	        
	        for(char rChar : ransomNote.toCharArray()){
	            int preIndex = occurences[rChar - 'a'];
	            System.out.println(rChar+" - "+"a, preIndex : "+preIndex);
	            int index = magazine.indexOf(rChar, preIndex);
	            
	            if(index == -1)
	                return false;
	            
	            occurences[rChar - 'a'] = index + 1;
	            System.out.println(Arrays.toString(occurences));
	        }
	        System.out.println(Arrays.toString(occurences));
	        return true;
	    }
	public static void main(String[] args) {
		int[] occurences = new int[26]; 
		int preIndex = occurences['n' - 'a'];
		//System.out.println('r' - 'a');
		//System.out.println(occurences[17]);
		System.err.println(canConstruct("anagram", "nagaram"));
	}
}
