package com.igr.dsa.DoublylinkedList.String;

public class Test {
	public static void main(String[] args) {
		DoublyLinkedList dll = new DoublyLinkedList();
		System.out.println("Insertion at Beginning");
		dll.insertAtBeg("Ashu");
		dll.insertAtBeg("Ashvini");
		dll.insertAtBeg("Palla");
		dll.insertAtBeg("Vivek");
		dll.displayNode();
		System.out.println();
		
		System.out.println("Insertion at End");
		dll.insertAtEnd("Anil");
		dll.displayNode();
		System.out.println();
		
		System.out.println("Insertion at Middle");
		dll.insertAtMiddle(1,"Leo");
		dll.displayNode();
		System.out.println();

		System.out.println("Reverse");
		dll.reverse();

		dll.displayNode();
		System.out.println();

		System.out.println("Delete at Beginning");
		dll.deleteAtBeg();
		dll.deleteAtBeg();
		
		dll.displayNode();
		System.out.println();

		System.out.println("Delete at End");
		dll.deleteAtEnd();
		dll.deleteAtEnd();

		dll.displayNode();
		System.out.println();

		System.out.println("Delete at Middle");

		dll.deleteAtMiddle(1);

		dll.displayNode();
		
		System.out.println();

		System.out.println("Find element in list");

		dll.find("Ashvini");
		dll.find("Anshu");
		System.out.println();

		System.out.println("Find element in list and delete it");

		dll.findDelete("Ashvini");
		dll.displayNode();
		
		System.out.println();

		System.out.println("Find not in list insert");

		dll.findNotInListInsert("Anshu");
		dll.displayNode();
	}
}
