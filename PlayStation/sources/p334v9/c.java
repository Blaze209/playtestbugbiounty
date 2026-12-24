package p334v9;

import java.util.Iterator;
import java.util.Set;
import p029b9.C1738c;
import p029b9.InterfaceC1739d;
import p029b9.g;
import p029b9.q;

/* JADX INFO: compiled from: DefaultUserAgentPublisher.java */
/* JADX INFO: loaded from: classes2.dex */
public class c implements i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f47845a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final d f47846b;

    c(Set<f> set, d dVar) {
        this.f47845a = e(set);
        this.f47846b = dVar;
    }

    public static C1738c<i> c() {
        return C1738c.e(i.class).b(q.m(f.class)).e(new g() { // from class: v9.b
            @Override // p029b9.g
            public final Object a(InterfaceC1739d interfaceC1739d) {
                return c.d(interfaceC1739d);
            }
        }).d();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ i d(InterfaceC1739d interfaceC1739d) {
        return new c(interfaceC1739d.e(f.class), d.a());
    }

    private static String e(Set<f> set) {
        StringBuilder sb2 = new StringBuilder();
        Iterator<f> it = set.iterator();
        while (it.hasNext()) {
            f next = it.next();
            sb2.append(next.b());
            sb2.append('/');
            sb2.append(next.c());
            if (it.hasNext()) {
                sb2.append(' ');
            }
        }
        return sb2.toString();
    }

    @Override // p334v9.i
    public String a() {
        if (this.f47846b.b().isEmpty()) {
            return this.f47845a;
        }
        return this.f47845a + ' ' + e(this.f47846b.b());
    }
}
