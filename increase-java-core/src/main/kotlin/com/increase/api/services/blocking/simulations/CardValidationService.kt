// File generated from our OpenAPI spec by Stainless.

package com.increase.api.services.blocking.simulations

import com.google.errorprone.annotations.MustBeClosed
import com.increase.api.core.ClientOptions
import com.increase.api.core.RequestOptions
import com.increase.api.core.http.HttpResponseFor
import com.increase.api.models.cardpayments.CardPayment
import com.increase.api.models.simulations.cardvalidations.CardValidationCreateParams
import java.util.function.Consumer

interface CardValidationService {

    /**
     * Returns a view of this service that provides access to raw HTTP responses for each method.
     */
    fun withRawResponse(): WithRawResponse

    /**
     * Returns a view of this service with the given option modifications applied.
     *
     * The original service is not modified.
     */
    fun withOptions(modifier: Consumer<ClientOptions.Builder>): CardValidationService

    /**
     * Simulates a zero-dollar Card Validation (also known as an account verification) on a
     * [Card](#cards). The resulting [Card Payment](#card-payments) will contain either a
     * `card_validation` or a `card_decline` element.
     */
    fun create(): CardPayment = create(CardValidationCreateParams.none())

    /** @see create */
    fun create(
        params: CardValidationCreateParams = CardValidationCreateParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CardPayment

    /** @see create */
    fun create(
        params: CardValidationCreateParams = CardValidationCreateParams.none()
    ): CardPayment = create(params, RequestOptions.none())

    /** @see create */
    fun create(requestOptions: RequestOptions): CardPayment =
        create(CardValidationCreateParams.none(), requestOptions)

    /**
     * A view of [CardValidationService] that provides access to raw HTTP responses for each method.
     */
    interface WithRawResponse {

        /**
         * Returns a view of this service with the given option modifications applied.
         *
         * The original service is not modified.
         */
        fun withOptions(
            modifier: Consumer<ClientOptions.Builder>
        ): CardValidationService.WithRawResponse

        /**
         * Returns a raw HTTP response for `post /simulations/card_validations`, but is otherwise
         * the same as [CardValidationService.create].
         */
        @MustBeClosed
        fun create(): HttpResponseFor<CardPayment> = create(CardValidationCreateParams.none())

        /** @see create */
        @MustBeClosed
        fun create(
            params: CardValidationCreateParams = CardValidationCreateParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<CardPayment>

        /** @see create */
        @MustBeClosed
        fun create(
            params: CardValidationCreateParams = CardValidationCreateParams.none()
        ): HttpResponseFor<CardPayment> = create(params, RequestOptions.none())

        /** @see create */
        @MustBeClosed
        fun create(requestOptions: RequestOptions): HttpResponseFor<CardPayment> =
            create(CardValidationCreateParams.none(), requestOptions)
    }
}
