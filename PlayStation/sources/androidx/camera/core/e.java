package androidx.camera.core;

import android.graphics.Rect;
import android.media.Image;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import p354x.Z;

/* JADX INFO: compiled from: ForwardingImageProxy.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class e implements n {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    protected final n f15085u;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final Object f15084q = new Object();

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final Set<a> f15086v = new HashSet();

    /* JADX INFO: compiled from: ForwardingImageProxy.java */
    public interface a {
        void c(n nVar);
    }

    protected e(n nVar) {
        this.f15085u = nVar;
    }

    @Override // androidx.camera.core.n
    public void N0(Rect rect) {
        this.f15085u.N0(rect);
    }

    public void b(a aVar) {
        synchronized (this.f15084q) {
            this.f15086v.add(aVar);
        }
    }

    protected void c() {
        HashSet hashSet;
        synchronized (this.f15084q) {
            hashSet = new HashSet(this.f15086v);
        }
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            ((a) it.next()).c(this);
        }
    }

    @Override // androidx.camera.core.n, java.lang.AutoCloseable
    public void close() {
        this.f15085u.close();
        c();
    }

    @Override // androidx.camera.core.n
    public int f() {
        return this.f15085u.f();
    }

    @Override // androidx.camera.core.n
    public int getHeight() {
        return this.f15085u.getHeight();
    }

    @Override // androidx.camera.core.n
    public int getWidth() {
        return this.f15085u.getWidth();
    }

    @Override // androidx.camera.core.n
    public Image i1() {
        return this.f15085u.i1();
    }

    @Override // androidx.camera.core.n
    public Z l() {
        return this.f15085u.l();
    }

    @Override // androidx.camera.core.n
    public n.a[] v() {
        return this.f15085u.v();
    }
}
