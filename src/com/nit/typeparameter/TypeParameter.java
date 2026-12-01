package com.nit.typeparameter;

import lombok.Getter;
import lombok.Setter;

class Student {
	int studentId;
	String studentName;

	public Student(int studentId, String studentName) {
		super();
		this.studentId = studentId;
		this.studentName = studentName;
	}

	@Override
	public String toString() {
		return "Student [studentId=" + studentId + ", studentName=" + studentName + "]";
	}

}

@Setter
@Getter
class Accept<T> {
	public T x;

	public Accept(T x) {
		super();
		this.x = x;
	}

	public T getX() {
		return x;
	}
}

public class TypeParameter {

	public static void main(String[] args) {

		Accept<Integer> i = new Accept<Integer>(20);
		Integer x = i.getX();
		System.out.println(x);

		Accept<Double> d = new Accept<Double>(200d);
		Double y = d.getX();
		System.out.println(y);
		
		Student st=new Student(1, "Manoj");
		Accept<Student> st1=new Accept<Student>(st);
		Student st2 = st1.getX();
		System.out.println(st2);

	}

}
