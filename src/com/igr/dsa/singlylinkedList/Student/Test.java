package com.igr.dsa.singlylinkedList.Student;

public class Test {
	public static void main(String[] args) {

		LinkedList ll= new LinkedList();
		
		    Student s1 = new Student("Ashu",101,60);
		    Student s2 = new Student("Anil",102,70);
		    Student s3 = new Student("Leo",103,80);
		    Student s4 = new Student("Varsha",104,90);
		    Student s5 = new Student("Garvik",105,100);
		    Student s6 = new Student("Anuja",106,65);
		    Student s7 = new Student("Dusyant",107,100);
		
		ll.insertAtBeg(s1);
		ll.insertAtBeg(s2);
		
		ll.insertAtBeg(s4);
		ll.insertAtBeg(s5);
		
		ll.display();
		System.out.println();
		
		ll.insertAtMidle(3, s6);
		ll.display();
		System.out.println();
		
		ll.insertAtEnd(s3);
		ll.display();
		System.out.println();
		
		ll.deletAtBeg();
		ll.display();
		System.out.println();
		
		ll.deleatAtMiddle(3);
		ll.display();
		System.out.println();
		
		ll.deleteAtEnd();
		ll.display();
		
		System.out.println();
		
		
		ll.reverse();
		ll.display();
		System.out.println();
		
		ll.find(s3);

		
		ll.findDelete(s1);
		ll.display();
		System.out.println();
		
		ll.findNotInListInsert(s7);
		ll.display();
		System.out.println();
	}
		
		

}
