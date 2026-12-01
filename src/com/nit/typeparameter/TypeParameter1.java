package com.nit.typeparameter;



record Company(String companyName, String companyLocation) {

}


class Apply<T> {
	public T val;

	public Apply(T val) {
		super();
		this.val = val;
	}

	public T getVal() {
		return val;
	}

	public void setVal(T val) {
		this.val = val;
	}

	@Override
	public String toString() {
		return "Apply [val=" + val + "]";
	}

}

public class TypeParameter1 {

	public static void main(String[] args) {

		Apply<Integer> i1 = new Apply<Integer>(20);
		Integer val1 = i1.getVal();
		System.out.println(val1);

		Apply<String> i2 = new Apply<String>("INDIA");
		String val2 = i2.getVal();
		System.out.println(val2);

		Company company = new Company("Wipro", "Hyderabad");

		Apply<Company> i3 = new Apply<Company>(company);
		Company val3 = i3.getVal();
		System.out.println(val3);

	}

}
