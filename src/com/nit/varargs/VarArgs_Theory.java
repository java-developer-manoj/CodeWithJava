package com.nit.varargs;

public class VarArgs_Theory {

    /*

     What are Variable Arguments (Var-Args)?
     ---------------------------------------

    Variable Arguments (Var-Args) allow a method to accept 0 or more arguments of the same type.Introduced in Java 1.5
    Instead of writing multiple overloaded methods, you can write one flexible method.

    Problem Before Var-Args (Why needed?)
    Without Var-Args
    ----------------
    class Test {
    void sum(int a, int b) {
        System.out.println(a + b);
    }

    void sum(int a, int b, int c) {
        System.out.println(a + b + c);
    }

    void sum(int a, int b, int c, int d) {
        System.out.println(a + b + c + d);
    }
}

 Problems:

Too many methods
Poor readability
Hard to maintain
 Solution: Var-Args
Syntax
methodName(dataType... variableName)

Example
class Test {
    void sum(int... values) {
        int total = 0;
        for (int v : values) {
            total += v;
        }
        System.out.println(total);
    }

    public static void main(String[] args) {
        Test t = new Test();
        t.sum(10, 20);
        t.sum(1, 2, 3, 4);
        t.sum();   // valid
    }
}


✔ One method handles any number of arguments
  How Var-Args Works Internally (VERY IMPORTANT)
  Var-Args is internally an ARRAY
  void sum(int... values)


is treated by the compiler as:
void sum(int[] values)

Proof
void demo(int... x) {
    System.out.println(x.getClass());
}


Output:

class [I
[I → int array
 At runtime → it is just an array
Passing Arguments to Var-Args
✔ Pass individual values
sum(10, 20, 30);
✔ Pass array directly
int[] arr = {1, 2, 3};
sum(arr);
✔ No arguments
sum();

 Var-Args vs Array
 -----------------
Var-Args	Array
Easier syntax	More verbose
Can pass values directly	Must create array
Internally array	Array
Used in method parameters	Used anywhere
Example
void m1(int[] a) { }
void m2(int... a) { }


Both are same internally, but m2 is more user-friendly.
 Rules of Var-Args  (INTERVIEW GOLD)
Rule  Only ONE var-args allowed
void m(int... a, int... b)

Rule  Var-Args must be LAST parameter
void m(int... a, String s)
void m(String s, int... a)

Rule  Var-Args can have ZERO arguments
m(); // valid

Rule Var-Args is optional

You can still pass arrays.
 Var-Args with Method Overloading  (Tricky)
void m(int a) {
    System.out.println("Single");
}

void m(int... a) {
    System.out.println("VarArgs");
}

m(10);

Output
Single

 Reason: Compiler prefers most specific match

9Ambiguity Case (INTERVIEW QUESTION)
void m(int... a) { }
void m(String... a) { }

m();  Compile-time error

 Because compiler can’t decide which method to call.
 Var-Args with Wrapper Classes
void m(Integer... a) {
    System.out.println(a.length);
}

m(10, 20); // Auto-boxing


✔ Works because primitives auto-box to wrapper types.

 Var-Args with Generics
<T> void print(T... values) {
    for (T v : values) {
        System.out.println(v);
    }
}


Usage:

print(1, 2, 3);
print("A", "B");
print(1, "Hello", 2.5);

Internally → Object[]

Var-Args with main() Method
public static void main(String... args) {
    System.out.println(args.length);
}


✔ This is valid
✔ String... args == String[] args

⃣ Common Mistakes
 Treating Var-Args as single value
void m(int... x) {
    System.out.println(x); // prints reference
}

✔ Correct
System.out.println(Arrays.toString(x));

 Real-World Usage
Example 1: Logging
void log(String level, String... messages) {
    for (String msg : messages) {
        System.out.println(level + ": " + msg);
    }
}

Example 2: Math Utilities
int max(int... values) {
    int max = values[0];
    for (int v : values) {
        if (v > max) max = v;
    }
    return max;
}

⃣ Performance Consideration ⚠️

 Var-Args creates a new array every time method is called.

So:

Avoid inside tight loops

Prefer array if performance-critical

 Var-Args Interview Questions & Answers
Q1 Is var-args an array?

✔ Yes, internally it is an array.

Q2 Can we overload var-args method?

✔ Yes, but avoid ambiguity.

Q3 Can var-args be null?
m(null); // Compiles, but may cause NullPointerException

Q4 Difference between int[] and int...?
int[]	int...
Must pass array	Can pass values
Less readable	Cleaner syntax
Same internally	Same internally
Q5 Why var-args must be last?

Because compiler cannot determine how many arguments belong to var-args.

 Logical Practice Questions (TRY)
⃣ Predict output:

void m(int... a) {
    System.out.println(a.length);
}

m(10);
m(10, 20);
m();


✔ Output:

1
2
0


⃣ What happens?

void m(int... a) { }
void m(int[] a) { }


 Compile-time error
(Both signatures are same)

 Final Summary

✔ Var-Args allow flexible argument count
✔ Internally implemented using arrays
✔ Reduces method overloading
✔ Must be last parameter
✔ Powerful but must be used carefully

If you want, next I can explain:
Var-Args vs Generics (deep internals)
Var-Args bytecode explanation
 Tricky interview problems only

Just tell me

make it like a good notes to read ..text only

Below are clean, structured, text-only notes on Variable Arguments (Var-Args) in Java, written in a readable notebook / exam-ready style.
You can read, revise, and memorize these easily.

Variable Arguments (Var-Args) in Java — Complete Notes
1. Definition

Variable Arguments (Var-Args) allow a method to accept zero or more arguments of the same data type.

Introduced in Java 1.5

Eliminates the need for multiple overloaded methods

2. Why Var-Args Were Introduced

Before var-args, to support different numbers of arguments, developers used method overloading, which caused:

Code duplication

Poor readability

Difficult maintenance

Var-args solve this by allowing a single method to handle multiple argument counts.

3. Syntax
returnType methodName(dataType... variableName)


Example:

void sum(int... values)

4. Basic Example
class Test {
    void sum(int... values) {
        int total = 0;
        for (int v : values) {
            total += v;
        }
        System.out.println(total);
    }

    public static void main(String[] args) {
        Test t = new Test();
        t.sum(10, 20);
        t.sum(1, 2, 3, 4);
        t.sum();      // valid
    }
}

5. Internal Working of Var-Args

Var-args are internally treated as arrays

Compiler converts var-args into arrays automatically

void m(int... x)


Internally becomes:

void m(int[] x)


At runtime, var-args behave exactly like arrays.

6. Passing Arguments to Var-Args

Valid ways to call a var-args method:

Passing individual values

m(10, 20, 30);


Passing an array

int[] a = {1, 2, 3};
m(a);


Passing no arguments

m();

7. Var-Args vs Array
Var-Args	Array
Cleaner syntax	Requires explicit array creation
Accepts direct values	Must pass array
Internally array	Array
Used only in method parameters	Used anywhere

Both are same at runtime, but var-args are developer-friendly.

8. Important Rules of Var-Args (Very Important)
Rule 1: Only one var-args parameter is allowed
void m(int... a, int... b)  // Invalid

Rule 2: Var-args must be the last parameter
void m(int... a, String s)  // Invalid
void m(String s, int... a)  // Valid

Rule 3: Var-args can accept zero arguments
m();   // valid

Rule 4: Var-args and array methods cannot coexist
void m(int... a) {}
void m(int[] a) {}   // Compile-time error


(Signatures are same internally)

9. Var-Args with Method Overloading
void m(int a) {
    System.out.println("Single");
}

void m(int... a) {
    System.out.println("VarArgs");
}

m(10);


Output:

Single


Reason:

Compiler always prefers most specific match

10. Ambiguity Case (Tricky Interview Question)
void m(int... a) {}
void m(String... a) {}

m();   // Compile-time error


Reason:

Compiler cannot decide which method to call

11. Var-Args with Wrapper Classes
void m(Integer... a) {
    System.out.println(a.length);
}

m(10, 20);


Works due to auto-boxing.

12. Var-Args with Generics
<T> void print(T... values) {
    for (T v : values) {
        System.out.println(v);
    }
}


Allows mixed data types:

print(1, "Java", 2.5);


Internally stored as Object[].

13. Var-Args with main() Method
public static void main(String... args) {
}


Completely valid

Same as String[] args

14. Common Mistakes
Mistake 1: Printing var-args directly
System.out.println(x);


This prints array reference.

Correct way:

System.out.println(Arrays.toString(x));

Mistake 2: Assuming var-args are faster

Var-args create a new array every call

Avoid in performance-critical loops

15. Real-World Use Cases

Logging frameworks

Utility methods (sum, max, min)

Framework APIs (JUnit, Collections)

16. Interview Questions & Answers

Q1. Is var-args an array?
Yes. Internally implemented using arrays.

Q2. Can var-args be overloaded?
Yes, but ambiguity must be avoided.

Q3. Why must var-args be the last parameter?
To avoid confusion about argument grouping.

Q4. Can var-args accept null?
Yes, but may cause NullPointerException.

Q5. Difference between int[] and int...?
No runtime difference; only syntax difference.

17. Output-Based Practice
void m(int... a) {
    System.out.println(a.length);
}

m(10);
m(10, 20);
m();


Output:

1
2
0

18. Key Points to Remember

Var-args = variable length arguments

Introduced in Java 1.5

Internally implemented as arrays

Must be last parameter

Reduces method overloading

Improves readability
     */
}
