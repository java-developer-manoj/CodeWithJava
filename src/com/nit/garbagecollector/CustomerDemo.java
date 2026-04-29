package com.nit.garbagecollector;
/*
Important Rule (Before We Start)

Java is ALWAYS pass-by-value
When you pass an object, the value passed is the copy of the reference (address).

So:

Object is NOT copied

Address is copied

🧠 Step-by-Step Memory Execution (With Addresses)
🔹 Step 1: Object creation in main()
Customer c = new Customer(12, "Manoj");

Memory state:
Stack (main)             Heap
------------------      ---------------------
c  ──────────────►     Customer Object
                       id = 12
                       name = "Manoj"
                       Address = 1000


✔ c stores 1000

🔹 Step 2: Method call m2(c)
m2(c);


c holds 1000

Copy of 1000 is passed to cust

Memory now:
Stack (main)         Stack (m2)            Heap
-----------------    -----------------     ---------------------
c  ───────► 1000     cust ───────► 1000    Customer(id=12,"Manoj")
                                              Address = 1000


📌 Both c and cust point to SAME object (1000)

🔹 Step 3: Modify object using cust
cust.setId(13);


This changes the object at address 1000

Heap now:
Customer Object @1000
id = 13
name = "Manoj"


✔ Since both references point to 1000, change is visible everywhere

🔹 Step 4: Reassign cust
cust = new Customer(15, "venky");


👉 New object created at address 2000

Memory now:
Stack (main)         Stack (m2)            Heap
-----------------    -----------------     -------------------------
c  ───────► 1000     cust ───────► 2000    Customer(id=13,"Manoj") @1000
                                           Customer(id=15,"venky") @2000


📌 Important

c still points to 1000

cust now points to 2000

Reference link is broken between c and cust

🔹 Step 5: Modify new object
cust.setId(18);


This modifies object @2000 only

Customer @2000
id = 18
name = "venky"

🔹 Step 6: Print inside m2()
System.out.println(cust);


✔ Prints object at 2000

Customer(id=18, name=venky)

🔹 Step 7: Method m2() ends

cust is destroyed (stack frame removed)

Object @2000 has no reference

GC Eligibility:
Customer @2000 → Eligible for GC ✅

🔹 Step 8: Back to main()
System.out.println(c);


c still points to 1000

Heap state:
Customer @1000
id = 13
name = "Manoj"


✔ Output:

Customer(id=13, name=Manoj)

🧾 Final Output Summary
Customer(id=18, name=venky)
Customer(id=13, name=Manoj)

🧠 Key Takeaways (Very Important)
✅ What changed?

Object @1000 → id changed from 12 → 13

Object @2000 → created and modified inside m2

❌ What did NOT happen?

c never pointed to 2000

Reassigning cust did NOT affect c

🧪 One-Line Interview Explanation

Java passes object references by value, so modifying the object affects the caller, but reassigning the reference does not.

📌 Visual Summary
Before reassignment:
c ───► 1000 ◄─── cust

After reassignment:
c ───► 1000     cust ───► 2000
 */
public class CustomerDemo {
	public static void main(String[] args) {
		
		Customer c = new Customer(12, "Manoj");
		m2(c);
		System.out.println(c);
	}

	public static void m2(Customer cust) {
		cust.setId(13);
		cust = new Customer(15, "venky");
		cust.setId(18);
		System.out.println(cust);
	}

}
