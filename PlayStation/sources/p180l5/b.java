package p180l5;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import p180l5.a;

/* JADX INFO: compiled from: AnimationBackendDelegate.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\b\u0016\u0018\u0000 )*\n\b\u0000\u0010\u0002*\u0004\u0018\u00010\u00012\u00020\u0001:\u0001\u0007B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00018\u0000¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\n\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\f\u0010\bJ\u000f\u0010\r\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\r\u0010\bJ\u000f\u0010\u000e\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000e\u0010\bJ\u000f\u0010\u000f\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000f\u0010\bJ'\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\t\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u0019\u0010\u0019\u001a\u00020\u00182\b\b\u0001\u0010\u0017\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u0019\u0010\u001d\u001a\u00020\u00182\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010!\u001a\u00020\u00182\u0006\u0010 \u001a\u00020\u001fH\u0016¢\u0006\u0004\b!\u0010\"J\u000f\u0010#\u001a\u00020\u0018H\u0016¢\u0006\u0004\b#\u0010$J\u0019\u0010'\u001a\u00020\u00182\b\u0010&\u001a\u0004\u0018\u00010%H\u0016¢\u0006\u0004\b'\u0010(J\u000f\u0010)\u001a\u00020\u0006H\u0016¢\u0006\u0004\b)\u0010\bJ\u000f\u0010*\u001a\u00020\u0006H\u0016¢\u0006\u0004\b*\u0010\bR\u0018\u0010\u0003\u001a\u0004\u0018\u00018\u00008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0007\u0010+R\u0016\u0010\u0017\u001a\u00020\u00068\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010,R\u0018\u0010\u001c\u001a\u0004\u0018\u00010\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u0010-R\u0018\u0010 \u001a\u0004\u0018\u00010\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u0010.¨\u0006/"}, d2 = {"Ll5/b;", "Ll5/a;", "T", "_animationBackend", "<init>", "(Ll5/a;)V", "", "a", "()I", "frameNumber", "k", "(I)I", "j", "m", "i", "b", "Landroid/graphics/drawable/Drawable;", "parent", "Landroid/graphics/Canvas;", "canvas", "", "n", "(Landroid/graphics/drawable/Drawable;Landroid/graphics/Canvas;I)Z", "alpha", "Lqc/E;", "l", "(I)V", "Landroid/graphics/ColorFilter;", "colorFilter", "h", "(Landroid/graphics/ColorFilter;)V", "Landroid/graphics/Rect;", "bounds", "d", "(Landroid/graphics/Rect;)V", "clear", "()V", "Ll5/a$a;", "listener", "g", "(Ll5/a$a;)V", "e", "c", "Ll5/a;", "I", "Landroid/graphics/ColorFilter;", "Landroid/graphics/Rect;", "animated-drawable_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public class b<T extends a> implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private T _animationBackend;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private int alpha = -1;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private ColorFilter colorFilter;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private Rect bounds;

    public b(T t10) {
        this._animationBackend = t10;
    }

    @Override // p180l5.d
    public int a() {
        T t10 = this._animationBackend;
        if (t10 == null) {
            return 0;
        }
        l.d(t10);
        return t10.a();
    }

    @Override // p180l5.d
    public int b() {
        T t10 = this._animationBackend;
        if (t10 == null) {
            return 0;
        }
        l.d(t10);
        return t10.b();
    }

    @Override // p180l5.a
    public int c() {
        T t10 = this._animationBackend;
        if (t10 == null) {
            return -1;
        }
        l.d(t10);
        return t10.c();
    }

    @Override // p180l5.a
    public void clear() {
        T t10 = this._animationBackend;
        if (t10 != null) {
            t10.clear();
        }
    }

    @Override // p180l5.a
    public void d(Rect bounds) {
        l.g(bounds, "bounds");
        T t10 = this._animationBackend;
        if (t10 != null) {
            t10.d(bounds);
        }
        this.bounds = bounds;
    }

    @Override // p180l5.a
    public int e() {
        T t10 = this._animationBackend;
        if (t10 == null) {
            return -1;
        }
        l.d(t10);
        return t10.e();
    }

    @Override // p180l5.a
    public void g(a.InterfaceC0444a listener) {
        T t10 = this._animationBackend;
        if (t10 != null) {
            t10.g(listener);
        }
    }

    @Override // p180l5.a
    public void h(ColorFilter colorFilter) {
        T t10 = this._animationBackend;
        if (t10 != null) {
            t10.h(colorFilter);
        }
        this.colorFilter = colorFilter;
    }

    @Override // p180l5.d
    public int i() {
        T t10 = this._animationBackend;
        if (t10 == null) {
            return 0;
        }
        l.d(t10);
        return t10.i();
    }

    @Override // p180l5.d
    public int j() {
        T t10 = this._animationBackend;
        if (t10 == null) {
            return 0;
        }
        l.d(t10);
        return t10.j();
    }

    @Override // p180l5.d
    public int k(int frameNumber) {
        T t10 = this._animationBackend;
        if (t10 == null) {
            return 0;
        }
        l.d(t10);
        return t10.k(frameNumber);
    }

    @Override // p180l5.a
    public void l(int alpha) {
        T t10 = this._animationBackend;
        if (t10 != null) {
            t10.l(alpha);
        }
        this.alpha = alpha;
    }

    @Override // p180l5.d
    public int m() {
        T t10 = this._animationBackend;
        if (t10 == null) {
            return 0;
        }
        l.d(t10);
        return t10.m();
    }

    @Override // p180l5.a
    public boolean n(Drawable parent, Canvas canvas, int frameNumber) {
        l.g(parent, "parent");
        l.g(canvas, "canvas");
        T t10 = this._animationBackend;
        return t10 != null && t10.n(parent, canvas, frameNumber);
    }
}
