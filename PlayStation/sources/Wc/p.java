package Wc;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: Annotations.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class p implements h {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final h f10366q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final boolean f10367u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final Function1<p323ud.c, Boolean> f10368v;

    /* JADX WARN: Multi-variable type inference failed */
    public p(h delegate, boolean z10, Function1<? super p323ud.c, Boolean> fqNameFilter) {
        kotlin.jvm.internal.l.g(delegate, "delegate");
        kotlin.jvm.internal.l.g(fqNameFilter, "fqNameFilter");
        this.f10366q = delegate;
        this.f10367u = z10;
        this.f10368v = fqNameFilter;
    }

    private final boolean b(c cVar) {
        p323ud.c cVarD = cVar.d();
        return cVarD != null && this.f10368v.invoke(cVarD).booleanValue();
    }

    @Override // Wc.h
    public c e(p323ud.c fqName) {
        kotlin.jvm.internal.l.g(fqName, "fqName");
        if (this.f10368v.invoke(fqName).booleanValue()) {
            return this.f10366q.e(fqName);
        }
        return null;
    }

    @Override // Wc.h
    public boolean isEmpty() {
        boolean z10;
        h hVar = this.f10366q;
        if (!(hVar instanceof Collection) || !((Collection) hVar).isEmpty()) {
            Iterator<c> it = hVar.iterator();
            while (true) {
                if (!it.hasNext()) {
                    z10 = false;
                    break;
                }
                if (b(it.next())) {
                    z10 = true;
                    break;
                }
            }
        } else {
            z10 = false;
            break;
        }
        if (this.f10367u) {
            return !z10;
        }
        return z10;
    }

    @Override // java.lang.Iterable
    public Iterator<c> iterator() {
        h hVar = this.f10366q;
        ArrayList arrayList = new ArrayList();
        for (c cVar : hVar) {
            if (b(cVar)) {
                arrayList.add(cVar);
            }
        }
        return arrayList.iterator();
    }

    @Override // Wc.h
    public boolean j(p323ud.c fqName) {
        kotlin.jvm.internal.l.g(fqName, "fqName");
        if (this.f10368v.invoke(fqName).booleanValue()) {
            return this.f10366q.j(fqName);
        }
        return false;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public p(h delegate, Function1<? super p323ud.c, Boolean> fqNameFilter) {
        this(delegate, false, fqNameFilter);
        kotlin.jvm.internal.l.g(delegate, "delegate");
        kotlin.jvm.internal.l.g(fqNameFilter, "fqNameFilter");
    }
}
