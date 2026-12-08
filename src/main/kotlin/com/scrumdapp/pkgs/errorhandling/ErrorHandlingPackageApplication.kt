package com.scrumdapp.pkgs.errorhandling

import org.springframework.boot.autoconfigure.SpringBootApplication
import org.springframework.boot.runApplication

@SpringBootApplication
class ErrorHandlingPackageApplication

fun main(args: Array<String>) {
    runApplication<ErrorHandlingPackageApplication>(*args)
}
