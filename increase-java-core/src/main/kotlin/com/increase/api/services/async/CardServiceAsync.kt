// File generated from our OpenAPI spec by Stainless.

package com.increase.api.services.async

import com.increase.api.core.ClientOptions
import com.increase.api.core.RequestOptions
import com.increase.api.core.http.HttpResponseFor
import com.increase.api.models.cards.Card
import com.increase.api.models.cards.CardCreateDetailsIframeParams
import com.increase.api.models.cards.CardCreateDetailsTokenParams
import com.increase.api.models.cards.CardCreateParams
import com.increase.api.models.cards.CardDetails
import com.increase.api.models.cards.CardDetailsParams
import com.increase.api.models.cards.CardDetailsToken
import com.increase.api.models.cards.CardIframeUrl
import com.increase.api.models.cards.CardListPageAsync
import com.increase.api.models.cards.CardListParams
import com.increase.api.models.cards.CardRenewParams
import com.increase.api.models.cards.CardRetrieveParams
import com.increase.api.models.cards.CardUpdateEncryptedPinParams
import com.increase.api.models.cards.CardUpdateParams
import com.increase.api.models.cards.CardUpdatePinParams
import java.util.concurrent.CompletableFuture
import java.util.function.Consumer

interface CardServiceAsync {

    /**
     * Returns a view of this service that provides access to raw HTTP responses for each method.
     */
    fun withRawResponse(): WithRawResponse

    /**
     * Returns a view of this service with the given option modifications applied.
     *
     * The original service is not modified.
     */
    fun withOptions(modifier: Consumer<ClientOptions.Builder>): CardServiceAsync

    /** Create a Card */
    fun create(params: CardCreateParams): CompletableFuture<Card> =
        create(params, RequestOptions.none())

    /** @see create */
    fun create(
        params: CardCreateParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<Card>

    /** Retrieve a Card */
    fun retrieve(cardId: String): CompletableFuture<Card> =
        retrieve(cardId, CardRetrieveParams.none())

    /** @see retrieve */
    fun retrieve(
        cardId: String,
        params: CardRetrieveParams = CardRetrieveParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<Card> = retrieve(params.toBuilder().cardId(cardId).build(), requestOptions)

    /** @see retrieve */
    fun retrieve(
        cardId: String,
        params: CardRetrieveParams = CardRetrieveParams.none(),
    ): CompletableFuture<Card> = retrieve(cardId, params, RequestOptions.none())

    /** @see retrieve */
    fun retrieve(
        params: CardRetrieveParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<Card>

    /** @see retrieve */
    fun retrieve(params: CardRetrieveParams): CompletableFuture<Card> =
        retrieve(params, RequestOptions.none())

    /** @see retrieve */
    fun retrieve(cardId: String, requestOptions: RequestOptions): CompletableFuture<Card> =
        retrieve(cardId, CardRetrieveParams.none(), requestOptions)

    /** Update a Card */
    fun update(cardId: String): CompletableFuture<Card> = update(cardId, CardUpdateParams.none())

    /** @see update */
    fun update(
        cardId: String,
        params: CardUpdateParams = CardUpdateParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<Card> = update(params.toBuilder().cardId(cardId).build(), requestOptions)

    /** @see update */
    fun update(
        cardId: String,
        params: CardUpdateParams = CardUpdateParams.none(),
    ): CompletableFuture<Card> = update(cardId, params, RequestOptions.none())

    /** @see update */
    fun update(
        params: CardUpdateParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<Card>

    /** @see update */
    fun update(params: CardUpdateParams): CompletableFuture<Card> =
        update(params, RequestOptions.none())

    /** @see update */
    fun update(cardId: String, requestOptions: RequestOptions): CompletableFuture<Card> =
        update(cardId, CardUpdateParams.none(), requestOptions)

    /** List Cards */
    fun list(): CompletableFuture<CardListPageAsync> = list(CardListParams.none())

    /** @see list */
    fun list(
        params: CardListParams = CardListParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<CardListPageAsync>

    /** @see list */
    fun list(params: CardListParams = CardListParams.none()): CompletableFuture<CardListPageAsync> =
        list(params, RequestOptions.none())

    /** @see list */
    fun list(requestOptions: RequestOptions): CompletableFuture<CardListPageAsync> =
        list(CardListParams.none(), requestOptions)

    /**
     * Create an iframe URL for a Card to display the card details. More details about styling and
     * usage can be found in the [documentation](/documentation/embedded-card-component).
     */
    fun createDetailsIframe(cardId: String): CompletableFuture<CardIframeUrl> =
        createDetailsIframe(cardId, CardCreateDetailsIframeParams.none())

    /** @see createDetailsIframe */
    fun createDetailsIframe(
        cardId: String,
        params: CardCreateDetailsIframeParams = CardCreateDetailsIframeParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<CardIframeUrl> =
        createDetailsIframe(params.toBuilder().cardId(cardId).build(), requestOptions)

    /** @see createDetailsIframe */
    fun createDetailsIframe(
        cardId: String,
        params: CardCreateDetailsIframeParams = CardCreateDetailsIframeParams.none(),
    ): CompletableFuture<CardIframeUrl> = createDetailsIframe(cardId, params, RequestOptions.none())

    /** @see createDetailsIframe */
    fun createDetailsIframe(
        params: CardCreateDetailsIframeParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<CardIframeUrl>

    /** @see createDetailsIframe */
    fun createDetailsIframe(
        params: CardCreateDetailsIframeParams
    ): CompletableFuture<CardIframeUrl> = createDetailsIframe(params, RequestOptions.none())

    /** @see createDetailsIframe */
    fun createDetailsIframe(
        cardId: String,
        requestOptions: RequestOptions,
    ): CompletableFuture<CardIframeUrl> =
        createDetailsIframe(cardId, CardCreateDetailsIframeParams.none(), requestOptions)

    /**
     * Create a short-lived token that authorizes [Card Elements](/documentation/card-elements) to
     * render the details of a Card in your frontend. Mint the token on your server and pass it to
     * the browser; the token is valid for one hour and is scoped to a single Card.
     */
    fun createDetailsToken(cardId: String): CompletableFuture<CardDetailsToken> =
        createDetailsToken(cardId, CardCreateDetailsTokenParams.none())

    /** @see createDetailsToken */
    fun createDetailsToken(
        cardId: String,
        params: CardCreateDetailsTokenParams = CardCreateDetailsTokenParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<CardDetailsToken> =
        createDetailsToken(params.toBuilder().cardId(cardId).build(), requestOptions)

    /** @see createDetailsToken */
    fun createDetailsToken(
        cardId: String,
        params: CardCreateDetailsTokenParams = CardCreateDetailsTokenParams.none(),
    ): CompletableFuture<CardDetailsToken> =
        createDetailsToken(cardId, params, RequestOptions.none())

    /** @see createDetailsToken */
    fun createDetailsToken(
        params: CardCreateDetailsTokenParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<CardDetailsToken>

    /** @see createDetailsToken */
    fun createDetailsToken(
        params: CardCreateDetailsTokenParams
    ): CompletableFuture<CardDetailsToken> = createDetailsToken(params, RequestOptions.none())

    /** @see createDetailsToken */
    fun createDetailsToken(
        cardId: String,
        requestOptions: RequestOptions,
    ): CompletableFuture<CardDetailsToken> =
        createDetailsToken(cardId, CardCreateDetailsTokenParams.none(), requestOptions)

    /**
     * Sensitive details for a Card include the primary account number, expiration, card
     * verification code, and PIN.
     */
    fun details(cardId: String): CompletableFuture<CardDetails> =
        details(cardId, CardDetailsParams.none())

    /** @see details */
    fun details(
        cardId: String,
        params: CardDetailsParams = CardDetailsParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<CardDetails> =
        details(params.toBuilder().cardId(cardId).build(), requestOptions)

    /** @see details */
    fun details(
        cardId: String,
        params: CardDetailsParams = CardDetailsParams.none(),
    ): CompletableFuture<CardDetails> = details(cardId, params, RequestOptions.none())

    /** @see details */
    fun details(
        params: CardDetailsParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<CardDetails>

    /** @see details */
    fun details(params: CardDetailsParams): CompletableFuture<CardDetails> =
        details(params, RequestOptions.none())

    /** @see details */
    fun details(cardId: String, requestOptions: RequestOptions): CompletableFuture<CardDetails> =
        details(cardId, CardDetailsParams.none(), requestOptions)

    /**
     * Renew a Card in place. The Card keeps its identifier, card number, PIN, and Physical Cards,
     * and receives a new expiration date in the current month four years from now along with a new
     * verification code, which the Card's details will return afterwards. Physical Cards that have
     * already shipped keep working until they are canceled.
     */
    fun renew(cardId: String): CompletableFuture<Card> = renew(cardId, CardRenewParams.none())

    /** @see renew */
    fun renew(
        cardId: String,
        params: CardRenewParams = CardRenewParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<Card> = renew(params.toBuilder().cardId(cardId).build(), requestOptions)

    /** @see renew */
    fun renew(
        cardId: String,
        params: CardRenewParams = CardRenewParams.none(),
    ): CompletableFuture<Card> = renew(cardId, params, RequestOptions.none())

    /** @see renew */
    fun renew(
        params: CardRenewParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<Card>

    /** @see renew */
    fun renew(params: CardRenewParams): CompletableFuture<Card> =
        renew(params, RequestOptions.none())

    /** @see renew */
    fun renew(cardId: String, requestOptions: RequestOptions): CompletableFuture<Card> =
        renew(cardId, CardRenewParams.none(), requestOptions)

    /**
     * Set a Card's PIN from a PIN that was encrypted in your end user's browser, so that the
     * plaintext PIN never passes through your systems. Use the
     * [Card PIN encryption library](/documentation/card-pin-encryption) to produce the
     * `encrypted_pin`, passing it the identifier of this Card. Each `encrypted_pin` can only be
     * submitted once, can only be used with the Card it was encrypted for, and expires 15 minutes
     * after it is created. This returns the Card rather than its details, so that the PIN is not
     * sent back to you.
     */
    fun updateEncryptedPin(
        cardId: String,
        params: CardUpdateEncryptedPinParams,
    ): CompletableFuture<Card> = updateEncryptedPin(cardId, params, RequestOptions.none())

    /** @see updateEncryptedPin */
    fun updateEncryptedPin(
        cardId: String,
        params: CardUpdateEncryptedPinParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<Card> =
        updateEncryptedPin(params.toBuilder().cardId(cardId).build(), requestOptions)

    /** @see updateEncryptedPin */
    fun updateEncryptedPin(params: CardUpdateEncryptedPinParams): CompletableFuture<Card> =
        updateEncryptedPin(params, RequestOptions.none())

    /** @see updateEncryptedPin */
    fun updateEncryptedPin(
        params: CardUpdateEncryptedPinParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<Card>

    /**
     * This endpoint is deprecated. Use
     * [Update a Card's PIN from an encrypted PIN](/documentation/api/cards#update-a-card-s-pin-from-an-encrypted-pin)
     * instead, which accepts a PIN encrypted in your end user's browser with the
     * [Card PIN encryption library](/documentation/card-pin-encryption), so the plaintext PIN never
     * passes through your systems.
     */
    fun updatePin(cardId: String, params: CardUpdatePinParams): CompletableFuture<CardDetails> =
        updatePin(cardId, params, RequestOptions.none())

    /** @see updatePin */
    fun updatePin(
        cardId: String,
        params: CardUpdatePinParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<CardDetails> =
        updatePin(params.toBuilder().cardId(cardId).build(), requestOptions)

    /** @see updatePin */
    fun updatePin(params: CardUpdatePinParams): CompletableFuture<CardDetails> =
        updatePin(params, RequestOptions.none())

    /** @see updatePin */
    fun updatePin(
        params: CardUpdatePinParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<CardDetails>

    /** A view of [CardServiceAsync] that provides access to raw HTTP responses for each method. */
    interface WithRawResponse {

        /**
         * Returns a view of this service with the given option modifications applied.
         *
         * The original service is not modified.
         */
        fun withOptions(modifier: Consumer<ClientOptions.Builder>): CardServiceAsync.WithRawResponse

        /**
         * Returns a raw HTTP response for `post /cards`, but is otherwise the same as
         * [CardServiceAsync.create].
         */
        fun create(params: CardCreateParams): CompletableFuture<HttpResponseFor<Card>> =
            create(params, RequestOptions.none())

        /** @see create */
        fun create(
            params: CardCreateParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<Card>>

        /**
         * Returns a raw HTTP response for `get /cards/{card_id}`, but is otherwise the same as
         * [CardServiceAsync.retrieve].
         */
        fun retrieve(cardId: String): CompletableFuture<HttpResponseFor<Card>> =
            retrieve(cardId, CardRetrieveParams.none())

        /** @see retrieve */
        fun retrieve(
            cardId: String,
            params: CardRetrieveParams = CardRetrieveParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<Card>> =
            retrieve(params.toBuilder().cardId(cardId).build(), requestOptions)

        /** @see retrieve */
        fun retrieve(
            cardId: String,
            params: CardRetrieveParams = CardRetrieveParams.none(),
        ): CompletableFuture<HttpResponseFor<Card>> =
            retrieve(cardId, params, RequestOptions.none())

        /** @see retrieve */
        fun retrieve(
            params: CardRetrieveParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<Card>>

        /** @see retrieve */
        fun retrieve(params: CardRetrieveParams): CompletableFuture<HttpResponseFor<Card>> =
            retrieve(params, RequestOptions.none())

        /** @see retrieve */
        fun retrieve(
            cardId: String,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<Card>> =
            retrieve(cardId, CardRetrieveParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `patch /cards/{card_id}`, but is otherwise the same as
         * [CardServiceAsync.update].
         */
        fun update(cardId: String): CompletableFuture<HttpResponseFor<Card>> =
            update(cardId, CardUpdateParams.none())

        /** @see update */
        fun update(
            cardId: String,
            params: CardUpdateParams = CardUpdateParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<Card>> =
            update(params.toBuilder().cardId(cardId).build(), requestOptions)

        /** @see update */
        fun update(
            cardId: String,
            params: CardUpdateParams = CardUpdateParams.none(),
        ): CompletableFuture<HttpResponseFor<Card>> = update(cardId, params, RequestOptions.none())

        /** @see update */
        fun update(
            params: CardUpdateParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<Card>>

        /** @see update */
        fun update(params: CardUpdateParams): CompletableFuture<HttpResponseFor<Card>> =
            update(params, RequestOptions.none())

        /** @see update */
        fun update(
            cardId: String,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<Card>> =
            update(cardId, CardUpdateParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `get /cards`, but is otherwise the same as
         * [CardServiceAsync.list].
         */
        fun list(): CompletableFuture<HttpResponseFor<CardListPageAsync>> =
            list(CardListParams.none())

        /** @see list */
        fun list(
            params: CardListParams = CardListParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<CardListPageAsync>>

        /** @see list */
        fun list(
            params: CardListParams = CardListParams.none()
        ): CompletableFuture<HttpResponseFor<CardListPageAsync>> =
            list(params, RequestOptions.none())

        /** @see list */
        fun list(
            requestOptions: RequestOptions
        ): CompletableFuture<HttpResponseFor<CardListPageAsync>> =
            list(CardListParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `post /cards/{card_id}/create_details_iframe`, but is
         * otherwise the same as [CardServiceAsync.createDetailsIframe].
         */
        fun createDetailsIframe(cardId: String): CompletableFuture<HttpResponseFor<CardIframeUrl>> =
            createDetailsIframe(cardId, CardCreateDetailsIframeParams.none())

        /** @see createDetailsIframe */
        fun createDetailsIframe(
            cardId: String,
            params: CardCreateDetailsIframeParams = CardCreateDetailsIframeParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<CardIframeUrl>> =
            createDetailsIframe(params.toBuilder().cardId(cardId).build(), requestOptions)

        /** @see createDetailsIframe */
        fun createDetailsIframe(
            cardId: String,
            params: CardCreateDetailsIframeParams = CardCreateDetailsIframeParams.none(),
        ): CompletableFuture<HttpResponseFor<CardIframeUrl>> =
            createDetailsIframe(cardId, params, RequestOptions.none())

        /** @see createDetailsIframe */
        fun createDetailsIframe(
            params: CardCreateDetailsIframeParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<CardIframeUrl>>

        /** @see createDetailsIframe */
        fun createDetailsIframe(
            params: CardCreateDetailsIframeParams
        ): CompletableFuture<HttpResponseFor<CardIframeUrl>> =
            createDetailsIframe(params, RequestOptions.none())

        /** @see createDetailsIframe */
        fun createDetailsIframe(
            cardId: String,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<CardIframeUrl>> =
            createDetailsIframe(cardId, CardCreateDetailsIframeParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `post /cards/{card_id}/create_details_token`, but is
         * otherwise the same as [CardServiceAsync.createDetailsToken].
         */
        fun createDetailsToken(
            cardId: String
        ): CompletableFuture<HttpResponseFor<CardDetailsToken>> =
            createDetailsToken(cardId, CardCreateDetailsTokenParams.none())

        /** @see createDetailsToken */
        fun createDetailsToken(
            cardId: String,
            params: CardCreateDetailsTokenParams = CardCreateDetailsTokenParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<CardDetailsToken>> =
            createDetailsToken(params.toBuilder().cardId(cardId).build(), requestOptions)

        /** @see createDetailsToken */
        fun createDetailsToken(
            cardId: String,
            params: CardCreateDetailsTokenParams = CardCreateDetailsTokenParams.none(),
        ): CompletableFuture<HttpResponseFor<CardDetailsToken>> =
            createDetailsToken(cardId, params, RequestOptions.none())

        /** @see createDetailsToken */
        fun createDetailsToken(
            params: CardCreateDetailsTokenParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<CardDetailsToken>>

        /** @see createDetailsToken */
        fun createDetailsToken(
            params: CardCreateDetailsTokenParams
        ): CompletableFuture<HttpResponseFor<CardDetailsToken>> =
            createDetailsToken(params, RequestOptions.none())

        /** @see createDetailsToken */
        fun createDetailsToken(
            cardId: String,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<CardDetailsToken>> =
            createDetailsToken(cardId, CardCreateDetailsTokenParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `get /cards/{card_id}/details`, but is otherwise the same
         * as [CardServiceAsync.details].
         */
        fun details(cardId: String): CompletableFuture<HttpResponseFor<CardDetails>> =
            details(cardId, CardDetailsParams.none())

        /** @see details */
        fun details(
            cardId: String,
            params: CardDetailsParams = CardDetailsParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<CardDetails>> =
            details(params.toBuilder().cardId(cardId).build(), requestOptions)

        /** @see details */
        fun details(
            cardId: String,
            params: CardDetailsParams = CardDetailsParams.none(),
        ): CompletableFuture<HttpResponseFor<CardDetails>> =
            details(cardId, params, RequestOptions.none())

        /** @see details */
        fun details(
            params: CardDetailsParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<CardDetails>>

        /** @see details */
        fun details(params: CardDetailsParams): CompletableFuture<HttpResponseFor<CardDetails>> =
            details(params, RequestOptions.none())

        /** @see details */
        fun details(
            cardId: String,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<CardDetails>> =
            details(cardId, CardDetailsParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `post /cards/{card_id}/renew`, but is otherwise the same
         * as [CardServiceAsync.renew].
         */
        fun renew(cardId: String): CompletableFuture<HttpResponseFor<Card>> =
            renew(cardId, CardRenewParams.none())

        /** @see renew */
        fun renew(
            cardId: String,
            params: CardRenewParams = CardRenewParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<Card>> =
            renew(params.toBuilder().cardId(cardId).build(), requestOptions)

        /** @see renew */
        fun renew(
            cardId: String,
            params: CardRenewParams = CardRenewParams.none(),
        ): CompletableFuture<HttpResponseFor<Card>> = renew(cardId, params, RequestOptions.none())

        /** @see renew */
        fun renew(
            params: CardRenewParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<Card>>

        /** @see renew */
        fun renew(params: CardRenewParams): CompletableFuture<HttpResponseFor<Card>> =
            renew(params, RequestOptions.none())

        /** @see renew */
        fun renew(
            cardId: String,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<Card>> =
            renew(cardId, CardRenewParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `post /cards/{card_id}/update_encrypted_pin`, but is
         * otherwise the same as [CardServiceAsync.updateEncryptedPin].
         */
        fun updateEncryptedPin(
            cardId: String,
            params: CardUpdateEncryptedPinParams,
        ): CompletableFuture<HttpResponseFor<Card>> =
            updateEncryptedPin(cardId, params, RequestOptions.none())

        /** @see updateEncryptedPin */
        fun updateEncryptedPin(
            cardId: String,
            params: CardUpdateEncryptedPinParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<Card>> =
            updateEncryptedPin(params.toBuilder().cardId(cardId).build(), requestOptions)

        /** @see updateEncryptedPin */
        fun updateEncryptedPin(
            params: CardUpdateEncryptedPinParams
        ): CompletableFuture<HttpResponseFor<Card>> =
            updateEncryptedPin(params, RequestOptions.none())

        /** @see updateEncryptedPin */
        fun updateEncryptedPin(
            params: CardUpdateEncryptedPinParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<Card>>

        /**
         * Returns a raw HTTP response for `post /cards/{card_id}/update_pin`, but is otherwise the
         * same as [CardServiceAsync.updatePin].
         */
        fun updatePin(
            cardId: String,
            params: CardUpdatePinParams,
        ): CompletableFuture<HttpResponseFor<CardDetails>> =
            updatePin(cardId, params, RequestOptions.none())

        /** @see updatePin */
        fun updatePin(
            cardId: String,
            params: CardUpdatePinParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<CardDetails>> =
            updatePin(params.toBuilder().cardId(cardId).build(), requestOptions)

        /** @see updatePin */
        fun updatePin(
            params: CardUpdatePinParams
        ): CompletableFuture<HttpResponseFor<CardDetails>> =
            updatePin(params, RequestOptions.none())

        /** @see updatePin */
        fun updatePin(
            params: CardUpdatePinParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<CardDetails>>
    }
}
