fun main() {
    // 1. FOR LOOP WITH RANGES (.., until, downTo, step)
    for (i in 1..5) print("$i ")              // 1 2 3 4 5 (Includes 5)
    println()

    for (i in 1 until 5) print("$i ")         // 1 2 3 4   (Excludes 5)
    println()
    for (i in 1..<5) print("$i ")              // 1 2 3 4  ((Excludes 5; modern: 1..<5)
    println()


    for (i in 5 downTo 1 step 2) print("$i ") // 5 3 1     (Counts backward by 2)
    println()

    // 2. FOR LOOP OVER ITEMS & INDICES (String / List / Array)
    val langs = listOf("Kotlin", "Java", "C++")
    for (lang in langs) {
        print("$lang ")                       // Iterates values directly
    }
    println()

    for ((index, value) in langs.withIndex()) {
        println("Index $index -> $value")     // Gives both index & value cleanly
    }

    // 3. WHILE LOOP (Entry-controlled: checks condition before running)
    var count = 3
    while (count > 0) {
        print("Count: $count | ")
        count--
    }
    println()

    // 4. DO-WHILE LOOP (Exit-controlled: guaranteed to run at least once)
    var num = 10
    do {
        println("Runs once even though condition is false: $num")
    } while (num < 5)

    // 5. BREAK, CONTINUE & LABELED JUMPS (outer@)
    outer@ for (row in 1..3) {
        for (col in 1..3) {
            if (col == 2) continue            // Skips col 2 in inner loop
            if (row == 2 && col == 3) break@outer // Exits BOTH loops immediately
            print("($row,$col) ")
        }
    }
}