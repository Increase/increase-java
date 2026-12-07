// File generated from our OpenAPI spec by Stainless.

package com.increase.api.models.simulations.cardvalidations

import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class CardValidationCreateParamsTest {

    @Test
    fun create() {
        CardValidationCreateParams.builder()
            .cardId("card_oubs0hwk5rn6knuecxg2")
            .declineReason(CardValidationCreateParams.DeclineReason.ACCOUNT_CLOSED)
            .digitalWalletTokenId("digital_wallet_token_id")
            .eventSubscriptionId("event_subscription_001dzz0r20rcdxgb013zqb8m04g")
            .merchantAcceptorId("5665270011000168")
            .merchantCategoryCode("5734")
            .merchantCity("New York")
            .merchantCountry("US")
            .merchantDescriptor("AMAZON.COM")
            .merchantState("NY")
            .networkDetails(
                CardValidationCreateParams.NetworkDetails.builder()
                    .visa(
                        CardValidationCreateParams.NetworkDetails.Visa.builder()
                            .standInProcessingReason(
                                CardValidationCreateParams.NetworkDetails.Visa
                                    .StandInProcessingReason
                                    .ISSUER_ERROR
                            )
                            .build()
                    )
                    .build()
            )
            .networkRiskScore(0L)
            .physicalCardId("physical_card_id")
            .terminalId("x")
            .build()
    }

    @Test
    fun body() {
        val params =
            CardValidationCreateParams.builder()
                .cardId("card_oubs0hwk5rn6knuecxg2")
                .declineReason(CardValidationCreateParams.DeclineReason.ACCOUNT_CLOSED)
                .digitalWalletTokenId("digital_wallet_token_id")
                .eventSubscriptionId("event_subscription_001dzz0r20rcdxgb013zqb8m04g")
                .merchantAcceptorId("5665270011000168")
                .merchantCategoryCode("5734")
                .merchantCity("New York")
                .merchantCountry("US")
                .merchantDescriptor("AMAZON.COM")
                .merchantState("NY")
                .networkDetails(
                    CardValidationCreateParams.NetworkDetails.builder()
                        .visa(
                            CardValidationCreateParams.NetworkDetails.Visa.builder()
                                .standInProcessingReason(
                                    CardValidationCreateParams.NetworkDetails.Visa
                                        .StandInProcessingReason
                                        .ISSUER_ERROR
                                )
                                .build()
                        )
                        .build()
                )
                .networkRiskScore(0L)
                .physicalCardId("physical_card_id")
                .terminalId("x")
                .build()

        val body = params._body()

        assertThat(body.cardId()).contains("card_oubs0hwk5rn6knuecxg2")
        assertThat(body.declineReason())
            .contains(CardValidationCreateParams.DeclineReason.ACCOUNT_CLOSED)
        assertThat(body.digitalWalletTokenId()).contains("digital_wallet_token_id")
        assertThat(body.eventSubscriptionId())
            .contains("event_subscription_001dzz0r20rcdxgb013zqb8m04g")
        assertThat(body.merchantAcceptorId()).contains("5665270011000168")
        assertThat(body.merchantCategoryCode()).contains("5734")
        assertThat(body.merchantCity()).contains("New York")
        assertThat(body.merchantCountry()).contains("US")
        assertThat(body.merchantDescriptor()).contains("AMAZON.COM")
        assertThat(body.merchantState()).contains("NY")
        assertThat(body.networkDetails())
            .contains(
                CardValidationCreateParams.NetworkDetails.builder()
                    .visa(
                        CardValidationCreateParams.NetworkDetails.Visa.builder()
                            .standInProcessingReason(
                                CardValidationCreateParams.NetworkDetails.Visa
                                    .StandInProcessingReason
                                    .ISSUER_ERROR
                            )
                            .build()
                    )
                    .build()
            )
        assertThat(body.networkRiskScore()).contains(0L)
        assertThat(body.physicalCardId()).contains("physical_card_id")
        assertThat(body.terminalId()).contains("x")
    }

    @Test
    fun bodyWithoutOptionalFields() {
        val params = CardValidationCreateParams.builder().build()

        val body = params._body()
    }
}
