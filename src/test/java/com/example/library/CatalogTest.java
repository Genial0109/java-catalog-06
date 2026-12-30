package com.example.library;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CatalogTest {
    private Catalog make() {
        Catalog c = new Catalog();
        c.add(new Book("The Hobbit", "Tolkien"));
        c.add(new Book("Dune", "Herbert"));
        return c;
    }

    @Test
    void exactAuthor() {
        assertEquals(1, make().byAuthor("Tolkien").size());
        assertEquals(1, make().byAuthor("Herbert").size());
    }

    @Test
    void count() {
        assertEquals(2, make().count());
    }

@Test
void anyCase() {
    assertEquals(1, make().byAuthor("tolkien").size());
}
}
