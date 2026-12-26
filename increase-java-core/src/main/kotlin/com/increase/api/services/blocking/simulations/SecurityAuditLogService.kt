// File generated from our OpenAPI spec by Stainless.

package com.increase.api.services.blocking.simulations

import com.google.errorprone.annotations.MustBeClosed
import com.increase.api.core.ClientOptions
import com.increase.api.core.RequestOptions
import com.increase.api.core.http.HttpResponseFor
import com.increase.api.models.securityauditlogs.SecurityAuditLog
import com.increase.api.models.simulations.securityauditlogs.SecurityAuditLogCreateParams
import java.util.function.Consumer

interface SecurityAuditLogService {

    /**
     * Returns a view of this service that provides access to raw HTTP responses for each method.
     */
    fun withRawResponse(): WithRawResponse

    /**
     * Returns a view of this service with the given option modifications applied.
     *
     * The original service is not modified.
     */
    fun withOptions(modifier: Consumer<ClientOptions.Builder>): SecurityAuditLogService

    /**
     * Simulate a [Security Audit Log](#security-audit-logs) in Sandbox, which are otherwise not
     * created in that environment. This creates a `changed_password` audit log. It does not
     * actually change any user's password.
     */
    fun create(): SecurityAuditLog = create(SecurityAuditLogCreateParams.none())

    /** @see create */
    fun create(
        params: SecurityAuditLogCreateParams = SecurityAuditLogCreateParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): SecurityAuditLog

    /** @see create */
    fun create(
        params: SecurityAuditLogCreateParams = SecurityAuditLogCreateParams.none()
    ): SecurityAuditLog = create(params, RequestOptions.none())

    /** @see create */
    fun create(requestOptions: RequestOptions): SecurityAuditLog =
        create(SecurityAuditLogCreateParams.none(), requestOptions)

    /**
     * A view of [SecurityAuditLogService] that provides access to raw HTTP responses for each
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
        ): SecurityAuditLogService.WithRawResponse

        /**
         * Returns a raw HTTP response for `post /simulations/security_audit_logs`, but is otherwise
         * the same as [SecurityAuditLogService.create].
         */
        @MustBeClosed
        fun create(): HttpResponseFor<SecurityAuditLog> =
            create(SecurityAuditLogCreateParams.none())

        /** @see create */
        @MustBeClosed
        fun create(
            params: SecurityAuditLogCreateParams = SecurityAuditLogCreateParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<SecurityAuditLog>

        /** @see create */
        @MustBeClosed
        fun create(
            params: SecurityAuditLogCreateParams = SecurityAuditLogCreateParams.none()
        ): HttpResponseFor<SecurityAuditLog> = create(params, RequestOptions.none())

        /** @see create */
        @MustBeClosed
        fun create(requestOptions: RequestOptions): HttpResponseFor<SecurityAuditLog> =
            create(SecurityAuditLogCreateParams.none(), requestOptions)
    }
}
