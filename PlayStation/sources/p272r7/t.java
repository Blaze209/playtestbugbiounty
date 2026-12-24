package p272r7;

import B7.a;
import android.content.Context;
import java.util.Collections;
import java.util.Set;
import p242p7.c;
import p242p7.i;
import p242p7.j;
import p362x7.e;
import p377y7.r;
import p377y7.v;

/* JADX INFO: compiled from: TransportRuntime.java */
/* JADX INFO: loaded from: classes2.dex */
public class t implements s {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static volatile u f45693e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a f45694a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final a f45695b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final e f45696c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final r f45697d;

    t(a aVar, a aVar2, e eVar, r rVar, v vVar) {
        this.f45694a = aVar;
        this.f45695b = aVar2;
        this.f45696c = eVar;
        this.f45697d = rVar;
        vVar.c();
    }

    private i b(n nVar) {
        return i.a().i(this.f45694a.a()).k(this.f45695b.a()).j(nVar.g()).h(new h(nVar.b(), nVar.d())).g(nVar.c().a()).d();
    }

    public static t c() {
        u uVar = f45693e;
        if (uVar != null) {
            return uVar.c();
        }
        throw new IllegalStateException("Not initialized!");
    }

    private static Set<c> d(f fVar) {
        return fVar instanceof g ? Collections.unmodifiableSet(((g) fVar).a()) : Collections.singleton(c.b("proto"));
    }

    public static void f(Context context) {
        if (f45693e == null) {
            synchronized (t.class) {
                try {
                    if (f45693e == null) {
                        f45693e = e.p().a(context).b();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    @Override // p272r7.s
    public void a(n nVar, j jVar) {
        this.f45696c.a(nVar.f().f(nVar.c().c()), b(nVar), jVar);
    }

    public r e() {
        return this.f45697d;
    }

    public i g(f fVar) {
        return new p(d(fVar), o.a().b(fVar.getName()).c(fVar.getExtras()).a(), this);
    }
}
