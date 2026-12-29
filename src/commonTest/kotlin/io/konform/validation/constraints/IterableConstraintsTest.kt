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
}
