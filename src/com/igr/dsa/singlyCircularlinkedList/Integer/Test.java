package com.igr.dsa.singlyCircularlinkedList.Integer;

public class Test {
	public static void main(String[] args) {

		SinglyCircularLinkedList ll = new SinglyCircularLinkedList();

		ll.insertAtBeg(50);
		ll.insertAtBeg(60);
		ll.insertAtBeg(10);
		ll.insertAtBeg(30);
		ll.insertAtBeg(80);

		ll.display();
		System.out.println();

		ll.insertAtEnd(100);
		ll.display();
		System.out.println();

		ll.insertAtMiddle(2, 5);
		ll.display();
		System.out.println();

		ll.deleteAtBeg();
		ll.display();
		System.out.println();
		
		ll.deleteAtEnd();
		ll.display();
		System.out.println();
		
		ll.deleteAtMiddle(3);
		ll.display();
		System.out.println();
		
		ll.find(50);
		ll.find(51);
		
		
		ll.findAndDelete(50);
		ll.display();
		System.out.println();
		ll.findAndDelete(51);
		ll.display();
		System.out.println();
		
		ll.findNotInListInsert(20);;
		ll.display();
		System.out.println();
		ll.findNotInListInsert(10);;
		ll.display();
		System.out.println();
		
		
	}

}
