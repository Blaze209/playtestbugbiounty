package J6;

import android.view.View;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.Animation;
import android.view.animation.BaseInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Interpolator;
import android.view.animation.LinearInterpolator;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.uimanager.O;
import java.util.Map;

/* JADX INFO: compiled from: AbstractLayoutAnimation.java */
/* JADX INFO: loaded from: classes2.dex */
abstract class a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final Map<d, BaseInterpolator> f4243e = p058d6.d.g(d.LINEAR, new LinearInterpolator(), d.EASE_IN, new AccelerateInterpolator(), d.EASE_OUT, new DecelerateInterpolator(), d.EASE_IN_EASE_OUT, new AccelerateDecelerateInterpolator());

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Interpolator f4244a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f4245b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected b f4246c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected int f4247d;

    a() {
    }

    private static Interpolator c(d dVar, ReadableMap readableMap) {
        BaseInterpolator nVar = dVar.equals(d.SPRING) ? new n(n.a(readableMap)) : f4243e.get(dVar);
        if (nVar != null) {
            return nVar;
        }
        throw new IllegalArgumentException("Missing interpolator for type : " + dVar);
    }

    public final Animation a(View view, int i10, int i11, int i12, int i13) {
        if (!e()) {
            return null;
        }
        Animation animationB = b(view, i10, i11, i12, i13);
        if (animationB != null) {
            animationB.setDuration(this.f4247d);
            animationB.setStartOffset(this.f4245b);
            animationB.setInterpolator(this.f4244a);
        }
        return animationB;
    }

    abstract Animation b(View view, int i10, int i11, int i12, int i13);

    public void d(ReadableMap readableMap, int i10) {
        this.f4246c = readableMap.hasKey("property") ? b.d(readableMap.getString("property")) : null;
        if (readableMap.hasKey("duration")) {
            i10 = readableMap.getInt("duration");
        }
        this.f4247d = i10;
        this.f4245b = readableMap.hasKey("delay") ? readableMap.getInt("delay") : 0;
        if (!readableMap.hasKey("type")) {
            throw new IllegalArgumentException("Missing interpolation type.");
        }
        this.f4244a = c(d.d(readableMap.getString("type")), readableMap);
        if (e()) {
            return;
        }
        throw new O("Invalid layout animation : " + readableMap);
    }

    abstract boolean e();

    public void f() {
        this.f4246c = null;
        this.f4247d = 0;
        this.f4245b = 0;
        this.f4244a = null;
    }
}
