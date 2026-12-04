fun main() {
    val name = "Faizan"
    val marks = 85
    val total = 100

    // 1. Simple Variable ($varName) -> Inserts variable value directly
    println("Student: $name")

    // 2. Expression / Math (${expression}) -> Evaluates logic inside braces
    println("Percentage: ${(marks * 100) / total}%")

    // 3. Object Property & Method Call (${obj.prop}) -> Accesses properties/functions
    println("Name Length: ${name.length}, Uppercase: ${name.uppercase()}")

    // 4. Conditional Logic inside String (${if/else})
    println("Status: ${if (marks >= 40) "Pass" else "Fail"}")

    // 5. Multiline / Raw String ("""...""") -> Supports interpolation across lines
    val report = """
        |--- Score Card ---
        |Name   : $name
        |Result : ${marks}/${total}
    """.trimMargin()
    println(report)

    // 6. Escaping '$' (Printing a literal '$' sign)
    println("Course Fee: \$500")          // In normal string: use backslash \$
    println("""Price: ${'$'}500""")      // In raw string ("""): use ${'$'}

    //Note: Under the Hood: In modern Kotlin bytecode, string templates compile using Java's StringConcatFactory (invokedynamic), making them faster and cleaner than + concatenation.
}