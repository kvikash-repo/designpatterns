package test.core.linkedList;

import java.util.Arrays;

public class SinglyLinkedList {

	Node head;
	int size;
	
	 static class Node{
		int d;
		Node next;
		Node(int data){
			this.d = data;
		}
	}

	  void add(SinglyLinkedList list,int data){
		Node new_node = new Node(data);
		new_node.next = null;
		//System.out.println(new_node);
		if(list.head == null){
			list.head = new_node;
			size++;
		}else{ 
			Node last = list.head;
			while(last.next != null ){
				last = last.next;
			}
			last.next = new_node;
			size++;
		}
	}
	 
	  void printList(SinglyLinkedList list){
		 Node last = list.head;
		 int[] listArr = new int[size];
		 int i=0;
		 while(last.next != null){
			 //System.out.println(last.prev+" <-> "+last.d+" <-> "+last.next);
			// System.out.println(last.d);
			 listArr[i] = last.d;
			 i++;
			 last = last.next;
		 }
		 if(last.next == null){
			// System.out.println(last.prev+" <-> "+last.d+" <-> "+last.next);
			 //System.out.println(last.d);
			 listArr[i] = last.d;
			 i++;
		 }
		 
		 System.out.println(Arrays.toString(listArr));
			
	 }
	 
	 void insertAtFirst(SinglyLinkedList list, int data){
		 Node new_node = new Node(data);
		 new_node.next = list.head;
		 list.head = new_node;
		 size++;
	 }
	 
	void insertAtAfter(SinglyLinkedList list,int d, int afterData){
		Node new_node = new Node(d);
		
		if(list.head.next == null){
			new_node.next = null;
			list.head.next = new_node;
			size++;
		}else{
			Node currentNode = list.head;
			while(currentNode.next != null){
				/*Node currentNode = node.next;
				if(currentNode.d == afterData){
					new_node.next = currentNode.next;
					currentNode.next = new_node;
				}*/
				if(currentNode.d == afterData){
					new_node.next = currentNode.next;
					currentNode.next = new_node;
					size++;
					break;
				}
				currentNode = currentNode.next;
				//System.out.println(currentNode.next);
			}
			System.out.println("-----------------------------------");
			if(currentNode.d == afterData && currentNode.next == null){
				new_node.next = null;
				currentNode.next = new_node;
				size++;
			}
		}
	}
	 
	 public static void main(String[] args) {
		 SinglyLinkedList list = new SinglyLinkedList();
		
		list.add(list, 3);
		list.add(list, 6);
		list.add(list, 8);
		System.out.println("Inserted List");
		list.printList(list);
		
		list.insertAtFirst(list, 1);
		System.out.println("List after inserting at first");
		list.printList(list);
		
		list.insertAtAfter(list, 4, 3);
		System.out.println("List after inserting after : "+3);
		list.printList(list);
		
		list.insertAtAfter(list, 9, 8);
		System.out.println("List after inserting after : "+8);
		list.printList(list);
		
		list.insertAtAfter(list, 10, 9);
		System.out.println("List after inserting after : "+9);
		list.printList(list);
		
		list.insertAtAfter(list, 0, 1);
		System.out.println("List after inserting after : "+1);
		list.printList(list);
	}

}
