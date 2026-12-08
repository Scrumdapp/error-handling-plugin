package com.scrumdapp.pkgs.errorhandling.mvc.exceptions.validation

data class ValidationFieldError(
    val field: String,
    val translationKey: String,
)