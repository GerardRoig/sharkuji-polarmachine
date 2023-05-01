package es.uji.sharkuji

import android.content.Context
import android.graphics.Bitmap
import android.graphics.BitmapFactory
import es.uji.vj1229.framework.AnimatedBitmap
import es.uji.vj1229.framework.Graphics
import es.uji.vj1229.framework.SpriteSheet


object Assets {

    private const val PARALLAX_LAYER_SPEEDS = "0,0,1,1,2,2,3,3,4,4,5,5" // Speed multipliers for each layer, separated by commas
    lateinit var sharkSpriteSheet : SpriteSheet
    const val SHARK_SHEET_WIDTH = 220
    const val SHARK_SHEET_HEIGHT = 211
    lateinit var parallaxLayers: List<ParallaxLayer>
    lateinit var sharkImage: Bitmap
    lateinit var sharkAnimation: AnimatedBitmap

    lateinit var sharkAnimationRight: AnimatedBitmap
    lateinit var sharkAnimationLeft: AnimatedBitmap
    lateinit var sharkAnimationUp: AnimatedBitmap
    lateinit var sharkAnimationDown: AnimatedBitmap

    // size in pixels of each frame in the file coin.png
    private const val COIN_SHEET_SIDE = 24
    lateinit var coinImage: Bitmap
    private lateinit var coinSpriteSheet: SpriteSheet
    lateinit var coinAnimation: AnimatedBitmap

    // size in pixels of each frame in the file mines.png
    private const val MINE_SHEET_SIDE = 144
    lateinit var mineImage: Bitmap
    private lateinit var mineSpriteSheet: SpriteSheet
    lateinit var mineAnimation: AnimatedBitmap

    //Fish
    private const val ANGLER_SHEET_SIDE = 48
    lateinit var anglerImage: Bitmap
    private lateinit var anglerSpriteSheet: SpriteSheet
    lateinit var anglerAnimation: AnimatedBitmap

    private const val WORM_SHEET_SIDE = 36
    lateinit var wormImage: Bitmap
    private lateinit var wormSpriteSheet: SpriteSheet
    lateinit var wormAnimation: AnimatedBitmap

    private const val DOLPH_SHEET_SIDE = 48
    lateinit var dolphImage: Bitmap
    private lateinit var dolphSpriteSheet: SpriteSheet
    lateinit var dolphAnimation: AnimatedBitmap

    private const val HIPPO_SHEET_SIDE = 48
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

    private const val EXPLOSION_SHEET_SIDE = 192
    lateinit var explosionImage: Bitmap
    private lateinit var explosionSpriteSheet: SpriteSheet
    lateinit var explosionAnimation: AnimatedBitmap

    private const val BLOOD_SHEET_SIDE = 192
    lateinit var bloodImage: Bitmap
    private lateinit var bloodSpriteSheet: SpriteSheet
    lateinit var bloodAnimation: AnimatedBitmap

    lateinit var greyImage: Bitmap

    lateinit var lifeImage: Bitmap

    lateinit var energyImage: Bitmap

    lateinit var originalLifeImage : Bitmap

    fun createAssets( context: Context, width: Int, height: Int) {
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

        sharkSpriteSheet = SpriteSheet(sharkImage, SHARK_SHEET_HEIGHT, SHARK_SHEET_WIDTH)
        sharkAnimationRight = createAnimation(2, 150, sharkSpriteSheet, 4, true)
        sharkAnimationLeft = createAnimation(1, 150, sharkSpriteSheet, 4, true)
        sharkAnimationUp = createAnimation(3, 150, sharkSpriteSheet, 4, true)
        sharkAnimationDown = createAnimation(0, 150, sharkSpriteSheet, 4, true)
        sharkAnimation = sharkAnimationRight

        // Load the coin sprite sheet
        coinImage = BitmapFactory.decodeResource(resources, R.drawable.coin)
        coinSpriteSheet = SpriteSheet(coinImage, COIN_SHEET_SIDE, COIN_SHEET_SIDE)
        coinAnimation = createAnimation(0, 33, coinSpriteSheet, 5, true)

        // Load the mine sprite sheet
        mineImage = BitmapFactory.decodeResource(resources, R.drawable.mines)
        mineSpriteSheet = SpriteSheet(mineImage, MINE_SHEET_SIDE, MINE_SHEET_SIDE)
        mineAnimation = createAnimation(5, 100, mineSpriteSheet, 8, true)

        //Fishes
        anglerImage = BitmapFactory.decodeResource(resources, R.drawable.angler)
        anglerSpriteSheet = SpriteSheet(anglerImage, ANGLER_SHEET_SIDE, ANGLER_SHEET_SIDE)
        anglerAnimation = createAnimation(0, 50, anglerSpriteSheet, 4, true)

        wormImage = BitmapFactory.decodeResource(resources, R.drawable.worm)
        wormSpriteSheet = SpriteSheet(wormImage, WORM_SHEET_SIDE, WORM_SHEET_SIDE)
        wormAnimation = createAnimation(0, 40, wormSpriteSheet, 4, true)

        dolphImage = BitmapFactory.decodeResource(resources, R.drawable.dolph)
        dolphSpriteSheet = SpriteSheet(dolphImage, DOLPH_SHEET_SIDE, DOLPH_SHEET_SIDE)
        dolphAnimation = createAnimation(0, 50, dolphSpriteSheet, 3, true)

        hippoImage = BitmapFactory.decodeResource(resources, R.drawable.hippo)
        hippoSpriteSheet = SpriteSheet(hippoImage, HIPPO_SHEET_SIDE, HIPPO_SHEET_SIDE)
        hippoAnimation = createAnimation(0, 50, hippoSpriteSheet, 2, true)

        val originalSubmarineImage = BitmapFactory.decodeResource(resources, R.drawable.submarine)
        submarineImage = Bitmap.createScaledBitmap(
            originalSubmarineImage,
            -100,
            80,
            false
        )

        //Touch message
        touchImage = BitmapFactory.decodeResource(resources, R.drawable.touch)

        //Collected message
        collectImage = BitmapFactory.decodeResource(resources, R.drawable.collected)

        // Load the number sprite sheet
        numberImage = BitmapFactory.decodeResource(resources, R.drawable.number)
        numberSpriteSheet = SpriteSheet(numberImage, 18, 21)

        // Load the direction sprite sheet
        directionImage = BitmapFactory.decodeResource(resources, R.drawable.direction)
        directionSpriteSheet = SpriteSheet(directionImage, 95, 131)

        explosionImage = BitmapFactory.decodeResource(resources, R.drawable.explosion)
        explosionSpriteSheet = SpriteSheet(explosionImage, EXPLOSION_SHEET_SIDE, EXPLOSION_SHEET_SIDE)
        explosionAnimation = createAnimation(0, 70, explosionSpriteSheet, 12, false)

        bloodImage = BitmapFactory.decodeResource(resources, R.drawable.blood)
        bloodSpriteSheet = SpriteSheet(bloodImage, BLOOD_SHEET_SIDE, BLOOD_SHEET_SIDE)
        bloodAnimation = createAnimation(0, 70, bloodSpriteSheet, 14, false)

        greyImage = BitmapFactory.decodeResource(resources, R.drawable.grey)

        originalLifeImage = BitmapFactory.decodeResource(resources, R.drawable.life)
        lifeImage = Bitmap.createScaledBitmap(
            originalLifeImage,
            originalLifeImage.width,
            originalLifeImage.height,
            false
        )

        val originalEnergyImage = BitmapFactory.decodeResource(resources, R.drawable.energy)
        energyImage = Bitmap.createScaledBitmap(
            originalEnergyImage,
            30,
            40,
            false)
    }

    private fun createAnimation(row: Int, side: Int, spriteSheet: SpriteSheet, n: Int, loop: Boolean): AnimatedBitmap {
        val frames = Array<Bitmap>(n) {
            val sprite = spriteSheet!!.getScaledSprite(row, it, side, side)
            with (Graphics(side, side)) {
                drawBitmap(sprite, 0f, 0f)
                frameBuffer
            }
        }
        return AnimatedBitmap(0.8f, loop, *frames)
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