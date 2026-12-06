package com.igr.dsa.DoublylinkedList.Student;

public class Test {
	public static void main(String[] args) {

		DoublyLinkedList ll= new DoublyLinkedList();
		
		    Student s1 = new Student("Ashu",101,60);
		    Student s2 = new Student("Anil",102,70);
		    Student s3 = new Student("Leo",103,80);
		    Student s4 = new Student("Varsha",104,90);
		    Student s5 = new Student("Garvik",105,100);
		    Student s6 = new Student("Anuja",106,65);
		    Student s7 = new Student("Dusyant",107,100);
		    
		    System.out.println("Insertion at Beginning");
		ll.insertAtBeg(s1);
		ll.insertAtBeg(s2);
		ll.insertAtBeg(s3);
		ll.insertAtBeg(s4);
		ll.insertAtBeg(s5);
		ll.insertAtBeg(s6);
		ll.insertAtBeg(s7);
		
		ll.displayNode();
		System.out.println();
		
		System.out.println("Insertion at Middle");
		ll.insertAtMiddle(3, s6);
		ll.displayNode();
		System.out.println();
		
		System.out.println("Insertion at End");
		ll.insertAtEnd(s3);
		ll.displayNode();
		System.out.println();
		
		System.out.println("Delete at Beginning");
		ll.deleteAtBeg();
		ll.displayNode();
		System.out.println();
		
		System.out.println("Delete at Middle");
		ll.deleteAtMiddle(3);
		ll.displayNode();
		System.out.println();
		
		System.out.println("Delete at End");
		ll.deleteAtEnd();
		ll.displayNode();
		
		System.out.println();
		
		System.out.println("Reverse");
		ll.reverse();
		ll.displayNode();
		System.out.println();
		
		System.out.println("Find student");
		ll.find(s3);

		System.out.println("Find student and delete");
		ll.findDelete(s2);
		ll.displayNode();
		System.out.println();
		
		System.out.println("Find student, not found then insert");
		ll.findNotInListInsert(s7);
		ll.displayNode();
		System.out.println();
	}
		
		

}
