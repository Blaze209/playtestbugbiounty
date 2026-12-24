package p203md;

import Wc.h;
import java.util.Iterator;
import kotlin.jvm.internal.l;
import p277rc.C3181o;
import p323ud.c;

/* JADX INFO: renamed from: md.f, reason: case insensitive filesystem */
/* JADX INFO: compiled from: typeEnhancement.kt */
/* JADX INFO: loaded from: classes3.dex */
final class C2991f implements h {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final c f40346q;

    public C2991f(c fqNameToMatch) {
        l.g(fqNameToMatch, "fqNameToMatch");
        this.f40346q = fqNameToMatch;
    }

    @Override // Wc.h
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public C2990e e(c fqName) {
        l.g(fqName, "fqName");
        if (l.c(fqName, this.f40346q)) {
            return C2990e.f40344a;
        }
        return null;
    }

    @Override // Wc.h
    public boolean isEmpty() {
        return false;
    }

    @Override // java.lang.Iterable
    public Iterator<Wc.c> iterator() {
        return C3181o.l().iterator();
    }

    @Override // Wc.h
    public boolean j(c cVar) {
        return h.b.b(this, cVar);
    }
}
