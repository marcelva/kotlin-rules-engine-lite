package de.vaterott.domain.catalog

import de.vaterott.domain.rulesets.GermanyRuleSetProvider
import de.vaterott.domain.rulesets.LogicalOpSetProvider
import de.vaterott.domain.rulesets.USARuleSetProvider
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

class RuleSetCatalogGeneratorTest {

    @Test
    fun `should generate annotation based business friendly markdown`() {
        val markdown = RuleSetCatalogGenerator.buildMarkdownForTesting(
            listOf(
                GermanyRuleSetProvider(),
                USARuleSetProvider(),
                LogicalOpSetProvider()
            )
        )

        assertThat(markdown)
            .contains(
                "# Business RuleSet Katalog",
                "🇩🇪 Deutschland",
                "Bierfreigabe",
                "Mindestalter 16 Jahre",
                "oder"
            )
    }
}
