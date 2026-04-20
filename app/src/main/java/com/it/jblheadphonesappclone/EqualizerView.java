package com.it.jblheadphonesappclone;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Path;
import android.util.AttributeSet;
import android.view.View;

import androidx.annotation.Nullable;

public class EqualizerView extends View {
    private Paint linePaint;
    private Paint curvePaint;
    private float[] gains = new float[10]; // 10 bands

    public EqualizerView(Context context, @Nullable AttributeSet attrs) {
        super(context, attrs);
        init();
    }

    private void init() {
        linePaint = new Paint();
        linePaint.setColor(Color.LTGRAY);
        linePaint.setStrokeWidth(2f);
        linePaint.setStyle(Paint.Style.STROKE);

        curvePaint = new Paint();
        curvePaint.setColor(Color.parseColor("#FF6600"));
        curvePaint.setStrokeWidth(6f);
        curvePaint.setStyle(Paint.Style.STROKE);
        curvePaint.setAntiAlias(true);
        curvePaint.setStrokeCap(Paint.Cap.ROUND);
        curvePaint.setStrokeJoin(Paint.Join.ROUND);
    }

    public void setGains(float[] gains) {
        this.gains = gains;
        invalidate();
    }

    @Override
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int w = getWidth() - getPaddingLeft() - getPaddingRight();
        int h = getHeight() - getPaddingTop() - getPaddingBottom();
        int midY = getPaddingTop() + h / 2;

        canvas.save();
        canvas.translate(getPaddingLeft(), 0);

        // Draw horizontal 0dB line
        canvas.drawLine(0, midY, w, midY, linePaint);

        if (gains == null || gains.length == 0) {
            canvas.restore();
            return;
        }

        Path path = new Path();
        float bandWidth = (float) w / gains.length;
        float scaleY = (float) h / 24f; // +/- 12dB range

        for (int i = 0; i < gains.length; i++) {
            float x = (i + 0.5f) * bandWidth;
            float y = midY - (gains[i] * scaleY);
            if (i == 0) {
                path.moveTo(x, y);
            } else {
                float prevX = (i - 0.5f) * bandWidth;
                float prevY = midY - (gains[i - 1] * scaleY);
                // Control points for a smoother curve
                path.cubicTo((prevX + x) / 2, prevY, (prevX + x) / 2, y, x, y);
            }
        }
        canvas.drawPath(path, curvePaint);
        canvas.restore();
    }
}