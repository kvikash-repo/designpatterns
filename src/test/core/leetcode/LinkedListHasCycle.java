package test.core.leetcode;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class LinkedListHasCycle {
	
	ListNode head;
	int size;
	
	class ListNode {
		      int val;
		      ListNode next;
		      ListNode(int x) {
		          val = x;
		          next = null;
		      }
			public ListNode(int val, ListNode next) {
				this.val = val;
				this.next = next;
			}
		  }
	
	void add(LinkedListHasCycle list, int d){
		ListNode new_node = new ListNode(d);
		if(list.head == null){
			list.head = new_node;
			size++;
		}else{
			ListNode last = list.head;
			while(last.next != null){
				last = last.next;
			}
			last.next = new_node;
			size++;
		}
	}
	
	void printList(LinkedListHasCycle list){
		int[] listArray = new int[size];
		ListNode last = list.head;
		System.out.println("Total size : "+size);
		for(int i=0;i<size;i++){
			listArray[i] = last.val;
			last = last.next;
		}
		System.out.println(Arrays.toString(listArray));
	}
	
	boolean checkCycle(ListNode head){
		HashMap<ListNode, Integer> nodeMap = new HashMap<>();
		int pos = 0;
		//nodeMap.put(head, pos);
		ListNode last = head;
		while(last.next != null){
			nodeMap.put(last, pos++);
			System.out.println("node :"+last.val);
			last = last.next;
		}
		System.out.println("Last node :"+last.val);
		System.out.println("Has cycle :"+nodeMap.containsKey(last));
		return false;
	}
	
	static boolean floydsAlgoCheckCycle(LinkedListHasCycle list){
		ListNode slowNode = list.head;
		ListNode fastNode = list.head;
		
		while(fastNode != null &&  fastNode != fastNode.next){
			slowNode = slowNode.next;
			fastNode = fastNode.next.next;
			
			if(slowNode == fastNode)
				return true;
		}
		
		return false;
	}
	
	static void mergeTwoLists(LinkedListHasCycle list1, LinkedListHasCycle list2){
		ListNode n1 = list1.head;
		ListNode n2 = list2.head;
		LinkedListHasCycle list3 = new LinkedListHasCycle();
		
		while(n1 != null && n2 != null){
			if(n1.val<=n2.val){
				list3.add(list3, n1.val);
				n1 = n1.next;
			}else{
				list3.add(list3, n2.val);
				n2 = n2.next;
			}
		}
		
		while(n1 != null){
			list3.add(list3, n1.val);
			n1 = n1.next;
		}
		while(n2 != null){
			list3.add(list3, n2.val);
			n2 = n2.next;
		}
	
		System.out.println("Merged List ----");
		list3.printList(list3);
		
	}
	
	 public static ListNode mergeTwoLists(ListNode node1, ListNode node2) {
	        ListNode head = null;
	        System.out.println("1");
	        LinkedListHasCycle link = new LinkedListHasCycle();
	        while(node1 != null && node2 != null){
	        	System.out.println("Node values : Node1 - "+node1.val+", Node2 - "+node2.val);
	        	if(node1.val <= node2.val){
	        		System.out.println("Head : "+head+" - "+node1.val);
	        		head = add(head, link.new ListNode(node1.val,null));
	        		node1 = node1.next;
	        	}else{
	        		System.out.println("Head : "+head+" - "+node2.val);
	        		head = add(head, link.new ListNode(node2.val,null));
	        		node2  = node2.next;
	        	}
	        }
	        System.out.println("4");
	        while(node1 != null){
	        	head = add(head, link.new ListNode(node1.val,null));
	        	node1 = node1.next;
	        }
	        System.out.println("5");
	        while(node2 != null){
	        	head = add(head, link.new ListNode(node2.val,null));
	        	node2 = node2.next;
	        }
	        
	        return head;
	    }
	    
	    public static ListNode add(ListNode last, ListNode curNode){
	    	ListNode head = null;
	    	if(last == null){
	        	head = curNode;
	        }else{
	        	head = last;
	        	while(last.next != null){
		            last = last.next;
		        }
		        last.next = curNode;
	        }

	    	return head;
	    }
	    
	    
	    public static ListNode removeElements(ListNode head, int val) {
	    	ListNode c1 = head;
	    	if(c1 == null)
	    		return c1;
	    	ListNode c2 = head.next;
	    	
	    	while(c2 != null && c1.next != null){
	    		if(c2.val == val){
	    			c1.next = c2.next;
	    			c2 = c2.next;
	    		}else{
	    			c1 = c1.next;
	    			c2 = c2.next;
	    		}
	    	}
	    	if(head.val == val){
	    		head = head.next;
	    	}
	    	return head;
	    }
	    
	 public static ListNode reverseList(ListNode node){
		 ListNode current = node;
		 ListNode prev = null;
		 while(current != null){
			 ListNode nextNode = current.next;
			 current.next = prev;
			 prev = current;
			 current = nextNode;
		 }
		 return prev;
	 }
	 
	 public static ListNode findMiddle(ListNode node){
		 ListNode slow = node;
		 ListNode fast = node;
		 while(fast != null && fast.next != null){
			 slow = slow.next;
			 fast = fast.next.next;
		 }
		 return slow;
	 }
	 
	 
	 
	 
	 
	 
	 
	 
	 
	 
	public static boolean checkPalindrome(ListNode node){
		boolean isPalindrome = true;
		// 1. Find the middle
		ListNode slow = node;
		ListNode fast = node;
		while(fast != null && fast.next != null){
			slow = slow.next;
			fast = fast.next.next;
		}
		
		// 2. Reverse the node from middle
		// slow is the head of the middle node
		ListNode current = slow;
		ListNode prev = null;
		while(current != null){
			ListNode nextNode = current.next;
			current.next = prev;
			prev = current;
			current = nextNode;
		}
		// 3. Compare both list for equal 
		//prev is the head node after reversal
		while(node != null && prev != null){
			if(node.val == prev.val){
				node = node.next;
				prev = prev.next;
			}else{
				return false;
			}
		}
		return isPalindrome;
	}
	    
	static ListNode removeDuplicates(ListNode node){
		Map<Integer,List<ListNode>> map = new HashMap<>();
		
		ListNode current = node;
		ListNode prev = null;
		while(current != null){
			if(map.containsKey(current.val)){
				List<ListNode> nList = map.get(current.val);
				if(nList.get(0) == null){
					prev.next = current.next;
					node = node.next;
				}
				else if(nList.get(1) == null){
					current.next = null;
				}else{
					nList.get(0).next = nList.get(1);
					prev.next = current.next;
				}
				
			}
			
				List<ListNode> nodeList = new ArrayList<ListNode>();
				nodeList.add(prev);
				nodeList.add(current.next);
				map.put(current.val, nodeList);
			prev = current;
			current = current.next;
		}
		return node;
	}
	
	public static void main(String[] args) {
		LinkedListHasCycle list1 = new LinkedListHasCycle();
		//list1.add(list1, 4);
		//list1.add(list1, 2);
		list1.add(list1, 1);
		list1.add(list1, 2);
		list1.add(list1, 2);
		list1.add(list1, 2);
		list1.add(list1, 3);
		
		list1.printList(list1);
		//list.checkCycle(list.head);
		//System.out.println(list.floydsAlgoCheckCycle(list));
		/*LinkedListHasCycle list2 = new LinkedListHasCycle();
		list2.add(list2, 0);
		list2.add(list2, 3);
		list2.add(list2, 4);
		
		list2.printList(list2);*/
		//mergeTwoLists(list1, list2);
		
		/*ListNode node = mergeTwoLists(list1.head, list2.head);
		System.out.println("After Merging the list-----------");
		if(node.next == null)
			System.out.println(node.val);
		while(node.next != null){
			System.out.println(node.val);
			node = node.next;
			if(node.next == null)11
				System.out.println(node.val);
		}*/
		//ListNode node = removeElements(list1.head, 4);
		
		//System.out.println(checkPalindrome(list1.head));
		//ListNode node = findMiddle(list1.head);
		ListNode node = removeDuplicates(list1.head);
		if(node.next == null)
			System.out.println(node.val);
		while(node.next != null){
			System.out.println(node.val);
			node = node.next;
			if(node.next == null)
				System.out.println(node.val);
		}
	}
}
