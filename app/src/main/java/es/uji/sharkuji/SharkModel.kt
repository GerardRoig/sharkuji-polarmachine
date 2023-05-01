package es.uji.sharkuji

import android.graphics.Bitmap
import com.jcamenatuji.sharkuji.controller.Direction
import es.uji.vj1229.framework.AnimatedBitmap
import java.lang.Math.random
import kotlin.math.absoluteValue
import kotlin.math.sqrt
import kotlin.math.pow
import kotlin.math.sign

class SharkModel {

    private enum class GameState {
        WAITING,
        PLAYING,
        ENDGAME
    }
    private var state = GameState.WAITING

    fun isWaiting() : Boolean {
        return state == GameState.WAITING
    }
    fun isPlaying() : Boolean {
        return state == GameState.PLAYING
    }
    fun isEndGame() : Boolean {
        return state == GameState.ENDGAME
    }

    var parallaxSpeedX = 0.1f

    var direction : Direction = Direction.RIGHT
    var dir = 2
    var click = 0

    var sharkPosX = Assets.normalizeSize(220f)
    var sharkPosY = Assets.normalizeSize(200f)
    var sharkSpeed = 0f
    var sharkSpeedX = 0f
    var sharkSpeedY = 0f

    var coinPosX = -Assets.normalizeSize(100f)
    var coinPosY = Assets.normalizeSize(100f)
    var coinSpeedX = 0f
    var coinSpeedY = 0f
    var coinsCollected = 0

    var minePosX = -Assets.normalizeSize(100f)
    var minePosY = 0f
    var mineSpeed = Assets.normalizeSize(1f)

    var anglerPosX = -Assets.normalizeSize(100f)
    var anglerPosY = -Assets.normalizeSize(200f)
    var anglerSpeedX = 0f
    var anglerSpeedY = 0f

    var wormPosX = -Assets.normalizeSize(100f)
    var wormPosY = 0f
    var wormSpeedX = 0f
    var wormSpeedY = 0f

    var dolphPosX = -Assets.normalizeSize(100f)
    var dolphPosY = Assets.normalizeSize(300f)
    var dolphSpeedX = 0f
    var dolphSpeedY = 0f

    var hippoPosX = -Assets.normalizeSize(100f)
    var hippoPosY = Assets.normalizeSize(400f)
    var hippoSpeedX = 0f
    var hippoSpeedY = 0f

    var submarinePosX = -Assets.normalizeSize(100f)
    var submarineSpeedX = Assets.normalizeSize(1f)

    var bloodPosX = 0f
    var bloodPosY = 0f
    var bite = false

    var boomPosX = -Assets.normalizeSize(100f)
    var boomPosY = 0f
    var boom = false
    var shot = false

    var sharkHP = 100
    var lifeTimer = 0f
    var dead = false

    val limitScreen = Assets.normalizeSize(100f)

    fun onUpdate() {

        if (sharkSpeed > Assets.normalizeSize(1.5f))
            sharkSpeed -= Assets.normalizeSize(0.005f)

        if (click == 1) {
            reStart()
        }

        if (isPlaying()){
            if (direction == Direction.LEFT){
                parallaxSpeedX = -Assets.normalizeSize(0.2f)
                sharkSpeedX = -sharkSpeed
                sharkSpeedY = 0f
                dir = 1
            }
            if (direction == Direction.RIGHT){
                parallaxSpeedX = Assets.normalizeSize(0.2f)
                sharkSpeedX = sharkSpeed
                sharkSpeedY = 0f
                dir = 2
            }
            if (direction == Direction.UP){
                sharkSpeedY = -sharkSpeed
                sharkSpeedX = 0f
                dir = 0
            }
            if (direction == Direction.DOWN){
                sharkSpeedY = sharkSpeed
                sharkSpeedX = 0f
                dir = 3
            }
        }

    }

    fun mineCollision(screenWidth: Float, screenHeight: Float): Boolean{

        //Submarine Respawn
        if (submarinePosX > Assets.normalizeSize(screenWidth +20f))
            submarinePosX = -Assets.normalizeSize(100f)

        if (minePosY > screenHeight){
            Shoot()
        }

        val sharkWidth = Assets.sharkAnimation.currentFrame.width
        val sharkHeight = Assets.sharkAnimation.currentFrame.height
        val sharkX = sharkPosX + sharkWidth / 2.0
        val sharkY = sharkPosY + sharkHeight / 2.0

        val mineWidth = Assets.mineAnimation.currentFrame.width
        val mineHeight = Assets.mineAnimation.currentFrame.height
        val mineX = minePosX + mineWidth / 2.0f
        val mineY = minePosY + mineHeight / 2.0f

        val distanceX = kotlin.math.abs(sharkX - mineX)
        val distanceY = kotlin.math.abs(sharkY - mineY)
        val horizontal = distanceX > distanceY
        val distance = sqrt(distanceX.pow(2) + distanceY.pow(2))
        val thresholdX = ((sharkWidth + sharkHeight + mineWidth + mineHeight) / 4.0) - Assets.normalizeSize(20f)
        val thresholdY = thresholdX - Assets.normalizeSize(40f)

        if ((horizontal && (distance < thresholdX) && (dir == 1 || dir == 2))
            || (!horizontal && (distance < thresholdY) && (dir == 0 || dir == 3))) {
            //BOOM
            if (sharkHP - 30 <= 1) sharkHP = 1
            else  sharkHP -= 30

            Assets.explosionAnimation.restart()
            boomPosX = minePosX + 10
            boomPosY = minePosY
            boom = true
            minePosX = 0f
            minePosY = 0f
            shot = false
            return true
        }
        return false
    }

    fun foodCollision(screenWidth: Float, screenHeight: Float){

        var pair: Pair<Float,Float>

        if(checkFood(Assets.coinAnimation, coinPosX, coinPosY, true) && coinsCollected < 9)
            coinsCollected += 1

        if (checkFood(Assets.coinAnimation, coinPosX, coinPosY, true)
            || (coinPosX <= -limitScreen) || (coinPosX >= screenWidth + limitScreen) || (coinPosY <= -limitScreen) || (coinPosY >= screenHeight + limitScreen)){

            pair = randomPair()

            if(pair.first.sign == 1.0f){
                coinPosX = - Assets.coinAnimation.currentFrame.width.toFloat() -20f
            }
            else coinPosX = screenWidth + 20f

            coinPosY = random().toFloat()-0.5f * screenHeight * 0.2f + screenHeight/2
            coinSpeedX = pair.first
            coinSpeedY = pair.second
        }

        if (checkFood(Assets.anglerAnimation, anglerPosX, anglerPosY, false)
            || (anglerPosX <= -limitScreen) || (anglerPosX >= screenWidth + limitScreen) || (anglerPosY <= -limitScreen) || (anglerPosY >= screenHeight + limitScreen)){
            Assets.bloodAnimation.restart()
            bloodPosX = anglerPosX
            bloodPosY = anglerPosY
            bite = true
            pair = randomPair()

            if(pair.first.sign == 1.0f){
                anglerPosX = - Assets.anglerAnimation.currentFrame.width.toFloat() -20f
            }
            else anglerPosX = screenWidth + 20f

            anglerPosY = random().toFloat()-0.5f * screenHeight * 0.2f + screenHeight/2
            anglerSpeedX = pair.first
            anglerSpeedY = pair.second
        }

        if (checkFood(Assets.wormAnimation, wormPosX, wormPosY, false)
            || (wormPosX <= -limitScreen) || (wormPosX >= screenWidth + limitScreen) || (wormPosY <= -limitScreen) || (wormPosY >= screenHeight + limitScreen)){
            Assets.bloodAnimation.restart()
            bloodPosX = wormPosX
            bloodPosY = wormPosY
            bite = true
            pair = randomPair()

            if(pair.first.sign == 1.0f){
                wormPosX = - Assets.wormAnimation.currentFrame.width.toFloat() -20f
            }
            else wormPosX = screenWidth + 20f

            wormPosY = random().toFloat()-0.5f * screenHeight * 0.2f + screenHeight/2
            wormSpeedX = pair.first
            wormSpeedY = pair.second
        }

        if (checkFood(Assets.dolphAnimation, dolphPosX, dolphPosY, false)
            || (dolphPosX <= -limitScreen) || (dolphPosX >= screenWidth + limitScreen) || (dolphPosY <= -limitScreen) || (dolphPosY >= screenHeight + limitScreen)){
            Assets.bloodAnimation.restart()
            bloodPosX = dolphPosX
            bloodPosY = dolphPosY
            bite = true
            pair = randomPair()

            if(pair.first.sign == 1.0f){
                dolphPosX = - Assets.dolphAnimation.currentFrame.width.toFloat() -20f
            }
            else dolphPosX = screenWidth + 20f

            dolphPosY = random().toFloat()-0.5f * screenHeight * 0.2f + screenHeight/2
            dolphSpeedX = pair.first
            dolphSpeedY = pair.second
        }

        if (checkFood(Assets.hippoAnimation, hippoPosX, hippoPosY, false)
            || (hippoPosX <= -limitScreen) || (hippoPosX >= screenWidth + limitScreen) || (hippoPosY <= -limitScreen) || (hippoPosY >= screenHeight + limitScreen)){
            Assets.bloodAnimation.restart()
            bloodPosX = hippoPosX
            bloodPosY = hippoPosY
            bite = true
            pair = randomPair()

            if(pair.first.sign == 1.0f){
                hippoPosX = - Assets.hippoAnimation.currentFrame.width.toFloat() -20f
            }
            else hippoPosX = screenWidth + 20f

            hippoPosY = random().toFloat()-0.5f * screenHeight * 0.2f + screenHeight/2
            hippoSpeedX = pair.first
            hippoSpeedY = pair.second
        }
    }

    private fun checkFood(foodAnimation: AnimatedBitmap, foodPosX: Float, foodPosY: Float, coin : Boolean): Boolean{

        //HEAD COLLIDER
        val sharkWidth = Assets.sharkAnimation.currentFrame.width
        val sharkHeight = Assets.sharkAnimation.currentFrame.height
        var sharkX = sharkPosX + sharkWidth / 2.0
        var sharkY = sharkPosY + sharkHeight / 2.0
        if (direction == Direction.LEFT){
            sharkX = (sharkPosX + sharkWidth / 2.0) - Assets.normalizeSize(50f)
            sharkY = sharkPosY + sharkHeight / 2.0
        }
        if (direction == Direction.RIGHT){
            sharkX = (sharkPosX + sharkWidth / 2.0) + Assets.normalizeSize(50f)
            sharkY = sharkPosY + sharkHeight / 2.0
        }
        if (direction == Direction.UP){
            sharkX = sharkPosX + sharkWidth / 2.0
            sharkY = (sharkPosY + sharkHeight / 2.0) - Assets.normalizeSize(50f)
        }
        if (direction == Direction.DOWN){
            sharkX = sharkPosX + sharkWidth / 2.0
            sharkY = (sharkPosY + sharkHeight / 2.0) + Assets.normalizeSize(50f)
        }

        val foodWidth = foodAnimation.currentFrame.width
        val foodHeight = foodAnimation.currentFrame.height
        val foodX = foodPosX + foodWidth / 2.0
        val foodY = foodPosY + foodHeight / 2.0

        val distance = sqrt((sharkX - foodX).pow(2) + (sharkY - foodY).pow(2))
        val thresholdShark = ((sharkWidth + sharkHeight + foodWidth + foodHeight) / 4.0) - Assets.normalizeSize(55f)

        if (distance < thresholdShark) {
            if (!coin) sharkHP += 10
            return true
        }
        return false
    }

    private fun randomPair(): Pair<Float,Float>{
        var randomX = random() - 0.5
        randomX = randomX.sign * (randomX.absoluteValue + 0.3)
        var randomY = random() - 0.5
        randomY = randomY.sign * (randomY.absoluteValue + 0.2)

        return Pair(Assets.normalizeSize(randomX.toFloat()),Assets.normalizeSize(randomY.toFloat()))
    }

    fun Shoot(){
        shot = true
        minePosX = submarinePosX +20f
        minePosY = 0f

        if (sharkPosY < Assets.normalizeSize(60f)){ //Don't shoot if shark is close to submarine
            minePosX = -Assets.normalizeSize(100f)
            minePosY = Assets.normalizeSize(300f)
        }
    }

    fun lifeShark(deltaTime: Float) {
        lifeTimer += deltaTime
        if (sharkHP > 100) sharkHP = 100
        if (lifeTimer >= 1.0f) {
            if (sharkHP - 1 < 1) sharkHP = 1
            else sharkHP -= 1
            lifeTimer = 0f
        }
        if (sharkHP <= 1) {
            dead = true
            Assets.bloodAnimation.restart()
            state = GameState.ENDGAME
            click = 0
        }
        Assets.lifeImage = Bitmap.createScaledBitmap(
            Assets.originalLifeImage,
            Assets.normalizeSize(Assets.originalLifeImage.width * sharkHP/100f).toInt(),
            Assets.normalizeSize(Assets.originalLifeImage.height.toFloat()).toInt() ,
            false)
    }
    private fun reStart() {
        sharkHP = 100

        dir = 2

        sharkPosX = Assets.normalizeSize(220f)
        sharkPosY = Assets.normalizeSize(200f)
        sharkSpeed = 0f
        sharkSpeedX = 0f
        sharkSpeedY = 0f

        coinPosX = -Assets.normalizeSize(100f)
        coinPosY = Assets.normalizeSize(100f)
        coinSpeedX = 0f
        coinSpeedY = 0f
        coinsCollected = 0

        minePosX = -Assets.normalizeSize(100f)
        minePosY = 0f
        mineSpeed = Assets.normalizeSize(1f)

        anglerPosX = -Assets.normalizeSize(100f)
        anglerPosY = -Assets.normalizeSize(200f)
        anglerSpeedX = 0f
        anglerSpeedY = 0f

        wormPosX = -Assets.normalizeSize(100f)
        wormPosY = 0f
        wormSpeedX = 0f
        wormSpeedY = 0f

        dolphPosX = -Assets.normalizeSize(100f)
        dolphPosY = Assets.normalizeSize(300f)
        dolphSpeedX = 0f
        dolphSpeedY = 0f

        hippoPosX = -Assets.normalizeSize(100f)
        hippoPosY = Assets.normalizeSize(400f)
        hippoSpeedX = 0f
        hippoSpeedY = 0f

        submarinePosX = -Assets.normalizeSize(100f)

        bloodPosX = 0f
        bloodPosY = 0f
        bite = false

        boomPosX = -Assets.normalizeSize(100f)
        boomPosY = 0f
        boom = false
        shot = false

        sharkHP = 100
        lifeTimer = 0f
        dead = false
        Assets.sharkAnimation = Assets.sharkAnimationRight
        direction = Direction.RIGHT
        state = GameState.PLAYING
    }
}