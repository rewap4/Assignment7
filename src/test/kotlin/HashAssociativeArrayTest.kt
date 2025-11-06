package org.example

import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertNull
import kotlin.test.assertTrue

class HashAssociativeArrayTest {

    @Test
    fun set() {
        val m = HashAssociativeArray<String, Int>()
        m["a"] = 1
        m["b"] = 2
        // update should overwrite without growing size
        m["a"] = 10
        assertEquals(2, m.size())
        assertEquals(10, m["a"])
        assertEquals(2, m["b"])
    }

    @Test
    fun contains() {
        val m = HashAssociativeArray<Int, String>()
        m[1] = "one"
        assertTrue(1 in m)
        assertFalse(2 in m)
    }

    @Test
    fun get() {
        val m = HashAssociativeArray<String, String>()
        m["x"] = "ex"
        assertEquals("ex", m["x"])
        assertNull(m["missing"])
    }

    @Test
    fun remove() {
        val m = HashAssociativeArray<Int, Int>()
        m[1] = 100
        m[2] = 200
        assertTrue(m.remove(1))
        assertFalse(m.remove(1)) // already removed
        assertEquals(1, m.size())
        assertNull(m[1])
        assertEquals(200, m[2])
    }

    @Test
    fun size() {
        val m = HashAssociativeArray<String, Int>()
        assertEquals(0, m.size())
        m["a"] = 1
        m["b"] = 2
        assertEquals(2, m.size())
        m.remove("a")
        assertEquals(1, m.size())
    }

    @Test
    fun keyValuePairs() {
        val m = HashAssociativeArray<String, Int>()
        m["x"] = 1
        m["y"] = 2
        m["z"] = 3
        val expected = setOf("x" to 1, "y" to 2, "z" to 3)
        assertEquals(expected, m.keyValuePairs().toSet())
    }
}
