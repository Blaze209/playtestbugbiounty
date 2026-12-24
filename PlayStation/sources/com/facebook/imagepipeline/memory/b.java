package com.facebook.imagepipeline.memory;

import L4.k;
import java.util.LinkedList;
import java.util.Queue;

/* JADX INFO: compiled from: Bucket.java */
/* JADX INFO: loaded from: classes2.dex */
class b<V> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f23751a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f23752b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final Queue f23753c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final boolean f23754d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f23755e;

    public b(int i10, int i11, int i12, boolean z10) {
        k.i(i10 > 0);
        k.i(i11 >= 0);
        k.i(i12 >= 0);
        this.f23751a = i10;
        this.f23752b = i11;
        this.f23753c = new LinkedList();
        this.f23755e = i12;
        this.f23754d = z10;
    }

    void a(V v10) {
        this.f23753c.add(v10);
    }

    public void b() {
        k.i(this.f23755e > 0);
        this.f23755e--;
    }

    @Deprecated
    public V c() {
        V vG = g();
        if (vG != null) {
            this.f23755e++;
        }
        return vG;
    }

    int d() {
        return this.f23753c.size();
    }

    public void e() {
        this.f23755e++;
    }

    public boolean f() {
        return this.f23755e + d() > this.f23752b;
    }

    public V g() {
        return (V) this.f23753c.poll();
    }

    public void h(V v10) {
        k.g(v10);
        if (this.f23754d) {
            k.i(this.f23755e > 0);
            this.f23755e--;
            a(v10);
        } else {
            int i10 = this.f23755e;
            if (i10 <= 0) {
                M4.a.o("BUCKET", "Tried to release value %s from an empty bucket!", v10);
            } else {
                this.f23755e = i10 - 1;
                a(v10);
            }
        }
    }
}
