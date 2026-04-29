package com.nit.generics;

public class GenericsTheory {

    /*
    1️⃣ What are Generics?

Generics are a compile-time type-safety mechanism introduced in Java 1.5.

They allow you to write classes, interfaces, and methods that work with any data type, while still maintaining strong type checking.

In simple words:

Generics allow you to parameterize types.

Instead of fixing a data type inside a class or method, you pass the type as a parameter.

2️⃣ Why Generics Were Introduced?

Before generics, Java used Object class references.

Problems before Generics:

No type safety

ClassCastException at runtime

Too many explicit casts

Hard to maintain large applications

Solution:

Generics move type checking from runtime to compile time.

3️⃣ Compile-Time Type Safety (Core Idea)

Generics ensure:

Only the correct type is allowed

Errors are detected before execution

Runtime failures are reduced

Generics = Safety at compile time, not runtime

4️⃣ What is a Type Parameter?

A type parameter is a placeholder for a real type.

Common names:

T → Type

E → Element

K → Key

V → Value

N → Number

Important rule:

These are not keywords, just naming conventions

5️⃣ Generic Classes (Concept)

A generic class is a class that works with unknown data types.

Key idea:

The class definition does not know the actual type

The type is provided while creating the object

Example concept:

A box that can store anything, but once decided, it stores only that type

6️⃣ Generic Methods (Concept)

A generic method:

Has its own type parameter

Can exist inside generic or non-generic classes

Important distinction:

Generic class ≠ Generic method

They are independent concepts.

7️⃣ Type Erasure (Very Important Theory)

Java generics exist only at compile time.

At runtime:

Generic information is removed

JVM sees only raw types

This process is called Type Erasure.

Why Java did this?

To maintain backward compatibility with older Java versions.

8️⃣ Raw Types (Dangerous Concept)

A raw type is using a generic class without specifying a type.

Problems with raw types:

No type safety

Compiler warnings

Possible runtime errors

Raw types defeat the entire purpose of generics

9️⃣ Bounded Type Parameters

Sometimes you want to restrict the type.

Types of bounds:

Upper bound

Lower bound

Multiple bounds

Purpose:

Ensure methods of a specific class/interface are available

Enforce constraints at compile time

🔟 Upper Bound (Concept)

Upper bound means:

The type must be this class or its subclasses

Used when:

You want read-only behavior

You don’t want to allow unrelated types

1️⃣1️⃣ Lower Bound (Concept)

Lower bound means:

The type must be this class or its superclasses

Used when:

You want to add data safely

Writing into a structure

1️⃣2️⃣ Wildcards (?) – Theory

Wildcards represent unknown types.

Types of wildcards:

? → Unknown type

? extends T → Upper bounded wildcard

? super T → Lower bounded wildcard

Key idea:

Wildcards are mainly for method parameters, not class definitions

1️⃣3️⃣ Difference: Type Parameter vs Wildcard
Aspect	Type Parameter (T)	Wildcard (?)
Named	Yes	No
Reusable	Yes	No
Can add values	Yes	Limited
Used in	Class/Method	Method parameters
Golden Rule:

Use T when you control the type,
Use ? when you consume the type

1️⃣4️⃣ PECS Principle (Advanced Theory)

PECS = Producer Extends, Consumer Super

If a structure produces data → use extends

If a structure consumes data → use super

This rule helps avoid type safety violations.

1️⃣5️⃣ Invariance in Generics

Java generics are invariant.

Meaning:

Even if Child extends Parent,
Generic<Child> does NOT extend Generic<Parent>

This avoids unsafe assignments.

1️⃣6️⃣ Covariance & Contravariance (Conceptual)

Covariant → allows subclass substitution (arrays)

Invariant → generics default behavior

Contravariant → lower bounds

Java generics achieve variance using wildcards, not inheritance.

1️⃣7️⃣ Why Arrays Are Covariant but Generics Are Not?

Arrays:

Checked at runtime

Can cause ArrayStoreException

Generics:

Checked at compile time

Safer design choice

Java designers preferred compile-time safety over convenience.

1️⃣8️⃣ Limitations of Generics

Generics cannot:

Use primitive types (int, double)

Create generic arrays

Use instanceof with type parameters

Use static variables with type parameters

Catch generic exceptions

These limitations are due to type erasure.

1️⃣9️⃣ Why Primitives Are Not Allowed?

Generics work with objects, not primitives.

Reason:

Type erasure replaces generic types with Object

Primitives cannot be treated as objects

2️⃣0️⃣ Interview-Level Understanding (Core Summary)

Generics provide compile-time type safety

They eliminate explicit casting

They reduce runtime errors

They are implemented using type erasure

Wildcards provide flexibility

PECS explains correct wildcard usage

Final Mental Model (Very Important)

Generics are a compiler feature, not a JVM feature

The compiler:

Checks types

Inserts casts

Removes generic info

JVM:

Executes normal bytecode

If you want next:

✅ T vs ? explained with deep logic

✅ Bounded wildcards with real-life analogy

✅ Interview tricky questions

✅ Logical scenarios (why this works / fails)

Just tell me 👍

imp points only for interview

Below are ONLY the MOST IMPORTANT Java Generics INTERVIEW POINTS
👉 Short, crisp, exam-ready, no extra theory

Java Generics – 🔥 Interview IMP Points
1️⃣ Why Generics?

Introduced in Java 1.5

Provides compile-time type safety

Eliminates ClassCastException

Reduces explicit type casting

2️⃣ Compile-Time vs Runtime

Generics work only at compile time

At runtime → type information is erased

JVM does NOT know generics

👉 This is called Type Erasure

3️⃣ What is Type Erasure?

Generic types are replaced with:

Object OR

First bound (if bounded)

Ensures backward compatibility

Reason why:

No generic arrays

No primitive types

No instanceof T

4️⃣ Type Parameter (T)

T is a placeholder

Decided at object creation

Can be reused inside class/method

Naming conventions:

T → Type

E → Element

K,V → Key, Value

5️⃣ Wildcard (?)

Represents unknown type

Used mainly in method parameters

Cannot be reused

Three types:

?

? extends T

? super T

6️⃣ T vs ? (VERY IMPORTANT)
Feature	T	?
Named	Yes	No
Reusable	Yes	No
Can add elements	Yes	Restricted
Used in	Class / Method	Method only

👉 Use T when you create
👉 Use ? when you consume

7️⃣ Bounded Types

Restricts generic types

Ensures method availability

Types:

Upper bound → extends

Lower bound → super

8️⃣ PECS Rule (Must Remember)

P E C S

Producer → extends

Consumer → super

📌 Most frequently asked rule in interviews

9️⃣ Invariance Rule

List<Integer> ❌ NOT subtype of List<Number>

Generics are invariant

Prevents unsafe assignments

🔟 Arrays vs Generics
Arrays	Generics
Covariant	Invariant
Runtime check	Compile-time check
Can fail at runtime	Safer
1️⃣1️⃣ Raw Types

Using generics without type

Breaks type safety

Generates compiler warning

Should be avoided

1️⃣2️⃣ Generic Limitations

❌ Cannot use primitives
❌ Cannot create generic arrays
❌ No instanceof with generic types
❌ No static generic variables
❌ No generic exception handling

👉 All due to type erasure

1️⃣3️⃣ Generic Method vs Generic Class

Generic method can exist inside non-generic class

Type parameter scope is method-level

1️⃣4️⃣ Why primitives not allowed?

Generics work with Object

Primitives are not objects

Autoboxing happens implicitly

1️⃣5️⃣ Final One-Line Answers (Rapid Fire)

Generics are checked at? → Compile time

Do generics exist at runtime? → No

Reason for type erasure? → Backward compatibility

Best wildcard rule? → PECS

Safer: Array or Generics? → Generics

🧠 Interview Golden Sentence

Generics improve type safety at compile time using type erasure while maintaining backward compatibility.
     */
}
