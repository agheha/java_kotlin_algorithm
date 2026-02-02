package com.example.algo

interface Solver {
    // ID entered when running
    fun id(): String

    fun solve()

    /*
        실행 방법
        - kotlin
        ./gradlew bootRun --args='--spring.profiles.active=algo lc-1-kt'

        - java
        ./gradlew bootRun --args='--spring.profiles.active=algo lc-1-java'

     */
}