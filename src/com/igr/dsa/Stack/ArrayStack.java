package com.igr.dsa.Stack;

import java.util.Arrays;
import java.util.EmptyStackException;
import java.util.List;

import com.igr.dsa.singlylinkedList.Map.Employee;

public class ArrayStack {
	
	private  Employee arr[];
	private int capacity;
	private int top;
	
	ArrayStack(int size){
		this.arr =new Employee[size];
		this.capacity=size;
		this.top=-1;
		
	}
	
	public void push(Employee emp) {
		if(top==capacity-1) {
			throw new StackOverflowError("Stack is full");
		}
		
		arr[++top]= emp;
	}
	
	public Employee pop() {
		if(top!=-1) {
			return arr[top--];
		}
		throw new EmptyStackException();
		
	}
	
	public Employee peek() {
		if(top!=-1) 
			return arr[top];
		throw new EmptyStackException();
		
		
	}
	
	public int size() {
		return top+1;
	}
	
	void display() {
		if(top==-1) 
			throw new EmptyStackException();
		for(int i=top;i>0;i--) {
			System.out.println(arr[i]);
		}
		
	}
	
	public static void main(String[] args) {
		
		List<Employee> employee= Arrays.asList( new Employee(101,"Ashu",50000),
				new Employee(102,"Anil",40000),
				new Employee(103,"Anshu",60000),
				new Employee(104,"Leo",100000),
				new Employee(104,"Dusyant",100000)
				);
		
		ArrayStack ast= new ArrayStack(5);
		
		for(Employee emp:employee) {
			ast.push(emp);
		}
		System.out.println("show all employees in array list: ");
		ast.display();
		System.out.println("show top employee: "+ast.peek());
		System.out.println("Deleted this top employee: "+ ast.pop());
		System.out.println("show all employees in array list after one pop: ");
		ast.display();
		System.out.println("show top employee: "+ast.peek());
		System.out.println("Stack size: "+ast.size());
		
	}

}
