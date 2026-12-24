package L3;

import android.graphics.PointF;
import android.view.animation.Interpolator;
import p358x3.C3296k;

/* JADX INFO: compiled from: Keyframe.java */
/* JADX INFO: loaded from: classes.dex */
public class a<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final C3296k f5561a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final T f5562b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public T f5563c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Interpolator f5564d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Interpolator f5565e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Interpolator f5566f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final float f5567g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Float f5568h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private float f5569i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private float f5570j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f5571k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f5572l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private float f5573m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private float f5574n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public PointF f5575o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public PointF f5576p;

    public a(C3296k c3296k, T t10, T t11, Interpolator interpolator, float f10, Float f11) {
        this.f5569i = -3987645.8f;
        this.f5570j = -3987645.8f;
        this.f5571k = 784923401;
        this.f5572l = 784923401;
        this.f5573m = Float.MIN_VALUE;
        this.f5574n = Float.MIN_VALUE;
        this.f5575o = null;
        this.f5576p = null;
        this.f5561a = c3296k;
        this.f5562b = t10;
        this.f5563c = t11;
        this.f5564d = interpolator;
        this.f5565e = null;
        this.f5566f = null;
        this.f5567g = f10;
        this.f5568h = f11;
    }

    public boolean a(float f10) {
        return f10 >= f() && f10 < c();
    }

    public a<T> b(T t10, T t11) {
        return new a<>(t10, t11);
    }

    public float c() {
        if (this.f5561a == null) {
            return 1.0f;
        }
        if (this.f5574n == Float.MIN_VALUE) {
            if (this.f5568h == null) {
                this.f5574n = 1.0f;
            } else {
                this.f5574n = f() + ((this.f5568h.floatValue() - this.f5567g) / this.f5561a.e());
            }
        }
        return this.f5574n;
    }

    public float d() {
        if (this.f5570j == -3987645.8f) {
            this.f5570j = ((Float) this.f5563c).floatValue();
        }
        return this.f5570j;
    }

    public int e() {
        if (this.f5572l == 784923401) {
            this.f5572l = ((Integer) this.f5563c).intValue();
        }
        return this.f5572l;
    }

    public float f() {
        C3296k c3296k = this.f5561a;
        if (c3296k == null) {
            return 0.0f;
        }
        if (this.f5573m == Float.MIN_VALUE) {
            this.f5573m = (this.f5567g - c3296k.p()) / this.f5561a.e();
        }
        return this.f5573m;
    }

    public float g() {
        if (this.f5569i == -3987645.8f) {
            this.f5569i = ((Float) this.f5562b).floatValue();
        }
        return this.f5569i;
    }

    public int h() {
        if (this.f5571k == 784923401) {
            this.f5571k = ((Integer) this.f5562b).intValue();
        }
        return this.f5571k;
    }

    public boolean i() {
        return this.f5564d == null && this.f5565e == null && this.f5566f == null;
    }

    public String toString() {
        return "Keyframe{startValue=" + this.f5562b + ", endValue=" + this.f5563c + ", startFrame=" + this.f5567g + ", endFrame=" + this.f5568h + ", interpolator=" + this.f5564d + '}';
    }

    public a(C3296k c3296k, T t10, T t11, Interpolator interpolator, Interpolator interpolator2, float f10, Float f11) {
        this.f5569i = -3987645.8f;
        this.f5570j = -3987645.8f;
        this.f5571k = 784923401;
        this.f5572l = 784923401;
        this.f5573m = Float.MIN_VALUE;
        this.f5574n = Float.MIN_VALUE;
        this.f5575o = null;
        this.f5576p = null;
        this.f5561a = c3296k;
        this.f5562b = t10;
        this.f5563c = t11;
        this.f5564d = null;
        this.f5565e = interpolator;
        this.f5566f = interpolator2;
        this.f5567g = f10;
        this.f5568h = f11;
    }

    protected a(C3296k c3296k, T t10, T t11, Interpolator interpolator, Interpolator interpolator2, Interpolator interpolator3, float f10, Float f11) {
        this.f5569i = -3987645.8f;
        this.f5570j = -3987645.8f;
        this.f5571k = 784923401;
        this.f5572l = 784923401;
        this.f5573m = Float.MIN_VALUE;
        this.f5574n = Float.MIN_VALUE;
        this.f5575o = null;
        this.f5576p = null;
        this.f5561a = c3296k;
        this.f5562b = t10;
        this.f5563c = t11;
        this.f5564d = interpolator;
        this.f5565e = interpolator2;
        this.f5566f = interpolator3;
        this.f5567g = f10;
        this.f5568h = f11;
    }

    public a(T t10) {
        this.f5569i = -3987645.8f;
        this.f5570j = -3987645.8f;
        this.f5571k = 784923401;
        this.f5572l = 784923401;
        this.f5573m = Float.MIN_VALUE;
        this.f5574n = Float.MIN_VALUE;
        this.f5575o = null;
        this.f5576p = null;
        this.f5561a = null;
        this.f5562b = t10;
        this.f5563c = t10;
        this.f5564d = null;
        this.f5565e = null;
        this.f5566f = null;
        this.f5567g = Float.MIN_VALUE;
        this.f5568h = Float.valueOf(Float.MAX_VALUE);
    }

    private a(T t10, T t11) {
        this.f5569i = -3987645.8f;
        this.f5570j = -3987645.8f;
        this.f5571k = 784923401;
        this.f5572l = 784923401;
        this.f5573m = Float.MIN_VALUE;
        this.f5574n = Float.MIN_VALUE;
        this.f5575o = null;
        this.f5576p = null;
        this.f5561a = null;
        this.f5562b = t10;
        this.f5563c = t11;
        this.f5564d = null;
        this.f5565e = null;
        this.f5566f = null;
        this.f5567g = Float.MIN_VALUE;
        this.f5568h = Float.valueOf(Float.MAX_VALUE);
    }
}
