package com.nit.comparator;

public class ComparatorTheory {

    /**
     * Comparator is an interface available in the java.util package.
     *
     * It is used to define CUSTOM sorting logic for objects.
     *
     * Unlike Comparable, Comparator allows MULTIPLE sorting strategies.
     *
     * Sorting logic is written OUTSIDE the target class (non-intrusive sorting).
     *
     * The Comparator interface defines the compare(T o1, T o2) method.
     *
     * compare() returns:
     *   - negative value  → o1 is smaller than o2
     *   - zero            → objects are equal
     *   - positive value  → o1 is greater than o2
     *
     * Common usage:
     *   Collections.sort(list, comparator)
     *   list.sort(comparator)
     *   stream.sorted(comparator)
     *
     * Comparator provides utility and default methods such as:
     *   comparing()
     *   thenComparing()
     *   reversed()
     *   nullsFirst()
     *   nullsLast()
     *
     * Comparator is preferred when:
     *   - Multiple sorting orders are needed
     *   - Sorting logic should not be inside the model class
     *
     * Best Practice:
     * Avoid subtraction (o1.x - o2.x) due to overflow risk.
     * Prefer:
     *   Integer.compare(o1.x, o2.x)
     *
     * Comparable vs Comparator:
     * - Comparable → Natural ordering, single logic, inside class
     * - Comparator → Custom ordering, multiple logic, outside class
     */
}
