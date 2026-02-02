package com.example

import org.springframework.boot.autoconfigure.SpringBootApplication
import org.springframework.boot.runApplication

//@SpringBootApplication
@SpringBootApplication(scanBasePackages = ["com.example"])
class AlgorithmApplication

fun main(args: Array<String>) {
    runApplication<AlgorithmApplication>(*args)
}