package com.igr.dsa.singlyCircularlinkedList.Student;

public class SinglyCircularLinkedList {
	SCLLNode head;

	void insertAtBeg(Student data) {
		SCLLNode naya = new SCLLNode();
		naya.data = data;

		if (head == null) {
			naya.next = naya; // 1st element point back to itself self circular hot ahe
			head = naya;
			return;
		}

		SCLLNode visitor = head;

		while (visitor.next != head) { // hi condition last elemt la jae parient check karel because ticha ticha last
										// itself point back ahe
			visitor = visitor.next;
		}
		naya.next = head;
		visitor.next = naya; // ==naya means pointing to naya lastElement.next=naya elemt
		head = naya;

		// naya.next = head; ya 2 line la apn naya data insert krt ahe but last element
		// head la point back krt nahi
		// head = naya; ahot mhanun last elemet ha swatalach point krt ahe mhanun line
		// no 21,22 and 23 work krtil

	}

	void insertAtEnd(Student data) {

		SCLLNode naya = new SCLLNode();
		naya.data = data;

		if (head == null) {
			naya.next = naya; // 1st element point back to itself self circular hot ahe
			head = naya;
			return;
		}

		SCLLNode visitor = head;
		while (visitor.next != head) {
			visitor = visitor.next;
		}
		visitor.next = naya;
		naya.next = head;

	}

	void insertAtMiddle(int index, Student data) {
		SCLLNode naya = new SCLLNode();
		naya.data = data;

		if (head == null) {
			naya.next = head;
			head = naya;
			return;

		}

		SCLLNode visitor = head;

		while (index > 1) {
			visitor = visitor.next;
			index--;
		}
		naya.next = visitor.next;
		visitor.next = naya;
		// naya.next=visitor.next.next;

	}

	void deleteAtBeg() {
		if (head == null) {
			return;
		} else {

			head = head.next;
		}

	}

	void deleteAtEnd() {
		if (head == null)
			return;

		SCLLNode visitor = head;
		while (visitor.next.next != head) {
			visitor = visitor.next;
		}
		visitor.next = head;
	}

	void deleteAtMiddle(int index) {
		if (head == null)
			return;
		SCLLNode visitor = head;

		while (index > 1) {
			visitor = visitor.next;
			index--;
		}
		visitor.next = visitor.next.next;
	}

	void find(Student data) {
		if (head == null)
			return;

		SCLLNode visitor = head;
		while (visitor.next != head) {
			if (visitor.data == data) {
				System.out.println(data + " found in the list");
				return;
			} else {
				visitor = visitor.next;
			}

		}

		System.out.println(data + " not found in the list");

	}

	void findAndDelete(Student data) {
		SCLLNode visitor = head;

		if (head == null)
			return;

		if (head.data == data) {
			head = head.next;
			visitor.next = head;
			return;
		}

		while (visitor.next != head && visitor.next.data != data) {
			visitor = visitor.next;
		}

		if (visitor.next == head) {
			System.out.println(data + " not found. ");
			return;
		}
		visitor.next = visitor.next.next;

	}

	void findNotInListInsert(Student data) {
		
		 if (head == null) {
		        insertAtBeg(data);
		        return;
		    }
		 
		SCLLNode visitor = head;

		while (visitor == head || visitor != head) {
			if (visitor.data == data) {
				System.out.println(data + " found in list");
				return;
			} else {
				visitor = visitor.next;
			}
			if (visitor == head) {
	            break;
	        }
		}
		insertAtBeg(data);
	}

	void display() {
		if (head == null)
			return;

		SCLLNode visitor = head;

		System.out.print(visitor.data + " ");
		visitor = visitor.next;

		while (visitor != head) {
			System.out.print(visitor.data + " ");
			visitor = visitor.next; // for insertAitBeg() => with line 25 and 26 infinite output yet ahe last elemet
									// karan last 2 elemt swatach swatche visitor.next ahet ani while condition pn
									// true hot ahe tithe mhanu te last element infinite time execute hot ahet

		}

	}

}
