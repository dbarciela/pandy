// SPDX-License-Identifier: MIT
// Copyright (c) Giancarlo Cammelli
package io.github.gccammelli.pandy

import io.github.gccammelli.pandy.ui.PickMap
import kotlin.test.Test
import kotlin.test.assertContentEquals

class PickMapTest {
    @Test fun idsAndOutlinesComeFromThePickColours() {
        // 4 x 3: part 1 (red 1) on the left two columns, part 258 (red 2 + green 1) at the right, nothing at the top right.
        val none = 0; val one = 0xFF010000.toInt(); val big = 0xFF020100.toInt()
        val map = PickMap.of(intArrayOf(
            one, one, big, none,
            one, one, big, big,
            one, one, big, big), 4, 3)
        assertContentEquals(intArrayOf(1, 1, 258, -1, 1, 1, 258, 258, 1, 1, 258, 258), map.ids)
        // Every pixel touching the border, another part or nothing is outline; there's no inside pixel at this size.
        assertContentEquals(BooleanArray(12) { it != 3 }, map.edges)
        // A 1-pixel crack inside a part is the part.
        val cracked = PickMap.of(intArrayOf(one, none, one, one, one, one, none, none, big), 3, 3)
        assertContentEquals(intArrayOf(1, 1, 1, 1, 1, 1, -1, -1, 258), cracked.ids)
        val inner = PickMap.of(IntArray(9) { one }, 3, 3)
        assertContentEquals(BooleanArray(9) { it != 4 }, inner.edges)
    }
}
