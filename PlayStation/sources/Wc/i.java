package Wc;

import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: AnnotationsImpl.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class i implements h {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final List<c> f10356q;

    /* JADX WARN: Multi-variable type inference failed */
    public i(List<? extends c> annotations) {
        kotlin.jvm.internal.l.g(annotations, "annotations");
        this.f10356q = annotations;
    }

    @Override // Wc.h
    public c e(p323ud.c cVar) {
        return h.b.a(this, cVar);
    }

    @Override // Wc.h
    public boolean isEmpty() {
        return this.f10356q.isEmpty();
    }

    @Override // java.lang.Iterable
    public Iterator<c> iterator() {
        return this.f10356q.iterator();
    }

    @Override // Wc.h
    public boolean j(p323ud.c cVar) {
        return h.b.b(this, cVar);
    }

    public String toString() {
        return this.f10356q.toString();
    }
}
