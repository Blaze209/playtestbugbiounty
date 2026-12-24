package Ee;

import De.g;
import De.h;

/* JADX INFO: compiled from: AndroidComponents.java */
/* JADX INFO: loaded from: classes3.dex */
public abstract class a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final a f2103c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final g f2104a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final h f2105b;

    static {
        f2103c = b.c() ? b.b() : null;
    }

    public a(g gVar, h hVar) {
        this.f2104a = gVar;
        this.f2105b = hVar;
    }

    public static boolean a() {
        return f2103c != null;
    }

    public static a b() {
        return f2103c;
    }
}
