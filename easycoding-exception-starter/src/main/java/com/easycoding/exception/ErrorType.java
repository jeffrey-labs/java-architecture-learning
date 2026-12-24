package com.easycoding.exception;

/**
 * Exception classification distinguishing business errors from system errors.
 */
public enum ErrorType {
    /** Business exception: expected business rule validation or state mismatch. */
    BUSINESS,
    /** System exception: internal error, infrastructure issue, or third-party dependency failure. */
    SYSTEM
}
