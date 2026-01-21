package com.example.runner

import com.example.algo.Solver
import org.springframework.boot.CommandLineRunner
import org.springframework.context.annotation.Profile
import org.springframework.stereotype.Component

@Profile("algo")
@Component
class AlgorithmRunner(
    private val solvers: List<Solver>
): CommandLineRunner {
    override fun run(vararg args: String) {
        val solverId = args.firstOrNull()

        if (solverId.isNullOrBlank()) {
            println("Usage: --spring.profiles.active=algo <solverId>")
            println("Available solvers:")
            solvers
                .sortedBy { it.id() }
                .forEach { println(" - ${it.id()}") }
            return
        }

        val solver = solvers.firstOrNull { it.id() == solverId }
            ?: error("No solver found: $solverId")

        solver.solve()
    }
}