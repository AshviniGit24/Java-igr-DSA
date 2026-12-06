package com.igr.dsa.DoublylinkedList.Student;

public class DoublyLinkedList {

	DLLNode head;

	public void insertAtBeg(Student data) {
		DLLNode naya = new DLLNode();

		naya.data = data;

		if (head == null) {
			head = naya;
		} else {

			naya.next = head;
			head.prev = naya;
			head = naya;
		}

	}

	void insertAtEnd(Student data) {

		DLLNode naya = new DLLNode();

		naya.data = data;

		if (head == null) {
			head = naya;
		} else {
			DLLNode visitor = head;
			while (visitor.next != null) {
				visitor = visitor.next;
			}
			visitor.next = naya;
			naya.prev = visitor;

		}
	}

	void insertAtMiddle(int index, Student data) {
		DLLNode naya = new DLLNode();

		naya.data = data;

		DLLNode visitor = head;
		while (index > 1) {
			visitor = visitor.next;
			index--;
		}
		naya.next = visitor.next;
		visitor.next = naya;
		naya.prev = visitor;
	}

	void reverse() {
		if (head == null)
			return;

		DLLNode current = head;
		DLLNode pudhcha = null;
		DLLNode magcha = null;

		while (current != null) {
			pudhcha = current.next;
			current.next = magcha;
			current.prev = pudhcha;
			magcha = current;
			current = pudhcha;

		}
		head = magcha;

	}

	void deleteAtBeg() {
		if (head == null) {
			return;
		}

		head = head.next;
		if (head != null) {
			head.prev = null;
		}

	}

	void deleteAtEnd() {
		if (head == null)
			return;

		DLLNode visitor = head;
		while (visitor.next.next != null) {
			visitor = visitor.next;
		}
		visitor.next = null;
	}

	void deleteAtMiddle(int index) {
		if (head == null) {
			return;
		}

		DLLNode visitor = head;

		while (index > 1) {
			visitor = visitor.next;
			index--;
		}
		visitor.next = visitor.next.next;

	}

	void find(Student data) {
		if (head == null)
			return;

		DLLNode visitor = head;
		while (visitor != null) {
			if (visitor.data == data) {
				System.out.println(data + " found in list");
				return;
			}
			visitor = visitor.next;
		}
		System.out.println(data + " not found in list");

	}

	void findDelete(Student data) {
		
		DLLNode visitor = head;
		boolean found=false;
		while (visitor != null) {
			if (visitor.data == data) {
				found=true;
				if(visitor.prev==null) {
					head=visitor.next;
					
				}else {
					visitor.prev.next=visitor.next;   // visitor chya prev element cha next = visitor.next ahe
													  // e.g visitor 50, visitor.pre =60 ani tya 60 cha next ha visitor.next means
														// 20 asel
				}
				if(visitor.next!=null) {
					visitor.prev.next=visitor.next;
				}
				System.out.println(data + " found and deleted");
				break;
			}
			visitor = visitor.next;
		}
		if(found!=true) {
		System.out.println(data+" not found in list"); 
		}

	}
	
	void findNotInListInsert(Student data) {
		DLLNode visitor=head;
		
		while(visitor!=null) {
			if(visitor.data==data) {
				System.out.println(data+" found in list");
				return;
			}else {
			visitor=visitor.next;
			}
			
		}
		insertAtBeg(data);
	}

	void displayData() {
		if (head == null)
			return;

		DLLNode visitor = head;
		while (visitor != null) {
			System.out.print(visitor.data + " ");
			visitor = visitor.next;
		}

	}

	void displayNode() {
		if (head == null) {
			return;
		}

		DLLNode visitor = head;
		while (visitor != null) {
			System.out.println(visitor.toString());
			visitor = visitor.next;
		}
	}

}
