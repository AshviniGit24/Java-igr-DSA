package com.igr.dsa.singlylinkedList.Student;


public class LinkedList {
	SLLNode head;

	void insertAtBeg(Student data) {
		SLLNode nayaNode = new SLLNode();
		nayaNode.data = data;
		nayaNode.next = head;
		head = nayaNode;
	}

	void insertAtMidle(int index, Student data) {

		SLLNode nayaNode = new SLLNode();
		nayaNode.data = data;
		SLLNode visitor = head;

		while (index > 1) {
			visitor = visitor.next;
			index--;
		}

		nayaNode.next = visitor.next;
		visitor.next = nayaNode;

	}

	void insertAtEnd(Student data) {
		SLLNode nayaNode = new SLLNode();
		nayaNode.data = data;
		SLLNode visitor = head;

		while (visitor.next != null) {
			visitor = visitor.next;
		}
		visitor.next = nayaNode;

	}
	
	void deletAtBeg() {
		if(head==null)
			return;
		
		head=head.next;
		
		    //OR
		
		//SLLNode visitor=head;    ethe new variable create houn memory allocate hote tya
		                            //peksya memory occupy karun 1st code code best rahil 
		//head=visitor.next;
	}
	
	void deleatAtMiddle(int index) {
		SLLNode visitor=head;
		
		while(index>1) {
			visitor=visitor.next;
			index--;
		}
		visitor.next=visitor.next.next;
	}
	
	void deleteAtEnd() {
		SLLNode visitor=head;
		
		while(visitor.next.next !=null) {
			visitor=visitor.next;
		}
		visitor.next=null;
	}
	
	void reverse() {
		 SLLNode current = head;
	        SLLNode magcha = null;
	        SLLNode pudhcha = null;

	        while (current != null) {

	            pudhcha = current.next;
	            current.next = magcha;
	            magcha = current;
	            current = pudhcha;
	        }

	        head = magcha;
		
		
	}
	
	void find(Student data) {
		SLLNode visitor = head;

		if (head == null)
			return;

		while (visitor != null){
			if (visitor.data == data) {
				System.out.println(data);
				return;
			}
			visitor = visitor.next;
		}
		System.out.println(data + " not found");

	}
	void findDelete(Student data) {

		SLLNode visitor = head;

		if (head == null)
			return;

		if (head.data == data) {
			head = head.next;
			return;
		}

		while (visitor.next != null && visitor.next.data != data) {
			visitor = visitor.next;
		}

		if (visitor.next == null) {
			System.out.println(data + " not found. ");
			return;
		}
		visitor.next = visitor.next.next;

	}

	void findNotInListInsert(Student data) {

		SLLNode visitor = head;

		if (head == null) {
			return;
		}

		while (visitor != null) {
			if (visitor.data == data) {
				System.out.println(data+ " found in list");
				return;

			}
			visitor = visitor.next;
		}
		insertAtBeg(data);
		System.out.println(data + " inserted successfully");
		

	}

	
	

	void display() {

		if (head == null) {
			return;
		}

		SLLNode visitor = head;
		while (visitor != null) {
			System.out.print(visitor.data + " ");
			visitor = visitor.next;
		}

	}


}
