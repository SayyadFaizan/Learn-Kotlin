// Compile-time constant (Top-level / object only)
//The compiler replaces the variable with the hardcoded value "KotlinNotes" in the .class bytecode, Avoids runtime memory lookups and getter overhead.
//it can only hold primitive types or String.
const val APP_NAME = "KotlinNotes"

fun main() {
    // 1. Mutability (val vs var)
    val fixedId = 101          // Read-only (cannot be changed)
    var counter = 1            // Mutable (can be reassigned)
    counter = 2

    // 2. Signed Integer Types
    val b: Byte = 127                  // 8-bit
    val s: Short = 32000               // 16-bit
    val i: Int = 100000                // 32-bit (Default)
    val l: Long = 9000000000L          // 64-bit (Requires 'L')

    // 3. Unsigned Integer Types (Positive only)
    val ub: UByte = 255u               // 8-bit  (Requires 'u')
    val us: UShort = 65000u            // 16-bit
    val ui: UInt = 4000000000u         // 32-bit
    val ul: ULong = 18000000000000uL   // 64-bit

    // 4. Floating-Point Types (Decimals)
    val f: Float = 9.81f               // 32-bit (Requires 'f')
    val d: Double = 3.1415926535       // 64-bit (Default)

    // 5. Character & String (Reference/Text)
    val grade: Char = 'A'              // Single 16-bit Unicode char
    val course: String = "Android Dev" // Immutable text sequence

    // 6. Boolean (Logical)
    val isReady: Boolean = true        // true or false

    // 7. Nullable Reference & Type Conversion
    var nullableText: String? = null   // '?' allows null values, by default kotlin variable are non-nullable
    val num : Int = 2
    val convertedLong: Long = num.toLong() // Explicit conversion required, we used this because all types in kotlin are object.

    // Output using String Templates ($variable)
    println("$APP_NAME | ID: $fixedId | Counter: $counter")
    println("Signed: $b, $s, $i, $l")
    println("Unsigned: $ub, $us, $ui, $ul")
    println("Decimals: $f, $d")
    println("Text & Bool: $grade, $course, Ready = $isReady")
    println("Nullable: $nullableText | Converted: $convertedLong")
}