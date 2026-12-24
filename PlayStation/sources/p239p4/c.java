package p239p4;

import android.graphics.drawable.Drawable;
import com.bumptech.glide.request.d;
import p284s4.k;

/* JADX INFO: compiled from: CustomTarget.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class c<T> implements j<T> {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final int f42422q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final int f42423u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private d f42424v;

    public c() {
        this(Integer.MIN_VALUE, Integer.MIN_VALUE);
    }

    @Override // p239p4.j
    public final d b() {
        return this.f42424v;
    }

    @Override // p239p4.j
    public final void e(d dVar) {
        this.f42424v = dVar;
    }

    @Override // p239p4.j
    public final void f(i iVar) {
        iVar.f(this.f42422q, this.f42423u);
    }

    public c(int i10, int i11) {
        if (k.t(i10, i11)) {
            this.f42422q = i10;
            this.f42423u = i11;
            return;
        }
        throw new IllegalArgumentException("Width and height must both be > 0 or Target#SIZE_ORIGINAL, but given width: " + i10 + " and height: " + i11);
    }

    @Override // p194m4.m
    public void onDestroy() {
    }

    @Override // p194m4.m
    public void onStart() {
    }

    @Override // p194m4.m
    public void onStop() {
    }

    @Override // p239p4.j
    public final void c(i iVar) {
    }

    @Override // p239p4.j
    public void g(Drawable drawable) {
    }

    @Override // p239p4.j
    public void i(Drawable drawable) {
    }
}
