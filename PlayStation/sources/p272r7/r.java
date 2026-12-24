package p272r7;

import p242p7.c;
import p242p7.d;
import p242p7.g;
import p242p7.h;
import p242p7.j;

/* JADX INFO: compiled from: TransportImpl.java */
/* JADX INFO: loaded from: classes2.dex */
final class r<T> implements h<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final o f45688a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f45689b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final c f45690c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final g<T, byte[]> f45691d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final s f45692e;

    r(o oVar, String str, c cVar, g<T, byte[]> gVar, s sVar) {
        this.f45688a = oVar;
        this.f45689b = str;
        this.f45690c = cVar;
        this.f45691d = gVar;
        this.f45692e = sVar;
    }

    @Override // p242p7.h
    public void a(d<T> dVar) {
        d(dVar, new j() { // from class: r7.q
            @Override // p242p7.j
            public final void a(Exception exc) {
                r.c(exc);
            }
        });
    }

    public void d(d<T> dVar, j jVar) {
        this.f45692e.a(n.a().e(this.f45688a).c(dVar).f(this.f45689b).d(this.f45691d).b(this.f45690c).a(), jVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void c(Exception exc) {
    }
}
