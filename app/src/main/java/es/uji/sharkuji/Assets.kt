package es.uji.sharkuji

import android.content.Context
import android.graphics.Bitmap
import android.graphics.BitmapFactory
import es.uji.vj1229.framework.AnimatedBitmap
import es.uji.vj1229.framework.Graphics
import es.uji.vj1229.framework.SpriteSheet


object Assets {

    private var widthScreen = 1920
    private const val PARALLAX_LAYER_SPEEDS = "0,0,1,1,2,2,3,3,4,4,5,5" // Speed multipliers for each layer, separated by commas
    lateinit var sharkSpriteSheet : SpriteSheet
    lateinit var parallaxLayers: List<ParallaxLayer>
    lateinit var sharkImage: Bitmap
    lateinit var sharkAnimation: AnimatedBitmap

    lateinit var sharkAnimationRight: AnimatedBitmap
    lateinit var sharkAnimationLeft: AnimatedBitmap
    lateinit var sharkAnimationUp: AnimatedBitmap
    lateinit var sharkAnimationDown: AnimatedBitmap

    // size in pixels of each frame in the file coin.png
    lateinit var coinImage: Bitmap
    private lateinit var coinSpriteSheet: SpriteSheet
    lateinit var coinAnimation: AnimatedBitmap

    // size in pixels of each frame in the file mines.png
    lateinit var mineImage: Bitmap
    private lateinit var mineSpriteSheet: SpriteSheet
    lateinit var mineAnimation: AnimatedBitmap

    //Fish
    lateinit var anglerImage: Bitmap
    private lateinit var anglerSpriteSheet: SpriteSheet
    lateinit var anglerAnimation: AnimatedBitmap

    lateinit var wormImage: Bitmap
    private lateinit var wormSpriteSheet: SpriteSheet
    lateinit var wormAnimation: AnimatedBitmap

    lateinit var dolphImage: Bitmap
    private lateinit var dolphSpriteSheet: SpriteSheet
    lateinit var dolphAnimation: AnimatedBitmap

    lateinit var hippoImage: Bitmap
    private lateinit var hippoSpriteSheet: SpriteSheet
    lateinit var hippoAnimation: AnimatedBitmap

    lateinit var submarineImage: Bitmap

    lateinit var touchImage: Bitmap
    lateinit var collectImage: Bitmap

    lateinit var numberImage: Bitmap
    lateinit var numberSpriteSheet: SpriteSheet

    lateinit var directionImage: Bitmap
    lateinit var directionSpriteSheet: SpriteSheet

    lateinit var explosionImage: Bitmap
    private lateinit var explosionSpriteSheet: SpriteSheet
    lateinit var explosionAnimation: AnimatedBitmap

    lateinit var bloodImage: Bitmap
    private lateinit var bloodSpriteSheet: SpriteSheet
    lateinit var bloodAnimation: AnimatedBitmap

    lateinit var greyImage: Bitmap

    lateinit var lifeImage: Bitmap

    lateinit var energyImage: Bitmap

    lateinit var originalLifeImage : Bitmap

    fun createAssets( context: Context, width: Int, height: Int) {
        widthScreen = width
        val resources = context.resources

        val layerBitmapIds = arrayOf(
            R.drawable.parallax1,
            R.drawable.parallax1,
            R.drawable.parallax2,
            R.drawable.parallax2,
            R.drawable.parallax3,
            R.drawable.parallax3,
            R.drawable.parallax4,
            R.drawable.parallax4,
            R.drawable.parallax5,
            R.drawable.parallax5,
            R.drawable.parallax6,
            R.drawable.parallax6
        )

        val layerSpeeds = PARALLAX_LAYER_SPEEDS.split(",").map { it.toFloat() }
        parallaxLayers = layerBitmapIds.mapIndexed { index, bitmapId ->
            val originalBitmap = BitmapFactory.decodeResource(resources, bitmapId)
            val scaledBitmap = Bitmap.createScaledBitmap(
                originalBitmap,
                width,
                height,
                false
            )
            ParallaxLayer(scaledBitmap, layerSpeeds[index])
        }
        for (i in 0 until parallaxLayers.size) {
            if (i%2!=0) {
                parallaxLayers[i].x = width.toFloat()
            }
        }

        // Load the shark image and create the animation
        sharkImage = BitmapFactory.decodeResource(resources, R.drawable.shark)

        sharkSpriteSheet = SpriteSheet(sharkImage, sharkImage.height / 4, sharkImage.width / 4)
        sharkAnimationRight = createAnimation(2, normalizeSize(150f), sharkSpriteSheet, 4, true)
        sharkAnimationLeft = createAnimation(1, normalizeSize(150f), sharkSpriteSheet, 4, true)
        sharkAnimationUp = createAnimation(3, normalizeSize(150f), sharkSpriteSheet, 4, true)
        sharkAnimationDown = createAnimation(0, normalizeSize(150f), sharkSpriteSheet, 4, true)
        sharkAnimation = sharkAnimationRight

        // Load the coin sprite sheet
        coinImage = BitmapFactory.decodeResource(resources, R.drawable.coin)
        coinSpriteSheet = SpriteSheet(coinImage, coinImage.height, coinImage.height)
        coinAnimation = createAnimation(0, normalizeSize(33f), coinSpriteSheet, 5, true)

        // Load the mine sprite sheet
        mineImage = BitmapFactory.decodeResource(resources, R.drawable.mines)
        mineSpriteSheet = SpriteSheet(mineImage, mineImage.height / 6, mineImage.height / 6)
        mineAnimation = createAnimation(5, normalizeSize(100f), mineSpriteSheet, 8, true)

        //Fishes
        anglerImage = BitmapFactory.decodeResource(resources, R.drawable.angler)
        anglerSpriteSheet = SpriteSheet(anglerImage, anglerImage.height, anglerImage.height)
        anglerAnimation = createAnimation(0, normalizeSize(50f), anglerSpriteSheet, 4, true)

        wormImage = BitmapFactory.decodeResource(resources, R.drawable.worm)
        wormSpriteSheet = SpriteSheet(wormImage, wormImage.height, wormImage.height)
        wormAnimation = createAnimation(0, normalizeSize(40f), wormSpriteSheet, 4, true)

        dolphImage = BitmapFactory.decodeResource(resources, R.drawable.dolph)
        dolphSpriteSheet = SpriteSheet(dolphImage, dolphImage.height, dolphImage.height)
        dolphAnimation = createAnimation(0, normalizeSize(50f), dolphSpriteSheet, 3, true)

        hippoImage = BitmapFactory.decodeResource(resources, R.drawable.hippo)
        hippoSpriteSheet = SpriteSheet(hippoImage, hippoImage.height, hippoImage.height)
        hippoAnimation = createAnimation(0, normalizeSize(50f), hippoSpriteSheet, 2, true)

        val originalSubmarineImage = BitmapFactory.decodeResource(resources, R.drawable.submarine)
        submarineImage = Bitmap.createScaledBitmap(
            originalSubmarineImage,
            -normalizeSize(100f).toInt(),
            normalizeSize(80f).toInt(),
            false
        )

        //Touch message
        touchImage = BitmapFactory.decodeResource(resources, R.drawable.touch)

        //Collected message
        collectImage = BitmapFactory.decodeResource(resources, R.drawable.collected)

        // Load the number sprite sheet
        numberImage = BitmapFactory.decodeResource(resources, R.drawable.number)
        numberSpriteSheet = SpriteSheet(numberImage, numberImage.height, numberImage.width/10)

        // Load the direction sprite sheet
        directionImage = BitmapFactory.decodeResource(resources, R.drawable.direction)
        directionSpriteSheet = SpriteSheet(directionImage, directionImage.height, directionImage.width/4)

        explosionImage = BitmapFactory.decodeResource(resources, R.drawable.explosion)
        explosionSpriteSheet = SpriteSheet(explosionImage, explosionImage.height, explosionImage.height)
        explosionAnimation = createAnimation(0, normalizeSize(70f), explosionSpriteSheet, 12, false)

        bloodImage = BitmapFactory.decodeResource(resources, R.drawable.blood)
        bloodSpriteSheet = SpriteSheet(bloodImage, bloodImage.height, bloodImage.height)
        bloodAnimation = createAnimation(0, normalizeSize(70f), bloodSpriteSheet, 14, false)

        //greyImage = BitmapFactory.decodeResource(resources, R.drawable.grey)
        var originalGreyImage = BitmapFactory.decodeResource(resources, R.drawable.grey)
        greyImage = Bitmap.createScaledBitmap(
            originalGreyImage,
            normalizeSize(originalGreyImage.width.toFloat()).toInt(),
            normalizeSize(originalGreyImage.height.toFloat()).toInt(),
            false
        )

        originalLifeImage = BitmapFactory.decodeResource(resources, R.drawable.life)
        lifeImage = Bitmap.createScaledBitmap(
            originalLifeImage,
            normalizeSize(originalLifeImage.width.toFloat()).toInt(),
            normalizeSize(originalLifeImage.height.toFloat()).toInt(),
            false
        )

        val originalEnergyImage = BitmapFactory.decodeResource(resources, R.drawable.energy)
        energyImage = Bitmap.createScaledBitmap(
            originalEnergyImage,
            normalizeSize(30f).toInt(),
            normalizeSize(40f).toInt(),
            false)
    }

    private fun createAnimation(row: Int, side: Float, spriteSheet: SpriteSheet, n: Int, loop: Boolean): AnimatedBitmap {
        val frames = Array<Bitmap>(n) {
            val sprite = spriteSheet.getScaledSprite(row, it, side.toInt(), side.toInt())
            with (Graphics(side.toInt(), side.toInt())) {
                drawBitmap(sprite, 0f, 0f)
                frameBuffer
            }
        }
        return AnimatedBitmap(0.8f, loop, *frames)
    }

    fun normalizeSize(size : Float) : Float{
        return (size / 800f) * widthScreen.toFloat()
    }
}


class ParallaxLayer(val bitmap: Bitmap, val speed: Float, var x: Float = 0f, var y: Float = 0f) {
    fun move(dx: Float, dy: Float) {
        x += dx * speed
        y += dy * speed
        if (x + bitmap.width.toFloat() <= 0) x = bitmap.width.toFloat()
        else if (x >= bitmap.width.toFloat()) x = -bitmap.width.toFloat()

    }
    fun draw(graphics: Graphics) {
        graphics.drawBitmap(bitmap, x, y)
    }
}