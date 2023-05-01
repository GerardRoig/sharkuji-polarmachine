package es.uji.sharkuji

import android.content.Context
import android.graphics.Bitmap
import android.graphics.Canvas
import android.graphics.Color
import android.media.AudioAttributes
import android.media.SoundPool
import android.os.Bundle
import es.uji.vj1229.framework.AnimatedBitmap
import es.uji.vj1229.framework.GameActivity
import es.uji.vj1229.framework.Graphics

const val STAGE_WIDTH = 480
const val STAGE_HEIGHT = 320

class MainActivity : GameActivity(), SharkView {
    companion object {
        private const val BACKGROUND_COLOR = Color.BLUE
    }
    var screenWidth = 0f
    var screenHeight = 0f
    var scaleX = 0f
    var scaleY = 0f

    lateinit var graphics: Graphics
    private lateinit var canvas: Canvas
    private val model = SharkModel()

    private lateinit var soundPool: SoundPool

    private var sharkAnimation: AnimatedBitmap? = null
    private var coinAnimation: AnimatedBitmap? = null
    private var mineAnimation: AnimatedBitmap? = null
    private var anglerAnimation: AnimatedBitmap? = null
    private var wormAnimation: AnimatedBitmap? = null
    private var dolphAnimation: AnimatedBitmap? = null
    private var hippoAnimation: AnimatedBitmap? = null
    private var bloodAnimation: AnimatedBitmap? = null
    private var explosionAnimation: AnimatedBitmap? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        landscapeFullScreenOnCreate()
        prepareSoundPool(this)
    }

    override fun buildGameController() = SharkController(this, model)

    private fun prepareSoundPool(context: Context) {
        val attributes = AudioAttributes.Builder()
            .setUsage(AudioAttributes.USAGE_GAME)
            .setContentType(AudioAttributes.CONTENT_TYPE_SONIFICATION)
            .build()
        soundPool = SoundPool.Builder()
            .setMaxStreams(5)
            .setAudioAttributes(attributes)
            .build()
    }

    override fun onBitmapMeasuresAvailable(width: Int, height: Int) {

        screenWidth = width.toFloat()
        screenHeight = height.toFloat()
        scaleX = STAGE_WIDTH.toFloat() / screenWidth
        scaleY = STAGE_HEIGHT.toFloat() / screenHeight

        canvas = Canvas();
        graphics = Graphics(width, height)

        Assets.createAssets(this, width, height)
    }

    override fun onDrawingRequested(): Bitmap? {
        if (screenWidth == 0f)
            return null


        // Draw the parallax layers
        for (i in 0 until Assets.parallaxLayers.size) {
            Assets.parallaxLayers[i].move(-model.parallaxSpeedX * Assets.parallaxLayers[i].speed, 0f)
            Assets.parallaxLayers[i].draw(graphics)
        }


        if (model.isPlaying()) {

            //Blood
            if (model.bite){
                graphics.drawBitmap(
                    Assets.bloodAnimation.currentFrame, model.bloodPosX, model.bloodPosY)
                if (Assets.bloodAnimation.isEnded) model.bite = false
            }

            //Boom
            if (model.boom){
                graphics.drawBitmap(
                    Assets.explosionAnimation.currentFrame, model.boomPosX, model.boomPosY)
                if (Assets.explosionAnimation.isEnded) model.boom = false
            }

            if (model.coinsCollected < 9) {
                // Draw a coin
                model.coinPosX += model.coinSpeedX
                model.coinPosY += model.coinSpeedY
                graphics.drawBitmap(
                    Assets.coinAnimation.currentFrame, model.coinPosX, model.coinPosY)
            }

            // Draw a mine
            if (!model.boom && model.shot) {
                model.minePosY += model.mineSpeed
                graphics.drawBitmap(
                    Assets.mineAnimation.currentFrame, model.minePosX, model.minePosY)
            }

            // Draw fishes
            model.anglerPosX += model.anglerSpeedX
            model.anglerPosY += model.anglerSpeedY
            graphics.drawBitmap(
                Assets.anglerAnimation.currentFrame, model.anglerPosX, model.anglerPosY)

            model.wormPosX += model.wormSpeedX
            model.wormPosY += model.wormSpeedY
            graphics.drawBitmap(
                Assets.wormAnimation.currentFrame, model.wormPosX, model.wormPosY)

            model.dolphPosX += model.dolphSpeedX
            model.dolphPosY += model.dolphSpeedY
            graphics.drawBitmap(
                Assets.dolphAnimation.currentFrame, model.dolphPosX, model.dolphPosY)

            model.hippoPosX += model.hippoSpeedX
            model.hippoPosY += model.hippoSpeedY
            graphics.drawBitmap(
                Assets.hippoAnimation.currentFrame, model.hippoPosX, model.hippoPosY)

            //Interface
            graphics.drawBitmap(
                Assets.energyImage, Assets.normalizeSize(30f), screenHeight - Assets.normalizeSize(40f))

            graphics.drawBitmap(
                Assets.greyImage, Assets.normalizeSize(70f), screenHeight - Assets.normalizeSize(30f))

            graphics.drawBitmap(
                Assets.lifeImage, Assets.normalizeSize(70f), screenHeight - Assets.normalizeSize(30f))


            // Draw a coin
            graphics.drawBitmap(
                Assets.coinAnimation.currentFrame,  screenWidth/2 - Assets.normalizeSize(50f),screenHeight -  Assets.normalizeSize(37f))

            //Draw coin counter
            graphics.drawBitmap(
                Assets.numberSpriteSheet.getSprite (0, model.coinsCollected),  screenWidth/2 - Assets.normalizeSize(15f), screenHeight -  Assets.normalizeSize(28f))

            graphics.drawBitmap(
                Assets.directionSpriteSheet.getSprite (0, model.dir),  screenWidth/2 + Assets.normalizeSize(5f), screenHeight -  Assets.normalizeSize(55f))


            //Draw the submarine
            model.submarinePosX += model.submarineSpeedX
            if (!model.shot) model.Shoot()

            graphics.drawBitmap(
                Assets.submarineImage, model.submarinePosX, - Assets.normalizeSize(15f))

        }
        else {
            //TOUCH THE SCREEN TO START
            graphics.drawBitmap(
                Assets.touchImage, (screenWidth - Assets.touchImage.width) / 2.0f,  Assets.normalizeSize(150f))

        }


        if (model.sharkHP > 1 && !model.isEndGame()) {
            //Move the Shark
            if (((model.sharkPosX + model.sharkSpeedX) > 0.01 * screenWidth)
                && ((model.sharkPosX + model.sharkSpeedX + Assets.sharkAnimation.currentFrame.width) < 0.99 * screenWidth )){
                model.sharkPosX += model.sharkSpeedX
            }
            if (((model.sharkPosY + model.sharkSpeedY) > 0.1 * screenHeight)
                && ((model.sharkPosY + model.sharkSpeedY + Assets.sharkAnimation.currentFrame.height) < 0.94 * screenHeight)){
                model.sharkPosY += model.sharkSpeedY
            }
            // Draw the shark
            graphics.drawBitmap(
                Assets.sharkAnimation.currentFrame, model.sharkPosX, model.sharkPosY
            )
        }
        else {
            //Blood
            if (model.dead){
                graphics.drawBitmap(
                    Assets.bloodAnimation.currentFrame, model.sharkPosX +  Assets.normalizeSize(50f), model.sharkPosY +  Assets.normalizeSize(30f))
                if (Assets.bloodAnimation.isEnded) model.dead = false
            }
        }
        if (model.isEndGame()) {
            //Collected message
            graphics.drawBitmap(
                Assets.collectImage, (screenWidth - Assets.collectImage.width - Assets.normalizeSize(30f)) / 2.0f, Assets.normalizeSize(308f))

            // Draw a coin
            graphics.drawBitmap(
                Assets.coinAnimation.currentFrame, ((screenWidth + Assets.collectImage.width) / 2.0f) + Assets.normalizeSize(15f),Assets.normalizeSize(300f))

            //Draw coin counter
            graphics.drawBitmap(
                Assets.numberSpriteSheet.getScaledSprite (0, model.coinsCollected, Assets.normalizeSize(25f).toInt(), Assets.normalizeSize(25f).toInt()), ((screenWidth + Assets.collectImage.width - Assets.normalizeSize(30f)) / 2.0f), Assets.normalizeSize(304f))
        }

        // Return the Bitmap for rendering
        return graphics.frameBuffer
    }

    override fun update(deltaTime: Float) {
        sharkAnimation?.update(deltaTime)
        sharkAnimation = Assets.sharkAnimation

        coinAnimation?.update(deltaTime)
        coinAnimation = Assets.coinAnimation

        bloodAnimation?.update(deltaTime)
        bloodAnimation = Assets.bloodAnimation

        explosionAnimation?.update(deltaTime)
        explosionAnimation = Assets.explosionAnimation

        if (model.isPlaying()) {

            mineAnimation?.update(deltaTime)
            mineAnimation = Assets.mineAnimation

            anglerAnimation?.update(deltaTime)
            anglerAnimation = Assets.anglerAnimation

            wormAnimation?.update(deltaTime)
            wormAnimation = Assets.wormAnimation

            dolphAnimation?.update(deltaTime)
            dolphAnimation = Assets.dolphAnimation

            hippoAnimation?.update(deltaTime)
            hippoAnimation = Assets.hippoAnimation


            model.mineCollision(screenWidth, screenHeight)
            model.foodCollision(screenWidth, screenHeight)
            model.lifeShark(deltaTime)
        }
    }

    override fun normalizeX(x : Float): Float {
        return x/screenWidth * STAGE_WIDTH
    }

    override fun normalizeY(y : Float): Float {
        return y/screenHeight * STAGE_HEIGHT
    }
}