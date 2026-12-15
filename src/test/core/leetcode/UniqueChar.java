package test.core.leetcode;

import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;

public class UniqueChar {
	public static void uniquechar(String st) {
		String s = "dddccdbba";
		int l = s.length();
        LinkedHashMap<Character,Integer> map = new LinkedHashMap<Character,Integer>();
        int nri = 0;
        char[] temp = new char[s.length()];
        HashSet<Integer> index = new HashSet<>();
        int j = 0;
        for(int i=0;i<l;i++){
            if(map.containsKey(s.charAt(i))){
              //  indexArray[j++] = map.get(s.charAt(i));
               // indexArray[j++] = i;
            	//System.out.println(i);
            	index.add(map.get(s.charAt(i)));
            	index.add(i);
            }
            map.put(s.charAt(i),i);
        }
        System.out.println("------------------");
        index.stream().forEach(val -> System.out.println(val));
        //System.out.println(Arrays.toString(indexArray));
        for(Integer i:index){
        	System.out.println("-- j :"+j);
        	if(j != i)
        		break;
        	j++;
        	System.out.println("-- j-- :"+j);
        }
        System.out.println("----++++");
        System.out.println(j);
	}
	
    public static int firstUniqChar(String s) {
		int l = s.length();
        
        LinkedHashMap<Character,Integer> map = new LinkedHashMap<Character,Integer>();
        HashSet<Integer> index = new HashSet<>();
        int j = 0;
        for(int i=0;i<l;i++){
            if(map.containsKey(s.charAt(i))){
            	index.add(map.get(s.charAt(i)));
            	index.add(i);
            }
            map.put(s.charAt(i),i);
        }
      System.out.println(Arrays.toString(index.toArray()));
        if(index.size() == 0)
            return 0;
        for(Integer i:index){
        	if(j != i)
        		return j;
            j++;
        }
        if(0<j && j<l)
        	return j;
        return -1;
    }
    
    public static int findFirstUniqChar(String s) {
        HashMap<Character, Integer> count = new HashMap<Character, Integer>();
        int n = s.length();
        // build hash map : character and how often it appears
        for (int i = 0; i < n; i++) {
            char c = s.charAt(i);
            count.put(c, count.getOrDefault(c, 0) + 1);
        }
        
        // find the index
        for (int i = 0; i < n; i++) {
            if (count.get(s.charAt(i)) == 1) 
                return i;
        }
        return -1;
    }
    public static void main(String[] args) {
    	String s = "ab";
    	System.out.println(firstUniqChar(s));
	}
}
