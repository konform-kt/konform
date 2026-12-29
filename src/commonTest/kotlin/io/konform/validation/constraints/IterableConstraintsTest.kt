package io.konform.validation.constraints

import io.konform.validation.Invalid
import io.konform.validation.Valid
import io.konform.validation.Validation
import kotlin.test.Test
import kotlin.test.assertIs

class IterableConstraintsTest {
    @Test
    fun uniqueItemsAcceptsSingleUseIterables() {
        val validation = Validation<Iterable<Int>> { uniqueItems() }

        assertIs<Valid<*>>(validation(sequenceOf(1, 2).constrainOnce().asIterable()))
        assertIs<Invalid>(validation(sequenceOf(1, 1).constrainOnce().asIterable()))
    }

    @Test
    fun minItemsStopsAtTheLowerBound() {
        val validation = Validation<Iterable<Int>> { minItems(2) }

        assertIs<Valid<*>>(validation(twoItemsWithUnreadableTail()))
        assertIs<Invalid>(validation(sequenceOf(1).asIterable()))
    }

    @Test
    fun maxItemsStopsAtTheFirstExcessItem() {
        val validation = Validation<Iterable<Int>> { maxItems(1) }

        assertIs<Invalid>(validation(twoItemsWithUnreadableTail()))
        assertIs<Valid<*>>(validation(sequenceOf(1).asIterable()))
    }

    private fun twoItemsWithUnreadableTail(): Iterable<Int> =
        sequence {
            yield(1)
            yield(2)
            error("Read past the decisive item")
        }.asIterable()
}
