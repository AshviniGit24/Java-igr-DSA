package com.igr.dsa.singlyCircularlinkedList.Student;

public class Test {
	public static void main(String[] args) {

		SinglyCircularLinkedList ll = new SinglyCircularLinkedList();

		Student s1 = new Student("Ashu", 101, 60);
		Student s2 = new Student("Anil", 102, 70);
		Student s3 = new Student("Leo", 103, 80);
		Student s4 = new Student("Varsha", 104, 90);
		Student s5 = new Student("Garvik", 105, 100);
		Student s6 = new Student("Anuja", 106, 65);
		Student s7 = new Student("Dusyant", 107, 100);

		ll.insertAtBeg(s1);

		ll.insertAtBeg(s2);
		ll.insertAtBeg(s3);
		ll.insertAtBeg(s4);
		ll.insertAtBeg(s5);
		ll.insertAtBeg(s6);
		ll.insertAtBeg(s7);

		ll.display();
		System.out.println();

		ll.insertAtMiddle(3, s6);
		ll.display();
		System.out.println();

		ll.insertAtEnd(s3);
		ll.display();
		System.out.println();

		ll.deleteAtBeg();
		ll.display();
		System.out.println();

		ll.deleteAtMiddle(3);
		ll.display();
		System.out.println();

		ll.deleteAtEnd();
		ll.display();

		System.out.println();

		ll.find(s3);

		ll.findAndDelete(s1);
		ll.display();
		System.out.println();

		ll.findNotInListInsert(s7);
		ll.display();
		System.out.println();

	}

}
