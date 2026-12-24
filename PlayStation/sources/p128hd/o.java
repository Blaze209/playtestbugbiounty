package p128hd;

import Dd.c;
import Vc.InterfaceC1166e;
import kotlin.jvm.internal.l;
import p188ld.g;

/* JADX INFO: compiled from: ModuleClassResolver.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class o implements n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public c f36776a;

    @Override // p128hd.n
    public InterfaceC1166e a(g javaClass) {
        l.g(javaClass, "javaClass");
        return b().b(javaClass);
    }

    public final c b() {
        c cVar = this.f36776a;
        if (cVar != null) {
            return cVar;
        }
        l.u("resolver");
        return null;
    }

    public final void c(c cVar) {
        l.g(cVar, "<set-?>");
        this.f36776a = cVar;
    }
}
