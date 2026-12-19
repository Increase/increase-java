// File generated from our OpenAPI spec by Stainless.

package com.increase.api.services.async

import com.increase.api.core.ClientOptions
import com.increase.api.core.RequestOptions
import com.increase.api.core.http.HttpResponseFor
import com.increase.api.models.securityauditlogs.SecurityAuditLog
import com.increase.api.models.securityauditlogs.SecurityAuditLogListPageAsync
import com.increase.api.models.securityauditlogs.SecurityAuditLogListParams
import com.increase.api.models.securityauditlogs.SecurityAuditLogRetrieveParams
import java.util.concurrent.CompletableFuture
import java.util.function.Consumer

interface SecurityAuditLogServiceAsync {

    /**
     * Returns a view of this service that provides access to raw HTTP responses for each method.
     */
    fun withRawResponse(): WithRawResponse

    /**
     * Returns a view of this service with the given option modifications applied.
     *
     * The original service is not modified.
     */
    fun withOptions(modifier: Consumer<ClientOptions.Builder>): SecurityAuditLogServiceAsync

    /** Retrieve a Security Audit Log */
    fun retrieve(securityAuditLogId: String): CompletableFuture<SecurityAuditLog> =
        retrieve(securityAuditLogId, SecurityAuditLogRetrieveParams.none())

    /** @see retrieve */
    fun retrieve(
        securityAuditLogId: String,
        params: SecurityAuditLogRetrieveParams = SecurityAuditLogRetrieveParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<SecurityAuditLog> =
        retrieve(params.toBuilder().securityAuditLogId(securityAuditLogId).build(), requestOptions)

    /** @see retrieve */
    fun retrieve(
        securityAuditLogId: String,
        params: SecurityAuditLogRetrieveParams = SecurityAuditLogRetrieveParams.none(),
    ): CompletableFuture<SecurityAuditLog> =
        retrieve(securityAuditLogId, params, RequestOptions.none())

    /** @see retrieve */
    fun retrieve(
        params: SecurityAuditLogRetrieveParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<SecurityAuditLog>

    /** @see retrieve */
    fun retrieve(params: SecurityAuditLogRetrieveParams): CompletableFuture<SecurityAuditLog> =
        retrieve(params, RequestOptions.none())

    /** @see retrieve */
    fun retrieve(
        securityAuditLogId: String,
        requestOptions: RequestOptions,
    ): CompletableFuture<SecurityAuditLog> =
        retrieve(securityAuditLogId, SecurityAuditLogRetrieveParams.none(), requestOptions)

    /** List Security Audit Logs */
    fun list(): CompletableFuture<SecurityAuditLogListPageAsync> =
        list(SecurityAuditLogListParams.none())

    /** @see list */
    fun list(
        params: SecurityAuditLogListParams = SecurityAuditLogListParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<SecurityAuditLogListPageAsync>

    /** @see list */
    fun list(
        params: SecurityAuditLogListParams = SecurityAuditLogListParams.none()
    ): CompletableFuture<SecurityAuditLogListPageAsync> = list(params, RequestOptions.none())

    /** @see list */
    fun list(requestOptions: RequestOptions): CompletableFuture<SecurityAuditLogListPageAsync> =
        list(SecurityAuditLogListParams.none(), requestOptions)

    /**
     * A view of [SecurityAuditLogServiceAsync] that provides access to raw HTTP responses for each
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
        ): SecurityAuditLogServiceAsync.WithRawResponse

        /**
         * Returns a raw HTTP response for `get /security_audit_logs/{security_audit_log_id}`, but
         * is otherwise the same as [SecurityAuditLogServiceAsync.retrieve].
         */
        fun retrieve(
            securityAuditLogId: String
        ): CompletableFuture<HttpResponseFor<SecurityAuditLog>> =
            retrieve(securityAuditLogId, SecurityAuditLogRetrieveParams.none())

        /** @see retrieve */
        fun retrieve(
            securityAuditLogId: String,
            params: SecurityAuditLogRetrieveParams = SecurityAuditLogRetrieveParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<SecurityAuditLog>> =
            retrieve(
                params.toBuilder().securityAuditLogId(securityAuditLogId).build(),
                requestOptions,
            )

        /** @see retrieve */
        fun retrieve(
            securityAuditLogId: String,
            params: SecurityAuditLogRetrieveParams = SecurityAuditLogRetrieveParams.none(),
        ): CompletableFuture<HttpResponseFor<SecurityAuditLog>> =
            retrieve(securityAuditLogId, params, RequestOptions.none())

        /** @see retrieve */
        fun retrieve(
            params: SecurityAuditLogRetrieveParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<SecurityAuditLog>>

        /** @see retrieve */
        fun retrieve(
            params: SecurityAuditLogRetrieveParams
        ): CompletableFuture<HttpResponseFor<SecurityAuditLog>> =
            retrieve(params, RequestOptions.none())

        /** @see retrieve */
        fun retrieve(
            securityAuditLogId: String,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<SecurityAuditLog>> =
            retrieve(securityAuditLogId, SecurityAuditLogRetrieveParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `get /security_audit_logs`, but is otherwise the same as
         * [SecurityAuditLogServiceAsync.list].
         */
        fun list(): CompletableFuture<HttpResponseFor<SecurityAuditLogListPageAsync>> =
            list(SecurityAuditLogListParams.none())

        /** @see list */
        fun list(
            params: SecurityAuditLogListParams = SecurityAuditLogListParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<SecurityAuditLogListPageAsync>>

        /** @see list */
        fun list(
            params: SecurityAuditLogListParams = SecurityAuditLogListParams.none()
        ): CompletableFuture<HttpResponseFor<SecurityAuditLogListPageAsync>> =
            list(params, RequestOptions.none())

        /** @see list */
        fun list(
            requestOptions: RequestOptions
        ): CompletableFuture<HttpResponseFor<SecurityAuditLogListPageAsync>> =
            list(SecurityAuditLogListParams.none(), requestOptions)
    }
}
