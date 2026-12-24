package androidx.camera.core;

import android.graphics.Rect;
import android.util.Size;
import p354x.Z;

/* JADX INFO: compiled from: SettableImageProxy.java */
/* JADX INFO: loaded from: classes.dex */
public final class r extends e {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private final int f15173A;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final Object f15174w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final Z f15175x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private Rect f15176y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private final int f15177z;

    r(n nVar, Z z10) {
        this(nVar, null, z10);
    }

    @Override // androidx.camera.core.e, androidx.camera.core.n
    public void N0(Rect rect) {
        if (rect != null) {
            Rect rect2 = new Rect(rect);
            if (!rect2.intersect(0, 0, getWidth(), getHeight())) {
                rect2.setEmpty();
            }
            rect = rect2;
        }
        synchronized (this.f15174w) {
            this.f15176y = rect;
        }
    }

    @Override // androidx.camera.core.e, androidx.camera.core.n
    public int getHeight() {
        return this.f15173A;
    }

    @Override // androidx.camera.core.e, androidx.camera.core.n
    public int getWidth() {
        return this.f15177z;
    }

    @Override // androidx.camera.core.e, androidx.camera.core.n
    public Z l() {
        return this.f15175x;
    }

    public r(n nVar, Size size, Z z10) {
        super(nVar);
        this.f15174w = new Object();
        if (size == null) {
            this.f15177z = super.getWidth();
            this.f15173A = super.getHeight();
        } else {
            this.f15177z = size.getWidth();
            this.f15173A = size.getHeight();
        }
        this.f15175x = z10;
    }
}
