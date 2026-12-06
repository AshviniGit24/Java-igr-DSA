package com.igr.dsa.DoublylinkedList.Integer;

public class Test {
	public static void main(String[] args) {
		DoublyLinkedList ll = new DoublyLinkedList();

		System.out.println("Insertion at Beginning");
		ll.insertAtBeg(50);
		ll.insertAtBeg(20);
		ll.insertAtBeg(10);
		ll.insertAtBeg(80);

		ll.displayNode();
	

		System.out.println();

		System.out.println("Insertion at End");
		ll.insertAtEnd(60);
		ll.insertAtEnd(70);
		ll.insertAtEnd(100);

		ll.displayNode();

		System.out.println();

		System.out.println("Insertion at Middle");
		ll.insertAtMiddle(3, 100);

		ll.displayNode();

		System.out.println();

		System.out.println("Reverse");
		ll.reverse();

		ll.displayNode();
		System.out.println();

		System.out.println("Delete at Beginning");
		ll.deleteAtBeg();
		ll.deleteAtBeg();
		
		ll.displayNode();
		System.out.println();

		System.out.println("Delete at End");
		ll.deleteAtEnd();
		ll.deleteAtEnd();

		ll.displayNode();
		System.out.println();

		System.out.println("Delete at Middle");

		ll.deleteAtMiddle(2);

		ll.displayNode();
		
		System.out.println();

		System.out.println("Find element in list");

		ll.find(50);
		ll.find(10);
		System.out.println();

		System.out.println("Find element in list and delete it");

		ll.findDelete(50);
		ll.displayNode();
		
		System.out.println();

		System.out.println("Find not in list insert");

		ll.findNotInListInsert(55);
		ll.displayNode();


	}
}
