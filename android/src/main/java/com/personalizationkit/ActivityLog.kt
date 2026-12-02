package com.personalizationkit

import com.google.gson.annotations.SerializedName
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import java.util.TimeZone
import java.util.UUID

/**
 * Model for activity logs - matches iOS PersonalizationKit ActivityLog.
 * Tracks user interactions like quiz completions, content views, etc.
 *
 * Field names use snake_case to match backend schema (Pydantic) and iOS.
 */
data class ActivityLog(
    @SerializedName("id")
    val id: String = UUID.randomUUID().toString(),

    @SerializedName("activity_id")
    val activityId: String,

    @SerializedName("type")
    val type: String,

    @SerializedName("value")
    val value: String? = null,

    @SerializedName("start_date")
    val startDate: String = formatDate(Date()),

    @SerializedName("completion_date")
    val completionDate: String = formatDate(Date()),

    @SerializedName("build_version")
    val buildVersion: String? = null,

    @SerializedName("session_number")
    val sessionNumber: Int? = null,

    @SerializedName("learner_id")
    val learnerId: String? = null
) {
    companion object {
        private val iso8601Format: SimpleDateFormat
            get() = SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSS'Z'", Locale.US).apply {
                timeZone = TimeZone.getTimeZone("UTC")
            }

        fun formatDate(date: Date): String = iso8601Format.format(date)
    }
}
