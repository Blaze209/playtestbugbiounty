package androidx.camera.core;

import A.i1;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.media.Image;
import java.nio.ByteBuffer;
import p354x.AbstractC3232e0;
import p354x.Z;

/* JADX INFO: compiled from: AndroidImageProxy.java */
/* JADX INFO: loaded from: classes.dex */
final class a implements n {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final Image f15072q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final C0191a[] f15073u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final Z f15074v;

    /* JADX INFO: renamed from: androidx.camera.core.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: AndroidImageProxy.java */
    private static final class C0191a implements n.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Image.Plane f15075a;

        C0191a(Image.Plane plane) {
            this.f15075a = plane;
        }

        @Override // androidx.camera.core.n.a
        public ByteBuffer e() {
            return this.f15075a.getBuffer();
        }

        @Override // androidx.camera.core.n.a
        public int f() {
            return this.f15075a.getRowStride();
        }

        @Override // androidx.camera.core.n.a
        public int g() {
            return this.f15075a.getPixelStride();
        }
    }

    a(Image image) {
        this.f15072q = image;
        Image.Plane[] planes = image.getPlanes();
        if (planes != null) {
            this.f15073u = new C0191a[planes.length];
            for (int i10 = 0; i10 < planes.length; i10++) {
                this.f15073u[i10] = new C0191a(planes[i10]);
            }
        } else {
            this.f15073u = new C0191a[0];
        }
        this.f15074v = AbstractC3232e0.f(i1.b(), image.getTimestamp(), 0, new Matrix());
    }

    @Override // androidx.camera.core.n
    public void N0(Rect rect) {
        this.f15072q.setCropRect(rect);
    }

    @Override // androidx.camera.core.n, java.lang.AutoCloseable
    public void close() {
        this.f15072q.close();
    }

    @Override // androidx.camera.core.n
    public int f() {
        return this.f15072q.getFormat();
    }

    @Override // androidx.camera.core.n
    public int getHeight() {
        return this.f15072q.getHeight();
    }

    @Override // androidx.camera.core.n
    public int getWidth() {
        return this.f15072q.getWidth();
    }

    @Override // androidx.camera.core.n
    public Image i1() {
        return this.f15072q;
    }

    @Override // androidx.camera.core.n
    public Z l() {
        return this.f15074v;
    }

    @Override // androidx.camera.core.n
    public n.a[] v() {
        return this.f15073u;
    }
}
