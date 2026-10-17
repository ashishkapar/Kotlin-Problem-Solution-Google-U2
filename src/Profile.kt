fun main() {
    val amanda = Person("Amanda", 33, "play tennis", null)
    val atiqah = Person("Atiqah", 28, "climb", amanda)

    amanda.showProfile()
    atiqah.showProfile()
}


class Person(val name: String, val age: Int, val hobby: String?, val referrer: Person?) {
    fun showProfile() {
        println("Name: $name\nAge: $age")
        if (hobby!=null){
            if (referrer!=null){
                if (referrer.hobby!= null){
                    println("Likes to $hobby. Has a referrer named ${referrer.name}, who likes to ${referrer.hobby}")
                }
                else{
                    println("Likes to $hobby. Has a referrer named ${referrer.name}.")
                }
            }
            else{
                println("Likes to $hobby. Doesn't have a referrer")
            }
        }
        else{
            if (referrer!=null){
                if (referrer.hobby!= null){
                    println("Doesn't have a hobby. Has a referrer named ${referrer.name}, who likes to ${referrer.hobby}")
                }
                else{
                    println("Doesn't have a hobby. Has a referrer named ${referrer.name}.")
                }
            }
            else{
                println("Doesn't have a hobby. Doesn't have a referrer")
            }
        }
    }
}