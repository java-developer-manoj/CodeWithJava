package com.nit.staticblock.nonstaticblock;

class Zoo {



    {
		i = 100;
	// System.out.println(i);
	}

    public void print() {
        int a;
        System.out.println(i);
//        System.out.println(a);
    }
	 int i;

	static {
		System.out.println("static block");
	}

//	static int x=100;
//	int y=200;
}

public class StaticBlock3 {

	public static void main(String[] args) throws ClassNotFoundException {

		Zoo t=new Zoo();
	}
}
