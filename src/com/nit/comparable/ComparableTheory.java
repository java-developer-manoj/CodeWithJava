package com.nit.comparable;




public class ComparableTheory {

    /**
     * Comparable is an interface available in the java.lang package.
     *
     * It is used to define the natural sorting order of objects.
     *
     * A class implements Comparable<T> and overrides the compareTo() method.
     *
     * Comparable supports only ONE natural sorting logic per class.
     *
     * Sorting logic becomes part of the class itself (intrusive sorting).
     *
     * compareTo() returns:
     *   - negative value  → current object is smaller
     *   - zero            → objects are equal
     *   - positive value  → current object is greater
     *
     * Objects are sorted using methods like:
     *   Collections.sort(list)
     *   Arrays.sort(array)
     *
     * Comparable DOES NOT modify objects — it only defines comparison rules.
     *
     * Important Best Practice:
     * Avoid subtraction (this.x - other.x) due to integer overflow risk.
     * Prefer:
     *   Integer.compare(this.x, other.x)
     *
     * Comparable vs Comparator:
     * - Comparable → natural ordering, defined inside the class
     * - Comparator → custom ordering, defined outside the class
     */


}
