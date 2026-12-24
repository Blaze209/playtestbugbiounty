package Kd;

import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: Kd.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: DeserializedAnnotations.kt */
/* JADX INFO: loaded from: classes3.dex */
public class C0801a implements Wc.h {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    static final /* synthetic */ Mc.l<Object>[] f5125u = {kotlin.jvm.internal.D.h(new kotlin.jvm.internal.x(kotlin.jvm.internal.D.b(C0801a.class), "annotations", "getAnnotations()Ljava/util/List;"))};

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final Ld.i f5126q;

    public C0801a(Ld.n storageManager, Fc.a<? extends List<? extends Wc.c>> compute) {
        kotlin.jvm.internal.l.g(storageManager, "storageManager");
        kotlin.jvm.internal.l.g(compute, "compute");
        this.f5126q = storageManager.f(compute);
    }

    private final List<Wc.c> b() {
        return (List) Ld.m.a(this.f5126q, this, f5125u[0]);
    }

    @Override // Wc.h
    public Wc.c e(p323ud.c cVar) {
        return Wc.h.b.a(this, cVar);
    }

    @Override // Wc.h
    public boolean isEmpty() {
        return b().isEmpty();
    }

    @Override // java.lang.Iterable
    public Iterator<Wc.c> iterator() {
        return b().iterator();
    }

    @Override // Wc.h
    public boolean j(p323ud.c cVar) {
        return Wc.h.b.b(this, cVar);
    }
}
