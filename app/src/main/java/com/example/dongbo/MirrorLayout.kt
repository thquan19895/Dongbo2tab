package com.example.dongbo

import android.content.Context
import android.graphics.Matrix
import android.util.AttributeSet
import android.view.MotionEvent
import android.view.View
import android.widget.FrameLayout

/** Ô chính: nhận thao tác thật rồi phát lại y hệt sang ô phụ (target). */
class MirrorLayout @JvmOverloads constructor(
    context: Context,
    attrs: AttributeSet? = null
) : FrameLayout(context, attrs) {

    var target: View? = null
    var syncEnabled = true

    // Chốt trạng thái lúc ngón tay chạm xuống, để ô phụ không nhận nửa thao tác
    private var mirroring = false

    override fun dispatchTouchEvent(event: MotionEvent): Boolean {
        if (event.actionMasked == MotionEvent.ACTION_DOWN) mirroring = syncEnabled

        super.dispatchTouchEvent(event)   // ô chính xử lý
        if (mirroring) mirror(event)      // ô phụ làm theo

        return true // luôn nhận tiếp các sự kiện MOVE và UP
    }

    private fun mirror(event: MotionEvent) {
        val other = target ?: return
        if (width == 0 || height == 0) return

        val copy = MotionEvent.obtain(event)
        // Quy đổi tọa độ nếu 2 ô khác kích thước
        val scale = Matrix()
        scale.setScale(other.width.toFloat() / width, other.height.toFloat() / height)
        copy.transform(scale)

        other.dispatchTouchEvent(copy)
        copy.recycle()
    }
}
