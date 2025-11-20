package com.devshakil.mgi.network


data class ErrorResponse(
    val status: String?,
    val data: ErrorData?
) {
    override fun toString(): String {
        return "ErrorResponse(status=$status, data=$data)"
    }
}

data class ErrorData(
    val error: String?
) {
    override fun toString(): String {
        return "ErrorData(error=$error)"
    }
}