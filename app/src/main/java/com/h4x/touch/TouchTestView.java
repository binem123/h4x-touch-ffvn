package com.h4x.touch;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.PointF;
import android.os.SystemClock;
import android.util.SparseArray;
import android.view.MotionEvent;
import android.view.View;

import java.util.ArrayDeque;

public class TouchTestView extends View {
    public interface Listener {
        void onStats(Stats s);
    }

    public static class Stats {
        public int pointers;
        public int maxPointers;
        public float eventsPerSecond;
        public float intervalMs;
        public float dispatchDelayMs;
        public float distanceDp;
        public int score;
    }

    private final SparseArray<PointF> pointers = new SparseArray<>();
    private final ArrayDeque<Long> eventTimes = new ArrayDeque<>();
    private final Paint ringPaint = new Paint(Paint.ANTI_ALIAS_FLAG);
    private final Paint dotPaint = new Paint(Paint.ANTI_ALIAS_FLAG);
    private final Paint gridPaint = new Paint(Paint.ANTI_ALIAS_FLAG);
    private final Paint labelPaint = new Paint(Paint.ANTI_ALIAS_FLAG);
    private boolean grid = true;
    private int maxPointers = 0;
    private long lastEventTime = 0;
    private PointF lastPrimary = null;
    private float distancePx = 0f;
    private float lastDispatchDelay = 0f;
    private Listener listener;

    public TouchTestView(Context c) {
        super(c);
        setWillNotDraw(false);
        setBackgroundColor(Ui.BG);
        ringPaint.setStyle(Paint.Style.STROKE);
        ringPaint.setStrokeWidth(Ui.dp(c, 2.2f));
        ringPaint.setColor(Ui.CYAN);
        dotPaint.setStyle(Paint.Style.FILL);
        dotPaint.setColor(0x5500E5FF);
        gridPaint.setColor(0x141F2937);
        gridPaint.setStrokeWidth(Ui.dp(c, 1));
        labelPaint.setColor(Ui.TEXT);
        labelPaint.setTextSize(Ui.dp(c, 10));
    }

    public void setListener(Listener l) {
        listener = l;
    }

    public void reset() {
        pointers.clear();
        eventTimes.clear();
        maxPointers = 0;
        distancePx = 0f;
        lastPrimary = null;
        lastIntervalMs = 0f;
        lastDispatchDelay = 0f;
        invalidate();
        emit();
    }

    public void toggleGrid() {
        grid = !grid;
        invalidate();
    }

    private float lastIntervalMs = 0f;

    @Override
    public boolean onTouchEvent(MotionEvent event) {
        int action = event.getActionMasked();
        int index = event.getActionIndex();
        long now = SystemClock.uptimeMillis();
        lastDispatchDelay = Math.max(0, now - event.getEventTime());
        if (lastEventTime > 0) lastIntervalMs = now - lastEventTime;
        lastEventTime = now;
        eventTimes.addLast(now);
        while (!eventTimes.isEmpty() && now - eventTimes.peekFirst() > 1000L) {
            eventTimes.removeFirst();
        }

        if (action == MotionEvent.ACTION_DOWN || action == MotionEvent.ACTION_POINTER_DOWN) {
            int id = event.getPointerId(index);
            pointers.put(id, new PointF(event.getX(index), event.getY(index)));
            if (id == event.getPointerId(0)) lastPrimary = pointers.get(id);
        } else if (action == MotionEvent.ACTION_MOVE) {
            for (int h = 0; h < event.getPointerCount(); h++) {
                int id = event.getPointerId(h);
                PointF p = pointers.get(id);
                if (p == null) {
                    p = new PointF();
                    pointers.put(id, p);
                }
                p.x = event.getX(h);
                p.y = event.getY(h);
            }
            if (lastPrimary != null && pointers.size() > 0) {
                PointF p = pointers.get(event.getPointerId(0));
                if (p != null) {
                    int history = event.getHistorySize();
                    float oldX = lastPrimary.x;
                    float oldY = lastPrimary.y;
                    if (history > 0) {
                        oldX = event.getHistoricalX(0, history - 1);
                        oldY = event.getHistoricalY(0, history - 1);
                    }
                    distancePx += (float) Math.hypot(p.x - oldX, p.y - oldY);
                    lastPrimary = new PointF(p.x, p.y);
                }
            }
        } else if (action == MotionEvent.ACTION_UP || action == MotionEvent.ACTION_POINTER_UP) {
            pointers.remove(event.getPointerId(index));
            if (action == MotionEvent.ACTION_UP) {
                pointers.clear();
            }
            if (event.getPointerId(index) == event.getPointerId(0)) lastPrimary = null;
        } else if (action == MotionEvent.ACTION_CANCEL) {
            pointers.clear();
            lastPrimary = null;
        }

        maxPointers = Math.max(maxPointers, event.getPointerCount());
        invalidate();
        emit();
        return true;
    }

    private void emit() {
        if (listener == null) return;
        Stats s = new Stats();
        s.pointers = pointers.size();
        s.maxPointers = maxPointers;
        s.eventsPerSecond = eventTimes.size();
        s.intervalMs = lastIntervalMs;
        s.dispatchDelayMs = lastDispatchDelay;
        s.distanceDp = distancePx / getResources().getDisplayMetrics().density;
        float delayScore = Math.max(0f, 30f - s.dispatchDelayMs * 3f);
        float rateScore = Math.min(40f, s.eventsPerSecond * 0.8f);
        float jitterScore = Math.min(30f, Math.max(0f, s.distanceDp * 0.6f));
        s.score = Math.max(0, Math.min(100, Math.round(delayScore + rateScore + jitterScore)));
        listener.onStats(s);
    }

    @Override
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int w = getWidth(), h = getHeight();
        if (grid) {
            int step = Ui.dp(getContext(), 44);
            for (int x = 0; x < w; x += step) canvas.drawLine(x, 0, x, h, gridPaint);
            for (int y = 0; y < h; y += step) canvas.drawLine(0, y, w, y, gridPaint);
        }
        for (int i = 0; i < pointers.size(); i++) {
            int id = pointers.keyAt(i);
            PointF p = pointers.valueAt(i);
            float r = Ui.dp(getContext(), 34);
            canvas.drawCircle(p.x, p.y, r, dotPaint);
            canvas.drawCircle(p.x, p.y, r, ringPaint);
            canvas.drawCircle(p.x, p.y, Ui.dp(getContext(), 3), ringPaint);
            canvas.drawText("#" + id + "  " + Math.round(p.x) + ", " + Math.round(p.y),
                    p.x + r + Ui.dp(getContext(), 6), p.y + Ui.dp(getContext(), 4), labelPaint);
        }
    }
}
