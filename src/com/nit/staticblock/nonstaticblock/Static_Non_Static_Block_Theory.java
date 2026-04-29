package com.nit.staticblock.nonstaticblock;

public class Static_Non_Static_Block_Theory {

//
//
//    1️⃣ What is a Block in Java?
//
//    A block is simply a set of statements enclosed inside { }.
//
//    Java has mainly two special blocks related to class/object lifecycle:
//
//    Static Block
//
//    Non-Static Block (Instance Initialization Block / IIB)
//
//2️⃣ Static Block (Static Initialization Block)
//✅ What is a Static Block?
//
//    A static block is a block that executes once when the class is loaded into memory.
//
//    static {
//        // statements
//    }
//
//🔹 Beginner Understanding
//
//    Runs before main()
//
//    Runs only once
//
//    Belongs to class, not object
//
//    Used to initialize static variables
//
//🔹 Simple Example
//    class Test {
//        static {
//            System.out.println("Static Block Executed");
//        }
//
//        public static void main(String[] args) {
//            System.out.println("Main Method");
//        }
//    }
//
//🔸 Output
//    Static Block Executed
//    Main Method
//
//
//➡️ Reason: JVM loads class → static block runs → then main().
//
//            🔹 Static Variable Initialization
//    class Demo {
//        static int x;
//
//        static {
//            x = 100;
//            System.out.println("x initialized");
//        }
//
//        public static void main(String[] args) {
//            System.out.println(x);
//        }
//    }
//
//    Output
//    x initialized
//100
//
//        🔹 Multiple Static Blocks
//    class MultiStatic {
//        static {
//            System.out.println("Static Block 1");
//        }
//
//        static {
//            System.out.println("Static Block 2");
//        }
//
//        public static void main(String[] args) {
//            System.out.println("Main");
//        }
//    }
//
//    Output (Top to Bottom)
//    Static Block 1
//    Static Block 2
//    Main
//
//🔹 Rules of Static Block
//
//✔ Executes only once
//✔ Executes when class loads
//✔ Can access only static members
//✔ Cannot use this or super
//            ✔ Order: Top → Bottom
//
//🔹 Why Static Block Executes Without Object?
//
//    Because:
//
//    Static belongs to class
//
//    Class loads before any object
//
//                    JVM must initialize static data first
//
//3️⃣ Non-Static Block (Instance Initialization Block)
//✅ What is a Non-Static Block?
//
//    A non-static block runs every time an object is created.
//
//    {
//        // instance initialization block
//    }
//
//🔹 Beginner Understanding
//
//    Executes before constructor
//
//    Executes for every object
//
//    Used for common object initialization
//
//🔹 Simple Example
//    class Test {
//        {
//            System.out.println("Non-Static Block");
//        }
//
//        public Test() {
//            System.out.println("Constructor");
//        }
//
//        public static void main(String[] args) {
//            new Test();
//        }
//    }
//
//    Output
//    Non-Static Block
//    Constructor
//
//🔹 Multiple Objects Example
//    class Demo {
//        {
//            System.out.println("Instance Block");
//        }
//
//        Demo() {
//            System.out.println("Constructor");
//        }
//
//        public static void main(String[] args) {
//            new Demo();
//            new Demo();
//        }
//    }
//
//    Output
//    Instance Block
//    Constructor
//    Instance Block
//    Constructor
//
//
//➡️ Non-static block runs per object
//
//🔹 Multiple Non-Static Blocks
//    class Example {
//        {
//            System.out.println("Block 1");
//        }
//
//        {
//            System.out.println("Block 2");
//        }
//
//        Example() {
//            System.out.println("Constructor");
//        }
//
//        public static void main(String[] args) {
//            new Example();
//        }
//    }
//
//    Output
//    Block 1
//    Block 2
//    Constructor
//
//🔹 Rules of Non-Static Block
//
//✔ Executes before constructor
//✔ Executes every object creation
//✔ Can access instance + static members
//✔ Order: Top → Bottom
//
//4️⃣ Static vs Non-Static (VERY IMPORTANT)
//    Feature	Static Block	Non-Static Block
//    Belongs To	Class	Object
//    Execution Time	Class loading	Object creation
//    Runs How Many Times	Once	Every object
//    Can Access	Static only	Static + Instance
//    Executes Before	main()	Constructor
//5️⃣ Execution Order (INTERVIEW FAVORITE)
//    Order when Object is Created:
//            1️⃣ Static Block (once)
//2️⃣ Non-Static Block
//3️⃣ Constructor
//
//🔹 Combined Example
//    class OrderTest {
//
//        static {
//            System.out.println("Static Block");
//        }
//
//        {
//            System.out.println("Non-Static Block");
//        }
//
//        OrderTest() {
//            System.out.println("Constructor");
//        }
//
//        public static void main(String[] args) {
//            System.out.println("Main");
//            new OrderTest();
//        }
//    }
//
//    Output
//    Static Block
//    Main
//    Non-Static Block
//    Constructor
//
//6️⃣ Advanced Concepts
//🔹 Static Block vs Static Method
//    Static Block	Static Method
//    Auto executed	Must be called
//    No parameters	Can take parameters
//    Used for initialization	Used for logic
//🔹 Why Use Non-Static Block When Constructor Exists?
//
//    Avoid code duplication across constructors
//
//    Common initialization logic
//
//    class Student {
//        int id;
//
//        {
//            id = 10; // common logic
//        }
//
//        Student() {}
//        Student(int x) {}
//    }
//
//🔹 Can We Have Return in Blocks?
//
//            ❌ NO
//
//    static {
//        // return; ❌ compile-time error
//    }
//
//🔹 Can Static Block Throw Exception?
//
//            ✔ YES (checked exception must be handled)
//
//    static {
//        try {
//            throw new Exception();
//        } catch (Exception e) {
//            System.out.println("Handled");
//        }
//    }
//
//🔹 Static Block Without main()
//
//✔ Possible (Java ≤ 1.6)
//
//    class Test {
//        static {
//            System.out.println("Hello");
//            System.exit(0);
//        }
//    }
//
//7️⃣ Tricky Interview Questions
//❓ Can we access instance variable in static block?
//
//            ❌ NO (no object exists)
//
//❓ Can static block access static variable declared below it?
//
//            ✔ YES (default values apply)
//
//❓ Can non-static block access static members?
//
//            ✔ YES
//
//❓ How many times static block executes?
//
//            ✔ Only once per class loader
//
//❓ Why static executes before main?
//
//            ✔ JVM must initialize class first
//
//8️⃣ Real-World Use Cases
//✔ Static Block
//
//    Database driver loading
//
//    Configuration loading
//
//    Static cache initialization
//
//✔ Non-Static Block
//
//    Default object setup
//
//    Logging object creation
//
//    Validation logic
//
//9️⃣ Final Memory Diagram (Text)
//    Class Load →
//    Static Block (once)
//        ↓
//    main() →
//            new Object →
//    Non-Static Block
//    Constructor
//
//🔟 One-Line Summary
//
//    Static block initializes the class, non-static block initializes the object.

}
