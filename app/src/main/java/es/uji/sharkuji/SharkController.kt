package es.uji.sharkuji

import com.jcamenatuji.sharkuji.controller.Direction
import com.jcamenatuji.sharkuji.controller.GestureDetector
import es.uji.vj1229.framework.IGameController
import es.uji.vj1229.framework.TouchHandler

class SharkController(private val view: SharkView, private val model: SharkModel) : IGameController {

    private var gestureDetector: GestureDetector = GestureDetector()

    override fun onUpdate(deltaTime: Float, touchEvents: List<TouchHandler.TouchEvent>) {

        for (event in touchEvents) {

            val xn = view.normalizeX(event.x.toFloat())
            val yn = view.normalizeY(event.y.toFloat())

            if (event.type == TouchHandler.TouchType.TOUCH_DOWN) {

                gestureDetector.onTouchDown(xn,yn)
            }

            if (event.type == TouchHandler.TouchType.TOUCH_UP) {

                val gesture = gestureDetector.onTouchUp(xn,yn)
                if (gesture == GestureDetector.Gestures.CLICK){
                    if (model.click == 1)
                        model.sharkSpeed = Assets.normalizeSize(1.5f)
                    else if (model.click > 1) {
                        model.sharkSpeed = Assets.normalizeSize(4f)
                        if (model.sharkHP - 10 <= 1) model.sharkHP = 1
                        else  model.sharkHP -= 10
                    }

                    model.click += 1
                }
                else if (gesture == GestureDetector.Gestures.SWIPE && model.click != 0){
                    if (gestureDetector.direction == Direction.LEFT){
                        Assets.sharkAnimation = Assets.sharkAnimationLeft
                        model.direction = Direction.LEFT
                    }
                    if (gestureDetector.direction == Direction.RIGHT){
                        Assets.sharkAnimation = Assets.sharkAnimationRight
                        model.direction = Direction.RIGHT
                    }
                    if (gestureDetector.direction == Direction.UP){
                        Assets.sharkAnimation = Assets.sharkAnimationUp
                        model.direction = Direction.UP
                    }
                    if (gestureDetector.direction == Direction.DOWN){
                        Assets.sharkAnimation = Assets.sharkAnimationDown
                        model.direction = Direction.DOWN
                    }
                }
                else if (gesture == GestureDetector.Gestures.NONE){

                }
            }
        }
        view.update(deltaTime)
        model.onUpdate()
    }
}