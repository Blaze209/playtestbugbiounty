package F3;

import java.util.Arrays;
import java.util.List;
import p358x3.C3296k;
import p358x3.L;

/* JADX INFO: compiled from: ShapeGroup.java */
/* JADX INFO: loaded from: classes.dex */
public class q implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f2450a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List<c> f2451b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f2452c;

    public q(String str, List<c> list, boolean z10) {
        this.f2450a = str;
        this.f2451b = list;
        this.f2452c = z10;
    }

    @Override // F3.c
    public p388z3.c a(L l10, C3296k c3296k, G3.b bVar) {
        return new p388z3.d(l10, bVar, this, c3296k);
    }

    public List<c> b() {
        return this.f2451b;
    }

    public String c() {
        return this.f2450a;
    }

    public boolean d() {
        return this.f2452c;
    }

    public String toString() {
        return "ShapeGroup{name='" + this.f2450a + "' Shapes: " + Arrays.toString(this.f2451b.toArray()) + '}';
    }
}
