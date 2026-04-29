package com.nit.java8features.optional;

import java.util.Optional;

public class OptionalExample {
    public static void main(String[] args) {
        // 1️⃣ Creating Optional using of()
        Optional<String> name = Optional.of("Manoj");
        System.out.println("Value using of(): " + name.get());

        // 2️⃣ Creating Optional using ofNullable()
        String nullValue = null;
        Optional<String> optionalNull = Optional.ofNullable(nullValue);

        // 3️⃣ Checking value presence
        System.out.println("Is Present? " + optionalNull.isPresent());

        // 4️⃣ Using orElse()
        String result1 = optionalNull.orElse("Default Value");
        System.out.println("Using orElse(): " + result1);

        // 5️⃣ Using orElseGet()
        String result2 = optionalNull.orElseGet(() -> "Generated Default");
        System.out.println("Using orElseGet(): " + result2);

        // 6️⃣ Using orElseThrow()
        try {
            optionalNull.orElseThrow(() ->
                    new RuntimeException("Value not found!"));
        } catch (Exception e) {
            System.out.println("Exception: " + e.getMessage());
        }

        // 7️⃣ Using map()
        Optional<String> upperCase = name.map(String::toUpperCase);
        System.out.println("Using map(): " + upperCase.get());

        // 8️⃣ Using filter()
        Optional<String> filtered = name.filter(n -> n.startsWith("M"));
        System.out.println("Using filter(): " + filtered.isPresent());

        // 9️⃣ Using ifPresent()
        name.ifPresent(n -> System.out.println("Using ifPresent(): " + n));

        // 🔟 Creating empty Optional
        Optional<String> empty = Optional.empty();
        System.out.println("Empty Optional isPresent(): " + empty.isPresent());

    }
}
