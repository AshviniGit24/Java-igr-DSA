package com.igr.dsa.DoublylinkedList.Student;

public class DLLNode {
	Student data;
	DLLNode prev;
	DLLNode next;
	public String toString() {
		return "[Prev=" + checkIfNull(prev)+ ", data= " +data+ ", next="+ checkIfNull(next)+"]";
	}

	String checkIfNull(DLLNode nd) {
		if(nd!=null) 
			return "yes";
		else
			return "no";
	}

}
