package com.example.runner

import com.example.algo.Solver
import org.springframework.boot.CommandLineRunner
import org.springframework.stereotype.Component

@Component
class AlgorithmRunner(
    private val solvers: List<Solver>
): CommandLineRunner {
    override fun run(vararg args: String) {
        val solverId = args.firstOrNull()?.trim()

        println("RAW args = ${args.joinToString()}")
        println("Registered solvers (${solvers.size}):")
        solvers.sortedBy { it.id() }.forEach { s ->
            println(" - ${s.id()}  (${s.javaClass.name})")
        }

        if (solverId.isNullOrBlank()) {
            println("Available solvers:")
            solvers
                .sortedBy { it.id() }
                .forEach { println(" - ${it.id()}") }
            return
        }

        val solver = solvers.firstOrNull { it.id() == solverId }
        if (solver == null) {
            error(
                "No solver found: '$solverId'. " +
                    "Available: ${solvers.joinToString { it.id() }}"
            )
        }

        solver.solve()
    }
}