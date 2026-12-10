/*
Part 1: Basic Functions
    1. Introduction to Functions
    2. Function Declaration and Calling
    3. Parameters and Arguments
    4. Multiple Parameters
    5. Default Arguments
    6. Named Arguments
    7. Return Types (Unit and Other Types)
    8. Return Statement
    9. Single-Expression Functions
    10. Function Overloading
    11. Local and Nested Functions
    12. Recursive Functions
Part 2: Advanced Functions
    1. Assigning Functions to Variables
    2. Function Types
    3. Function References (::)
    4. Lambda Expressions
    5. Anonymous Functions
    6. Higher-Order Functions
    7. Extension Functions
    8. Extension Properties
    9. Collection Functions
       - forEach()
       - map()
       - filter()
       - find()
       - any()
       - sortedBy()
    10. Scope Functions
        - let()
        - run()
        - with()
        - apply()
        - also()
    11. Inline Functions (Basic Understanding)
 */


// 1 & 2. INTRODUCTION, DECLARATION & CALLING (No return value -> defaults to 'Unit')
fun sayHello() {
    println("Hello, Kotlin!")
}

// 3 & 4. PARAMETERS (always 'val'), MULTIPLE PARAMETERS & RETURN TYPE (: Int)
fun multiply(a: Int, b: Int): Int {
    // 8. RETURN STATEMENT (Mandatory inside { } block bodies)
    return a * b
}

// 7. EXPLICIT UNIT RETURN TYPE (Same as omitting ': Unit')
fun logStatus(code: Int): Unit {
    println("Status Code: $code")
}

// 5 & 6. DEFAULT ARGUMENTS (Fallback values if caller skips them)
fun createProfile(name: String, role: String = "Android Dev", expYears: Int = 0) {
    println("Name: $name | Role: $role | Exp: $expYears yrs")
}

// 9. SINGLE-EXPRESSION FUNCTION (Uses '=' instead of { }; return type is inferred)
fun square(n: Int) = n * n

// 10. FUNCTION OVERLOADING (Same name, different parameter types or count)
fun formatData(id: Int) = "ID-#$id"
fun formatData(tag: String) = "TAG-[$tag]"

// 11. LOCAL / NESTED FUNCTION (Helper function hidden inside outer function)
fun registerUser(username: String, password: String) {
    // Local function directly accesses outer parameters (username, password)
    fun isValid(text: String) = text.length >= 4

    if (isValid(username) && isValid(password)) {
        println("User '$username' registered!")
    } else {
        println("Registration failed: Minimum 4 characters required.")
    }
}

// 12. RECURSIVE FUNCTION (Function calls itself; 'tailrec' optimizes memory)
tailrec fun factorial(n: Int, accumulator: Long = 1): Long {
    return if (n <= 1) accumulator else factorial(n - 1, n * accumulator)
}

fun main() {
    sayHello()                                      // Basic call
    println("Multiply: ${multiply(4, 5)}")          // Multiple args -> 20
    logStatus(200)                                  // Unit function

    // Default & Named Arguments (Topic 5 & 6)
    createProfile("Faizan")                         // Uses defaults: Android Dev, 0 yrs
    createProfile("Faizan", role = "Backend dev", 2)    // Named args
    /*
    Remember
       - Positional argument: Value passed according to parameter position.
       - Named argument: Value passed using the parameter name (name = "Junaid").
       - Kotlin allows some positional arguments after named arguments, provided the order is correct.
    */


    // Single-Expression & Overloading (Topic 9 & 10)
    println("Square: ${square(6)}")                 // 36
    println(formatData(101))                        // Calls Int overload  -> ID-#101
    println(formatData("KOTLIN"))                   // Calls String overload -> TAG-[KOTLIN]

    // Local & Recursive Functions (Topic 11 & 12)
    registerUser("Junaid", "1234")                    // Calls nested validator
    println("Factorial of 5: ${factorial(5)}")      // 120
}