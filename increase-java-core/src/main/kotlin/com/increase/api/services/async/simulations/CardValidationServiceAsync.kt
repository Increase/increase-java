// File generated from our OpenAPI spec by Stainless.

package com.increase.api.services.async.simulations

import com.increase.api.core.ClientOptions
import com.increase.api.core.RequestOptions
import com.increase.api.core.http.HttpResponseFor
import com.increase.api.models.cardpayments.CardPayment
import com.increase.api.models.simulations.cardvalidations.CardValidationCreateParams
import java.util.concurrent.CompletableFuture
import java.util.function.Consumer

interface CardValidationServiceAsync {

    /**
     * Returns a view of this service that provides access to raw HTTP responses for each method.
     */
    fun withRawResponse(): WithRawResponse

    /**
     * Returns a view of this service with the given option modifications applied.
     *
     * The original service is not modified.
     */
    fun withOptions(modifier: Consumer<ClientOptions.Builder>): CardValidationServiceAsync

    /**
     * Simulates a zero-dollar Card Validation (also known as an account verification) on a
     * [Card](#cards). The resulting [Card Payment](#card-payments) will contain either a
     * `card_validation` or a `card_decline` element.
     */
    fun create(): CompletableFuture<CardPayment> = create(CardValidationCreateParams.none())

    /** @see create */
    fun create(
        params: CardValidationCreateParams = CardValidationCreateParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<CardPayment>

    /** @see create */
    fun create(
        params: CardValidationCreateParams = CardValidationCreateParams.none()
    ): CompletableFuture<CardPayment> = create(params, RequestOptions.none())

    /** @see create */
    fun create(requestOptions: RequestOptions): CompletableFuture<CardPayment> =
        create(CardValidationCreateParams.none(), requestOptions)

    /**
     * A view of [CardValidationServiceAsync] that provides access to raw HTTP responses for each
     * method.
     */
    interface WithRawResponse {

        /**
         * Returns a view of this service with the given option modifications applied.
         *
         * The original service is not modified.
         */
        fun withOptions(
            modifier: Consumer<ClientOptions.Builder>
        ): CardValidationServiceAsync.WithRawResponse

        /**
         * Returns a raw HTTP response for `post /simulations/card_validations`, but is otherwise
         * the same as [CardValidationServiceAsync.create].
         */
        fun create(): CompletableFuture<HttpResponseFor<CardPayment>> =
            create(CardValidationCreateParams.none())

        /** @see create */
        fun create(
            params: CardValidationCreateParams = CardValidationCreateParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<CardPayment>>

        /** @see create */
        fun create(
            params: CardValidationCreateParams = CardValidationCreateParams.none()
        ): CompletableFuture<HttpResponseFor<CardPayment>> = create(params, RequestOptions.none())

        /** @see create */
        fun create(
            requestOptions: RequestOptions
        ): CompletableFuture<HttpResponseFor<CardPayment>> =
            create(CardValidationCreateParams.none(), requestOptions)
    }
}
