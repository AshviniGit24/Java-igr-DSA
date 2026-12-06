package com.igr.dsa.singlylinkedList.String;

public class Test {
public static void main(String[] args) {

	LinkedList ll= new LinkedList();
	
	ll.insertAtBeg("Ashu");
	ll.insertAtBeg("Anil");
	ll.insertAtBeg("Leo");
	ll.insertAtBeg("Varsha");
	ll.display();
	System.out.println();
	
	ll.insertAtMidle(3, "Dusyant");
	ll.display();
	System.out.println();
	
	ll.insertAtEnd("Garvik");
	ll.insertAtEnd("Anuja");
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
	
	ll.find("Anil");

	
	ll.findDelete("Anil");
	ll.display();
	System.out.println();
	
	ll.findNotInListInsert("AnilAdhao");
	ll.display();
	System.out.println();
}
	
	
	
}
