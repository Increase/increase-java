// File generated from our OpenAPI spec by Stainless.

package com.increase.api.models.securityauditlogs

import com.increase.api.core.AutoPagerAsync
import com.increase.api.core.PageAsync
import com.increase.api.core.checkRequired
import com.increase.api.services.async.SecurityAuditLogServiceAsync
import java.util.Objects
import java.util.Optional
import java.util.concurrent.CompletableFuture
import java.util.concurrent.Executor
import kotlin.jvm.optionals.getOrNull

/** @see SecurityAuditLogServiceAsync.list */
class SecurityAuditLogListPageAsync
private constructor(
    private val service: SecurityAuditLogServiceAsync,
    private val streamHandlerExecutor: Executor,
    private val params: SecurityAuditLogListParams,
    private val response: SecurityAuditLogListPageResponse,
) : PageAsync<SecurityAuditLog> {

    /**
     * Delegates to [SecurityAuditLogListPageResponse], but gracefully handles missing data.
     *
     * @see SecurityAuditLogListPageResponse.data
     */
    fun data(): List<SecurityAuditLog> =
        response._data().getOptional("data").getOrNull() ?: emptyList()

    /**
     * Delegates to [SecurityAuditLogListPageResponse], but gracefully handles missing data.
     *
     * @see SecurityAuditLogListPageResponse.nextCursor
     */
    fun nextCursor(): Optional<String> = response._nextCursor().getOptional("next_cursor")

    override fun items(): List<SecurityAuditLog> = data()

    override fun hasNextPage(): Boolean = items().isNotEmpty() && nextCursor().isPresent

    fun nextPageParams(): SecurityAuditLogListParams {
        val nextCursor =
            nextCursor().getOrNull()
                ?: throw IllegalStateException("Cannot construct next page params")
        return params.toBuilder().cursor(nextCursor).build()
    }

    override fun nextPage(): CompletableFuture<SecurityAuditLogListPageAsync> =
        service.list(nextPageParams())

    fun autoPager(): AutoPagerAsync<SecurityAuditLog> =
        AutoPagerAsync.from(this, streamHandlerExecutor)

    /** The parameters that were used to request this page. */
    fun params(): SecurityAuditLogListParams = params

    /** The response that this page was parsed from. */
    fun response(): SecurityAuditLogListPageResponse = response

    fun toBuilder() = Builder().from(this)

    companion object {

        /**
         * Returns a mutable builder for constructing an instance of
         * [SecurityAuditLogListPageAsync].
         *
         * The following fields are required:
         * ```java
         * .service()
         * .streamHandlerExecutor()
         * .params()
         * .response()
         * ```
         */
        @JvmStatic fun builder() = Builder()
    }

    /** A builder for [SecurityAuditLogListPageAsync]. */
    class Builder internal constructor() {

        private var service: SecurityAuditLogServiceAsync? = null
        private var streamHandlerExecutor: Executor? = null
        private var params: SecurityAuditLogListParams? = null
        private var response: SecurityAuditLogListPageResponse? = null

        @JvmSynthetic
        internal fun from(securityAuditLogListPageAsync: SecurityAuditLogListPageAsync) = apply {
            service = securityAuditLogListPageAsync.service
            streamHandlerExecutor = securityAuditLogListPageAsync.streamHandlerExecutor
            params = securityAuditLogListPageAsync.params
            response = securityAuditLogListPageAsync.response
        }

        fun service(service: SecurityAuditLogServiceAsync) = apply { this.service = service }

        fun streamHandlerExecutor(streamHandlerExecutor: Executor) = apply {
            this.streamHandlerExecutor = streamHandlerExecutor
        }

        /** The parameters that were used to request this page. */
        fun params(params: SecurityAuditLogListParams) = apply { this.params = params }

        /** The response that this page was parsed from. */
        fun response(response: SecurityAuditLogListPageResponse) = apply {
            this.response = response
        }

        /**
         * Returns an immutable instance of [SecurityAuditLogListPageAsync].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         *
         * The following fields are required:
         * ```java
         * .service()
         * .streamHandlerExecutor()
         * .params()
         * .response()
         * ```
         *
         * @throws IllegalStateException if any required field is unset.
         */
        fun build(): SecurityAuditLogListPageAsync =
            SecurityAuditLogListPageAsync(
                checkRequired("service", service),
                checkRequired("streamHandlerExecutor", streamHandlerExecutor),
                checkRequired("params", params),
                checkRequired("response", response),
            )
    }

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is SecurityAuditLogListPageAsync &&
            service == other.service &&
            streamHandlerExecutor == other.streamHandlerExecutor &&
            params == other.params &&
            response == other.response
    }

    override fun hashCode(): Int = Objects.hash(service, streamHandlerExecutor, params, response)

    override fun toString() =
        "SecurityAuditLogListPageAsync{service=$service, streamHandlerExecutor=$streamHandlerExecutor, params=$params, response=$response}"
}
