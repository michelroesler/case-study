package de.michelroesler.casestudy

import org.springframework.boot.autoconfigure.SpringBootApplication
import org.springframework.boot.runApplication

@SpringBootApplication
class CasestudyApplication

fun main(args: Array<String>) {
    runApplication<CasestudyApplication>(*args)
}
