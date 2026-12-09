fun main() {
    val marks = 82

    // 1. STANDARD IF - ELSE IF - ELSE (Statement Mode)
    if (marks >= 90) {
        println("Grade: A+")
    } else if (marks >= 75) {
        println("Grade: A")
    } else {
        println("Grade: B")
    }

    // 2. IF-ELSE AS AN EXPRESSION (Replaces Ternary Operator 'a ? b : c')
    // Rule: 'else' is mandatory; last line of block is returned
    val status = if (marks >= 40) "Pass" else "Fail"
    println("Status: $status")
    println(if(status == "Pass") "Yes" else "No") //we can also directly write expression in the print statement.

    // 3. WHEN WITH ARGUMENT (Replaces Java 'switch' - supports commas, ranges, types)
    val day = 6
    val dayType = when (day) {      //when as an expression
        1, 2, 3, 4, 5 -> "Weekday"             // Multiple values separated by comma
        in 1 until 6 -> "Weekday"         // It range from 1 to 5 not include 6 , 1 <= day < 6
        in 6..7 -> "Weekend"                   // Range check using 'in'
        !in 1..7 -> "Invalid Day"              // Negated range check
        else -> "Unknown"                      // Mandatory when assigning to a variable
    }
    println("Day $day is: $dayType")

    // 4. WHEN WITH TYPE CHECKING ('is') & MULTI-LINE BLOCKS
    val input: Any = "Kotlin"
    when (input) {      //when as a Statement
        is Int -> println("Number doubled: ${input * 2}")
        is String -> {
            val upper = input.uppercase()
            println("Text: $upper")            // Multi-line block uses { }
        }
        else -> println("Other type")
    }

    // 5. WHEN WITHOUT ARGUMENT (Cleaner replacement for long if-else-if chains)
    val a = 15
    val b = 20
    val compareResult = when {
        a > b -> "$a is greater"
        a < b -> "$b is greater"
        else -> "Both are equal"
    }
    println(compareResult)

    // 6. CAPTURING SUBJECT VARIABLE INSIDE WHEN (Keeps variable scope clean)
    //subject variable: A subject variable is a variable declared directly inside the parentheses of a when expression.
    when (val bonusMarks = marks + 5) { //bonusMarks = 82 + 5 = 87
        in 85..100 -> println("Distinction with bonus: $bonusMarks") // it prints Distinction with bonus: 87
        else -> println("Final score: $bonusMarks")
    }
}