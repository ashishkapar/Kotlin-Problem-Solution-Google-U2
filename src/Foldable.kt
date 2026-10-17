open class Phone(var isScreenLightOn: Boolean = false){
    open fun switchOn() {
        isScreenLightOn = true
    }

    fun switchOff() {
        isScreenLightOn = false
    }

    fun checkPhoneScreenLight() {
        val phoneScreenLight = if (isScreenLightOn) "on" else "off"
        println("The phone screen's light is $phoneScreenLight.")
    }
}

class FoldablePhone(isScreenLightOn: Boolean = false, val isFolded: Boolean):Phone(isScreenLightOn){
    override fun switchOn(){
        if (!isFolded){
            super.switchOn()
        }
    }

}


fun main(){

    val foldablePhone = FoldablePhone(isScreenLightOn = false, isFolded = true)
    foldablePhone.switchOn()
    foldablePhone.checkPhoneScreenLight()
    foldablePhone.switchOff()

}