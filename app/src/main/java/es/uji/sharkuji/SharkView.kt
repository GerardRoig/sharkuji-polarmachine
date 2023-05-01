package es.uji.sharkuji

import android.graphics.Bitmap

interface SharkView {
    fun update(deltaTime: Float)
    fun onBitmapMeasuresAvailable(width: Int, height: Int)
    fun onDrawingRequested(): Bitmap?
    fun normalizeX(x: Float): Float
    fun normalizeY(y: Float): Float
}