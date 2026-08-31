package com.blue.glassesapp.common.enums

/**
 * <pre>
 *
 * </pre>
 *
 * <p>Author: zxh</p>
 * <p>Date: 2025/11/7</p>
 *
 * Business type
 * 1. Identify personnel identity information
 */
enum class BusinessType(val value: String, val desc: String) {
    RECOGNIZE_PERSON_IDENTITY("RECOGNIZE_PERSON_IDENTITY", "Identify personnel identity information"),
    RECOGNIZE_PERSON_FACE("RECOGNIZE_PERSON_CHECK_FACE", "Personnel access verification"),
}