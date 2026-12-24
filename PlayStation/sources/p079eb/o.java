package p079eb;

import p126hb.b;

/* JADX INFO: compiled from: SsoSpec.java */
/* JADX INFO: loaded from: classes2.dex */
public class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final p f32065a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f32066b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f32067c;

    public o(p pVar) {
        this(pVar, 0);
    }

    private static String a(p pVar) {
        if (pVar == p.SSO_SERVICE) {
            return b.c().c();
        }
        return null;
    }

    public int b() {
        return this.f32066b;
    }

    public String c() {
        return this.f32067c;
    }

    public p d() {
        return this.f32065a;
    }

    public o(p pVar, int i10) {
        this.f32065a = pVar;
        this.f32066b = i10;
        this.f32067c = a(pVar);
    }
}
