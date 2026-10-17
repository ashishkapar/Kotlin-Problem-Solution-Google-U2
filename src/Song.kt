

class Song(
    val title:String,
    val artist:String,
    val yearPublished:Int,
    var playCount:Int
){
    var isPopularSong: Boolean? = null

    fun isPopular(){
        if (playCount<1000){
            isPopularSong = false
            println("The song is not Popular")
        }
        else{
            isPopularSong = true
            println("The song is Popular")
        }
    }
    fun printDescription(){
        println("$title, performed by $artist, was released in [year published].")
    }

}

fun main(){
    val song = Song("Solo","Future",1969,2000)
}