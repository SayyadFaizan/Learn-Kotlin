fun main() {
    //Unary operators(+, -, ++, --, !): It means we can perform operation on single variable.
    val p = 12
    println(+p) // +12
    println(-p) // -12
    //note: Unary operators operate on a single operand, whereas binary operators operate on two operands.



    // 1. ARITHMETIC OPERATORS -> Perform basic math (+, -, *, /, %)
    val a = 10
    val b = 3
    println("Math: ${a + b}, ${a - b}, ${a * b}, ${a / b}, Rem: ${a % b}") // 13, 7, 30, 3, Rem: 1

    // 2. ASSIGNMENT & UNARY OPERATORS -> Update or modify single variables
    var x = 5
    x += 3         // Shorthand for x = x + 3 -> 8 (Also: -=, *=, /=, %=)
    println(x++)   // Post-increment (+1) Increment after use that way is print 8 -> 9 (Also: -- for -1)
    println("x = $x, Negate = ${-x}") // x = 9, Negate = -9

    // 3. COMPARISON & EQUALITY -> Returns Boolean (true/false)
    val n1 = 1000
    val n2 = 1000
    println("Compare: ${a > b}, ${a != b}")    // true, true (Also: <, >=, <=)
    println("Value (==): ${n1 == n2}")         // true  (Compares actual value)
    println("Memory (===): ${n1 === n2}")      // false (Compares memory location)

    // 4. LOGICAL OPERATORS -> Combine multiple true/false conditions
    val t = true
    val f = false
    println("AND: ${t && f}, OR: ${t || f}, NOT: ${!f}") // false, true, true

    // 5. RANGE & MEMBERSHIP -> Create number ranges and check if value exists inside
    val score = 75
    println("In 40..100: ${score in 40..100}")  // true  ('..' includes 100)
    println("Not in 0..39: ${score !in 0..39}")// true  ('!in' checks outside range)

    // 6. NULL-SAFETY OPERATORS -> Handle nullable (?) variables without crashing
    val name: String? = null
    println("Safe Call (?.): ${name?.length}")          // null (Skips .length safely)
    println("Elvis (?:): ${name ?: "Guest"}")           // Guest (Uses backup value if null)
    val sureName: String? = "Faizan"
    println("Force Non-Null (!!): ${sureName!!.length}") // 6 (Crashes if variable is null)

    // 7. TYPE CHECK & SAFE CAST -> Check or convert variable data types
    //Type Check(is, !is): check whether the variable has this data type or not, return boolean value
    val text = "Kotlin"
    println("Is String: ${text is String}") // true
    //println("Not Int: ${text !is Int}")   //Throw error because it always return true , string can't be int.

    //Type Cast: Type casting means treating a value as another compatible data type without changing its actual value.
    val num1 = 12
    //val num2: String = num1 as String //throws a runtime error because we can't treat int as string , that way we use safe cast 'as?'
    val castNum: Int? = text as? Int                     // Safe cast: returns null instead of crash
    println("Safe Cast Result: $castNum")                // null

    // 8. BITWISE OPERATORS -> Binary bit-level math on Int/Long (words instead of symbols)
    val num = 4                                          // Binary: 0100
    println("Shift Left (shl): ${num shl 1}")            // 8  (0100 -> 1000)
    println("Shift Right (shr): ${num shr 1}")           // 2  (0100 -> 0010)
    println("Bitwise AND/OR: ${5 and 3}, ${5 or 3}")     // 1, 7 (0101 & 0011 = 0001(1); 0101 | 0011 = (0111)7)
}