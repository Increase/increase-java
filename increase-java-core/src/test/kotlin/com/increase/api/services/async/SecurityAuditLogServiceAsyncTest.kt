// File generated from our OpenAPI spec by Stainless.

package com.increase.api.services.async

import com.increase.api.TestServerExtension
import com.increase.api.client.okhttp.IncreaseOkHttpClientAsync
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.extension.ExtendWith

@ExtendWith(TestServerExtension::class)
internal class SecurityAuditLogServiceAsyncTest {

    @Test
    fun retrieve() {
        val client =
            IncreaseOkHttpClientAsync.builder()
                .baseUrl(TestServerExtension.BASE_URL)
                .apiKey("My API Key")
                .build()
        val securityAuditLogServiceAsync = client.securityAuditLogs()

        val securityAuditLogFuture =
            securityAuditLogServiceAsync.retrieve("security_audit_log_j8yr0rnv3ohe4mn1jaef")

        val securityAuditLog = securityAuditLogFuture.get()
        securityAuditLog.validate()
    }

    @Test
    fun list() {
        val client =
            IncreaseOkHttpClientAsync.builder()
                .baseUrl(TestServerExtension.BASE_URL)
                .apiKey("My API Key")
                .build()
        val securityAuditLogServiceAsync = client.securityAuditLogs()

        val pageFuture = securityAuditLogServiceAsync.list()

        val page = pageFuture.get()
        page.response().validate()
    }
}
