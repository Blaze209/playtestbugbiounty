package com.google.android.material.carousel;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: KeylineState.java */
/* JADX INFO: loaded from: classes2.dex */
final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final float f27370a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List<c> f27371b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f27372c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f27373d;

    /* JADX INFO: compiled from: KeylineState.java */
    static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final float f27374a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final float f27375b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private c f27377d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private c f27378e;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final List<c> f27376c = new ArrayList();

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private int f27379f = -1;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private int f27380g = -1;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private float f27381h = 0.0f;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private int f27382i = -1;

        b(float f10, float f11) {
            this.f27374a = f10;
            this.f27375b = f11;
        }

        private static float j(float f10, float f11, int i10, int i11) {
            return (f10 - (i10 * f11)) + (i11 * f11);
        }

        b a(float f10, float f11, float f12) {
            return d(f10, f11, f12, false, true);
        }

        b b(float f10, float f11, float f12) {
            return c(f10, f11, f12, false);
        }

        b c(float f10, float f11, float f12, boolean z10) {
            return d(f10, f11, f12, z10, false);
        }

        b d(float f10, float f11, float f12, boolean z10, boolean z11) {
            float fAbs;
            float f13 = f12 / 2.0f;
            float f14 = f10 - f13;
            float f15 = f13 + f10;
            float f16 = this.f27375b;
            if (f15 > f16) {
                fAbs = Math.abs(f15 - Math.max(f15 - f12, f16));
            } else {
                fAbs = 0.0f;
                if (f14 < 0.0f) {
                    fAbs = Math.abs(f14 - Math.min(f14 + f12, 0.0f));
                }
            }
            return e(f10, f11, f12, z10, z11, fAbs);
        }

        b e(float f10, float f11, float f12, boolean z10, boolean z11, float f13) {
            return f(f10, f11, f12, z10, z11, f13, 0.0f, 0.0f);
        }

        b f(float f10, float f11, float f12, boolean z10, boolean z11, float f13, float f14, float f15) {
            if (f12 <= 0.0f) {
                return this;
            }
            if (z11) {
                if (z10) {
                    throw new IllegalArgumentException("Anchor keylines cannot be focal.");
                }
                int i10 = this.f27382i;
                if (i10 != -1 && i10 != 0) {
                    throw new IllegalArgumentException("Anchor keylines must be either the first or last keyline.");
                }
                this.f27382i = this.f27376c.size();
            }
            c cVar = new c(Float.MIN_VALUE, f10, f11, f12, z11, f13, f14, f15);
            if (z10) {
                if (this.f27377d == null) {
                    this.f27377d = cVar;
                    this.f27379f = this.f27376c.size();
                }
                if (this.f27380g != -1 && this.f27376c.size() - this.f27380g > 1) {
                    throw new IllegalArgumentException("Keylines marked as focal must be placed next to each other. There cannot be non-focal keylines between focal keylines.");
                }
                if (f12 != this.f27377d.f27386d) {
                    throw new IllegalArgumentException("Keylines that are marked as focal must all have the same masked item size.");
                }
                this.f27378e = cVar;
                this.f27380g = this.f27376c.size();
            } else {
                if (this.f27377d == null && cVar.f27386d < this.f27381h) {
                    throw new IllegalArgumentException("Keylines before the first focal keyline must be ordered by incrementing masked item size.");
                }
                if (this.f27378e != null && cVar.f27386d > this.f27381h) {
                    throw new IllegalArgumentException("Keylines after the last focal keyline must be ordered by decreasing masked item size.");
                }
            }
            this.f27381h = cVar.f27386d;
            this.f27376c.add(cVar);
            return this;
        }

        b g(float f10, float f11, float f12, int i10) {
            return h(f10, f11, f12, i10, false);
        }

        b h(float f10, float f11, float f12, int i10, boolean z10) {
            if (i10 > 0 && f12 > 0.0f) {
                for (int i11 = 0; i11 < i10; i11++) {
                    c((i11 * f12) + f10, f11, f12, z10);
                }
            }
            return this;
        }

        f i() {
            if (this.f27377d == null) {
                throw new IllegalStateException("There must be a keyline marked as focal.");
            }
            ArrayList arrayList = new ArrayList();
            for (int i10 = 0; i10 < this.f27376c.size(); i10++) {
                c cVar = this.f27376c.get(i10);
                arrayList.add(new c(j(this.f27377d.f27384b, this.f27374a, this.f27379f, i10), cVar.f27384b, cVar.f27385c, cVar.f27386d, cVar.f27387e, cVar.f27388f, cVar.f27389g, cVar.f27390h));
            }
            return new f(this.f27374a, arrayList, this.f27379f, this.f27380g);
        }
    }

    /* JADX INFO: compiled from: KeylineState.java */
    static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final float f27383a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final float f27384b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final float f27385c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final float f27386d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final boolean f27387e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final float f27388f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final float f27389g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final float f27390h;

        c(float f10, float f11, float f12, float f13) {
            this(f10, f11, f12, f13, false, 0.0f, 0.0f, 0.0f);
        }

        static c a(c cVar, c cVar2, float f10) {
            return new c(p258q8.a.a(cVar.f27383a, cVar2.f27383a, f10), p258q8.a.a(cVar.f27384b, cVar2.f27384b, f10), p258q8.a.a(cVar.f27385c, cVar2.f27385c, f10), p258q8.a.a(cVar.f27386d, cVar2.f27386d, f10));
        }

        c(float f10, float f11, float f12, float f13, boolean z10, float f14, float f15, float f16) {
            this.f27383a = f10;
            this.f27384b = f11;
            this.f27385c = f12;
            this.f27386d = f13;
            this.f27387e = z10;
            this.f27388f = f14;
            this.f27389g = f15;
            this.f27390h = f16;
        }
    }

    static f m(f fVar, f fVar2, float f10) {
        if (fVar.f() != fVar2.f()) {
            throw new IllegalArgumentException("Keylines being linearly interpolated must have the same item size.");
        }
        List<c> listG = fVar.g();
        List<c> listG2 = fVar2.g();
        if (listG.size() != listG2.size()) {
            throw new IllegalArgumentException("Keylines being linearly interpolated must have the same number of keylines.");
        }
        ArrayList arrayList = new ArrayList();
        for (int i10 = 0; i10 < fVar.g().size(); i10++) {
            arrayList.add(c.a(listG.get(i10), listG2.get(i10), f10));
        }
        return new f(fVar.f(), arrayList, p258q8.a.c(fVar.b(), fVar2.b(), f10), p258q8.a.c(fVar.i(), fVar2.i(), f10));
    }

    static f n(f fVar, float f10) {
        b bVar = new b(fVar.f(), f10);
        float f11 = (f10 - fVar.j().f27384b) - (fVar.j().f27386d / 2.0f);
        int size = fVar.g().size() - 1;
        while (size >= 0) {
            c cVar = fVar.g().get(size);
            bVar.d(f11 + (cVar.f27386d / 2.0f), cVar.f27385c, cVar.f27386d, size >= fVar.b() && size <= fVar.i(), cVar.f27387e);
            f11 += cVar.f27386d;
            size--;
        }
        return bVar.i();
    }

    c a() {
        return this.f27371b.get(this.f27372c);
    }

    int b() {
        return this.f27372c;
    }

    c c() {
        return this.f27371b.get(0);
    }

    c d() {
        for (int i10 = 0; i10 < this.f27371b.size(); i10++) {
            c cVar = this.f27371b.get(i10);
            if (!cVar.f27387e) {
                return cVar;
            }
        }
        return null;
    }

    List<c> e() {
        return this.f27371b.subList(this.f27372c, this.f27373d + 1);
    }

    float f() {
        return this.f27370a;
    }

    List<c> g() {
        return this.f27371b;
    }

    c h() {
        return this.f27371b.get(this.f27373d);
    }

    int i() {
        return this.f27373d;
    }

    c j() {
        List<c> list = this.f27371b;
        return list.get(list.size() - 1);
    }

    c k() {
        for (int size = this.f27371b.size() - 1; size >= 0; size--) {
            c cVar = this.f27371b.get(size);
            if (!cVar.f27387e) {
                return cVar;
            }
        }
        return null;
    }

    int l() {
        Iterator<c> it = this.f27371b.iterator();
        int i10 = 0;
        while (it.hasNext()) {
            if (it.next().f27387e) {
                i10++;
            }
        }
        return this.f27371b.size() - i10;
    }

    private f(float f10, List<c> list, int i10, int i11) {
        this.f27370a = f10;
        this.f27371b = Collections.unmodifiableList(list);
        this.f27372c = i10;
        this.f27373d = i11;
    }
}
