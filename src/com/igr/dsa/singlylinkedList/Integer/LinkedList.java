package com.igr.dsa.singlylinkedList.Integer;

class LinkedList {
	SLLNode head;

	void insertAtBeg(int data) {
		SLLNode naya = new SLLNode(); // allocate the memory for new node
		naya.data = data; // assign new data value to created data variable(method varioable/local
							// variable)
							// in memory
		naya.next = head; // ethe existing node cha address update krtoy as a node cha next part in newly
							// inserted node
		head = naya; // ethe head poiting krtoy first node la

	}

	void insertAtEnd(int data) {
		SLLNode navin = new SLLNode();
		navin.data = data;
		SLLNode traveler = head; // created "traveler" variable for travel to the LL for getting the specific
									// node
		while (traveler.next != null) { // irrerate until next node getting null its address

			traveler = traveler.next; // if note traveler go to next node
		}
		traveler.next = navin; // one get null address of any node then it insert node next to it.

	}

	void insertInMiddle(int index, int data) {
		SLLNode nava = new SLLNode();
		nava.data = data;
		SLLNode visitor = head; // created "visitor" variable for travel to the LL for getting the specific node

		while (index > 1) { //
			visitor = visitor.next;
			index--;
		}

		nava.next = visitor.next;
		visitor.next = nava;

	}

	void deleteAtBeg() {
		if (head == null)
			return;
		head = head.next;
	}

	void deleteAtMiddle(int index) {

		SLLNode visitor = head;

		while (index > 1) {
			visitor = visitor.next;
			index--;
		}

		visitor.next = visitor.next.next; ///////

	}

	void deleteAtEnd() {
		SLLNode visitor = head;

		while (visitor.next.next != null) {

			visitor = visitor.next;
		}
		visitor.next = null;
	}

	void reverse() {
		SLLNode current = head;
		SLLNode magcha = null;
		SLLNode pudhcha = null;

		while (current != null) {
			pudhcha = current.next;
			current.next = magcha; // pudhcha node ethe apn magcha mhanun indicate krtoy
									// so thats why current.next=magcha ghetla
			magcha = current;
			current = pudhcha;
		}
		head = magcha;

	}

	void find(int data) {

		SLLNode visitor = head;

		if (head == null)
			return;

		while (visitor != null) {
			if (visitor.data == data) {
				System.out.println(data);
				return;
			}
			visitor = visitor.next;
		}
		System.out.println(data + " not found...... ");

	}

	void findDelete(int data) {

		SLLNode visitor = head;

		if (head == null)
			return;

		if (head.data == data) {
			head = head.next;  // ethen 2 condition full fil hot ahet ek means head lacha elemt mila tr ani second jr ekcha head element ahe ani to found zala ani mg delete karaycha
								// tr head.next ha null asel mhanun head la null assign kel tr to hi ek element delete hoto
								// head= head.next ==> head=null;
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

	void findNotInListInsert(int data) {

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
		if (head == null)
			return;

		// System.out.println(head.data);
		SLLNode visitor = head;
		while (visitor != null) {
			System.out.print(visitor.data + " ");
			visitor = visitor.next;
		}

	}

}
