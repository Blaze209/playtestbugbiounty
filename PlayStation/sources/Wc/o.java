package Wc;

import java.util.Iterator;
import java.util.List;
import p277rc.C3175i;
import p277rc.C3181o;

/* JADX INFO: compiled from: Annotations.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class o implements h {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final List<h> f10365q;

    /* JADX WARN: Multi-variable type inference failed */
    public o(List<? extends h> delegates) {
        kotlin.jvm.internal.l.g(delegates, "delegates");
        this.f10365q = delegates;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final c m(p323ud.c cVar, h it) {
        kotlin.jvm.internal.l.g(it, "it");
        return it.e(cVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Yd.i n(h it) {
        kotlin.jvm.internal.l.g(it, "it");
        return C3181o.W(it);
    }

    @Override // Wc.h
    public c e(p323ud.c fqName) {
        kotlin.jvm.internal.l.g(fqName, "fqName");
        return (c) Yd.l.t(Yd.l.B(C3181o.W(this.f10365q), new m(fqName)));
    }

    @Override // Wc.h
    public boolean isEmpty() {
        List<h> list = this.f10365q;
        if (list != null && list.isEmpty()) {
            return true;
        }
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            if (!((h) it.next()).isEmpty()) {
                return false;
            }
        }
        return true;
    }

    @Override // java.lang.Iterable
    public Iterator<c> iterator() {
        return Yd.l.u(C3181o.W(this.f10365q), n.f10364q).iterator();
    }

    @Override // Wc.h
    public boolean j(p323ud.c fqName) {
        kotlin.jvm.internal.l.g(fqName, "fqName");
        Iterator it = C3181o.W(this.f10365q).iterator();
        while (it.hasNext()) {
            if (((h) it.next()).j(fqName)) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public o(h... delegates) {
        this((List<? extends h>) C3175i.q0(delegates));
        kotlin.jvm.internal.l.g(delegates, "delegates");
    }
}
