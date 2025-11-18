

open class SmartDevice constructor(val name:String,val category:String){
   
    var deviceStatus = "online" //mutable
   
    constructor(name:String,category:String, statusCode:Int):this(name, category){
        deviceStatus = when(statusCode){
            0 -> "offline"
            1 -> "online"
            else -> "unknown"
        }
    }


    // var speakerVolume = 2
    // set(volume){
    //     if(volume in 0..100){
    //         field = volume
    //     }
    // }

    fun turnOn(){
        println("i am turning on.....")
    }

    fun turnOff(){
        println("i am turning off.....")
    }
}

// IS-A RELATIONSHIP
class SmartTv(deviceName:String,deviceCategory:String)
      :SmartDevice(name=deviceName,category=deviceCategory){

        var speakerVolume = 3
        set(volume){
            if(volume in 0..100){
                field = volume;
            }
        }

        var channelNumber = 20
        set(channel){
            if(channel in 0..100){
                field = channel;
            }
        }

        fun setSpeakerVolume(){
            speakerVolume++;

            println("Speaker volume increased to $speakerVolume.")
        }

        fun nextChannel(){
            channelNumber++

            println("Channel number increased to $channelNumber.")
        }
}

// IS-A RELATIONSHIP
class SmartLight(deviceName:String,deviceCategory:String):
      SmartDevice(name=deviceName,category=deviceCategory){

        var brightness = 0
        set(brightnessLevel){
            if(brightness in 0..100){
                field = brightnessLevel
            }
        }

        fun increaseBrightness(){
            brightness++;
            println("Brightness increased to $brightness");

        }
}

// HAS-A
class SmartHome(val hisense:SmartTv, val zigbee:SmartLight){
    fun turnOnTv(){
        hisense.turnOn()
    }
    fun turnOffTv(){
        hisense.turnOff()
    }
    fun turnOnLight(){
        zigbee.turnOn()
    }
    fun turnOffLight(){
        zigbee.turnOff()
    }

    fun increaseLightBrightness(){
        zigbee.increaseBrightness()
    }

    fun increaseTvSpeakerVolume(){
        hisense.setSpeakerVolume()
    }
    fun changeTvChannel(){
        hisense.nextChannel()
    }

    fun turnOffAll(){
        turnOffTv()
        turnOffLight() 
    }
}

fun main(){
    val kamauSmartHome = SmartHome(SmartTv("hisense","watching netflix"),SmartLight("zigbee","lighting"))

    kamauSmartHome.turnOnTv()
    kamauSmartHome.turnOnLight()
    kamauSmartHome.increaseTvSpeakerVolume()
}