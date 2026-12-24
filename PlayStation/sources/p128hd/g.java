package p128hd;

import Sc.p;
import Wc.c;
import Wc.h;
import java.util.Iterator;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.l;
import p097fd.d;
import p188ld.InterfaceC2969a;
import p188ld.InterfaceC2972d;
import p277rc.C3181o;

/* JADX INFO: compiled from: LazyJavaAnnotations.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class g implements h {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final k f36757q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final InterfaceC2972d f36758u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final boolean f36759v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final Ld.h<InterfaceC2969a, c> f36760w;

    public g(k c10, InterfaceC2972d annotationOwner, boolean z10) {
        l.g(c10, "c");
        l.g(annotationOwner, "annotationOwner");
        this.f36757q = c10;
        this.f36758u = annotationOwner;
        this.f36759v = z10;
        this.f36760w = c10.a().u().i(new f(this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final c c(g gVar, InterfaceC2969a annotation) {
        l.g(annotation, "annotation");
        return d.f33643a.e(annotation, gVar.f36757q, gVar.f36759v);
    }

    @Override // Wc.h
    public c e(p323ud.c fqName) {
        c cVarInvoke;
        l.g(fqName, "fqName");
        InterfaceC2969a interfaceC2969aE = this.f36758u.e(fqName);
        return (interfaceC2969aE == null || (cVarInvoke = this.f36760w.invoke(interfaceC2969aE)) == null) ? d.f33643a.a(fqName, this.f36758u, this.f36757q) : cVarInvoke;
    }

    @Override // Wc.h
    public boolean isEmpty() {
        return this.f36758u.getAnnotations().isEmpty() && !this.f36758u.l();
    }

    @Override // java.lang.Iterable
    public Iterator<c> iterator() {
        return Yd.l.s(Yd.l.F(Yd.l.A(C3181o.W(this.f36758u.getAnnotations()), this.f36760w), d.f33643a.a(p.a.f8406y, this.f36758u, this.f36757q))).iterator();
    }

    @Override // Wc.h
    public boolean j(p323ud.c cVar) {
        return h.b.b(this, cVar);
    }

    public /* synthetic */ g(k kVar, InterfaceC2972d interfaceC2972d, boolean z10, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(kVar, interfaceC2972d, (i10 & 4) != 0 ? false : z10);
    }
}
