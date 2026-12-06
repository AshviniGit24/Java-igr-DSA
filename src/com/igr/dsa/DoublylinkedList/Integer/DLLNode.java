package com.igr.dsa.DoublylinkedList.Integer;

public class DLLNode {
	
	int data;
	DLLNode prev;
	DLLNode next;
	
	
	@Override
	public String toString() {
		// TODO Auto-generated method stub
		return "[Prev=" + checkIfNull(prev)+ ", data= " +data+ ", next="+ checkIfNull(next)+"]";
	}

	String checkIfNull(DLLNode nd) {
		if(nd!=null) 
			return "yes";
		else
			return "no";
	}
	

}