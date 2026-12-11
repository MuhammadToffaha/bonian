package com.toffaha.bonian

import android.graphics.Canvas
import android.graphics.ColorFilter
import android.graphics.Paint
import android.graphics.PixelFormat
import android.graphics.drawable.Drawable

/** Window background: the app's colour behind the status bar, the page colour everywhere else. */
class BarsBg(var top: Int, var brand: Int, var page: Int) : Drawable() {
    private val p = Paint()
    override fun draw(c: Canvas) {
        c.drawColor(page)
        p.color = brand
        c.drawRect(0f, 0f, bounds.width().toFloat(), top.toFloat(), p)
    }
    fun set(top: Int = this.top, brand: Int = this.brand, page: Int = this.page) { this.top = top; this.brand = brand; this.page = page; invalidateSelf() }
    override fun setAlpha(alpha: Int) {}
    override fun setColorFilter(colorFilter: ColorFilter?) {}
    @Deprecated("Deprecated in Java")
    override fun getOpacity(): Int = PixelFormat.OPAQUE
}
