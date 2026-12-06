package com.igr.dsa.singlylinkedList.Integer;

public class Test {
	public static void main(String[] args) {
		LinkedList ll = new LinkedList();
		ll.insertAtBeg(30);
		ll.insertAtBeg(100);
		ll.insertAtBeg(60);
		ll.insertAtBeg(3000);
		ll.insertAtBeg(20);

		ll.display();
		System.out.println();

		ll.insertAtEnd(600);
		ll.insertAtEnd(700);

		ll.display();
		System.out.println();

		ll.insertInMiddle(3, 10);

		ll.display();
		System.out.println();

		ll.deleteAtBeg();
		ll.deleteAtBeg();

		ll.display();
		System.out.println();

		ll.deleteAtMiddle(2);

		ll.display();
		System.out.println();

		ll.deleteAtEnd();

		ll.display();
		System.out.println();

		ll.reverse();

		ll.display();
		System.out.println();

		ll.find(10);
		ll.find(60);
		ll.find(10000);

		ll.display();
		System.out.println();

		ll.findDelete(30);
		ll.display();
		System.out.println();
		
		ll.findDelete(555);

		ll.display();
		System.out.println();
		
		
		ll.findNotInListInsert(400);
		
		
		ll.findNotInListInsert(600);
		ll.display();

	}
}
