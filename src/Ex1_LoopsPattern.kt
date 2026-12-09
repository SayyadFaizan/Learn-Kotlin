fun main() {
//    1.
//    1 2 3 4
//    1 2 3 4
//    1 2 3 4
//    1 2 3 4
    for (i in 1..4){
        for (j in 1..4){
            print("$j ")
        }
        println()
    }

//    2.
//    1 1 1 1
//    2 2 2 2
//    3 3 3 3
//    4 4 4 4
    for (i in 1..4){
        for (j in 1..4){
            print("$i ")
        }
        println()
    }


//    3.
//    1
//    1 2
//    1 2 3
//    1 2 3 4
    for (i in 1..4){
        for (j in 1..i){
            print("$j ")
        }
        println()
    }

//    4.
//    1
//    2 2
//    3 3 3
//    4 4 4 4
    for (i in 1..4){
        for (j in 1..i){
            print("$i ")
        }
        println()
    }

//    5.
//    1
//    1 2
//    1 2 3
//    1 2 3 4
    for (i in 1..4){
        for (j in 1..4-i){
            print(" ")
        }
        for (k in 1..i){
            print("$k ")
        }
        println()
    }

//    6.
//        *
//       * *
//      * * *
//     * * * *
//      * * *
//       * *
//        *
    for (i in 1..4){
        for (j in 1..4-i){
            print(" ")
        }
        for (k in 1..i){
            print("* ")
        }
        println()
    }
    for (i in 1..4){
        for (j in 1..i){
            print(" ")
        }
        for (k in 1..4-i){
            print("* ")
        }
        println()
    }

}