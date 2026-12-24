package F1;

import android.content.Context;
import android.graphics.PointF;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;

/* JADX INFO: compiled from: TouchTracker.java */
/* JADX INFO: loaded from: classes.dex */
final class m extends GestureDetector.SimpleOnGestureListener implements View.OnTouchListener, d.a {

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final a f2245v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final float f2246w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final GestureDetector f2247x;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final PointF f2243q = new PointF();

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final PointF f2244u = new PointF();

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private volatile float f2248y = 3.1415927f;

    /* JADX INFO: compiled from: TouchTracker.java */
    public interface a {
        void b(PointF pointF);

        default boolean onSingleTapUp(MotionEvent motionEvent) {
            return false;
        }
    }

    public m(Context context, a aVar, float f10) {
        this.f2245v = aVar;
        this.f2246w = f10;
        this.f2247x = new GestureDetector(context, this);
    }

    @Override // F1.d.a
    public void a(float[] fArr, float f10) {
        this.f2248y = -f10;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public boolean onDown(MotionEvent motionEvent) {
        this.f2243q.set(motionEvent.getX(), motionEvent.getY());
        return true;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f10, float f11) {
        float x10 = (motionEvent2.getX() - this.f2243q.x) / this.f2246w;
        float y10 = motionEvent2.getY();
        PointF pointF = this.f2243q;
        float f12 = (y10 - pointF.y) / this.f2246w;
        pointF.set(motionEvent2.getX(), motionEvent2.getY());
        double d10 = this.f2248y;
        float fCos = (float) Math.cos(d10);
        float fSin = (float) Math.sin(d10);
        PointF pointF2 = this.f2244u;
        pointF2.x -= (fCos * x10) - (fSin * f12);
        float f13 = pointF2.y + (fSin * x10) + (fCos * f12);
        pointF2.y = f13;
        pointF2.y = Math.max(-45.0f, Math.min(45.0f, f13));
        this.f2245v.b(this.f2244u);
        return true;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public boolean onSingleTapUp(MotionEvent motionEvent) {
        return this.f2245v.onSingleTapUp(motionEvent);
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        return this.f2247x.onTouchEvent(motionEvent);
    }
}
