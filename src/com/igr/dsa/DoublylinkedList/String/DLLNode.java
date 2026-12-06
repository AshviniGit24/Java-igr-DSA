package com.igr.dsa.DoublylinkedList.String;

public class DLLNode {
String data;
DLLNode prev;
DLLNode next;
@Override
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
