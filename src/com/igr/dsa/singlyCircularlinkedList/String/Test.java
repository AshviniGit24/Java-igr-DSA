package com.igr.dsa.singlyCircularlinkedList.String;

public class Test {
	public static void main(String[] args) {

		SinglyCircularLinkedList ll = new SinglyCircularLinkedList();

		ll.insertAtBeg("Ashu");
		ll.insertAtBeg("Anil");
		ll.insertAtBeg("Leo");
		ll.insertAtBeg("Palla");
		ll.insertAtBeg("Vivel");

		ll.display();
		System.out.println();

		ll.insertAtEnd("Anshu");
		ll.display();
		System.out.println();

		ll.insertAtMiddle(2, "Garveek");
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
		
		ll.find("Garveek");
		ll.find("Pranali");
		
		
		ll.findAndDelete("Anshu");
		ll.display();
		System.out.println();
		ll.findAndDelete("Pranali");
		ll.display();
		System.out.println();
		
		ll.findNotInListInsert("Pranali");;
		ll.display();
		System.out.println();
		ll.findNotInListInsert("Ashu");;
		ll.display();
		System.out.println();
		
		
	}

}
