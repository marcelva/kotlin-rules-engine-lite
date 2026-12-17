package de.vaterott.api.korulite

import org.junit.jupiter.api.Assertions.assertFalse
import org.junit.jupiter.api.Assertions.assertTrue
import org.junit.jupiter.api.Test

class RuleSetDSLTest {

    @Test
    fun `inline rules in a rule set use all semantics`() {
        val adultsWithLongNames = ruleSet<String> {
            rule { it.length >= 5 }
            rule { it.first().isUpperCase() }
        }

        assertTrue(adultsWithLongNames.evaluate("Alice"))
        assertFalse(adultsWithLongNames.evaluate("alice"))
        assertFalse(adultsWithLongNames.evaluate("Bob"))
    }

    @Test
    fun `or composition passes when any rule set passes`() {
        val eligible = combineWithOr<String> {
            add(ruleSet { rule { it == "approved" } })
            add(ruleSet { rule { it == "legacy-approved" } })
        }

        assertTrue(eligible.evaluate("approved"))
        assertTrue(eligible.evaluate("legacy-approved"))
        assertFalse(eligible.evaluate("rejected"))
    }
}
