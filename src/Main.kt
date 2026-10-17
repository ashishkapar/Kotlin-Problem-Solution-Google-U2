fun main() {
    val treatFunction = trickOrTreat(false, { "$it quarters" })
    val trickFunction = trickOrTreat(true, null)
    repeat(5){
        treatFunction()
    }
    trickFunction()
}

fun trickOrTreat(isTrick: Boolean, extraTreats: ((Int) -> String)?):()->Unit{
    if (isTrick){
        return trick

    }
    else{
        if (extraTreats!= null){
            println(extraTreats(5))
        }
        return treat
    }
}


val trick: ()-> Unit = {
    println("no treats")
}

val treat: ()->Unit = {
    println("Take the Candies")
}