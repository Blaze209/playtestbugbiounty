package p016ad;

import java.util.Set;
import kotlin.jvm.internal.l;
import p033bd.B;
import p033bd.q;
import p081ed.InterfaceC2156u;
import p188ld.g;
import p188ld.u;
import p323ud.b;
import p323ud.c;

/* JADX INFO: compiled from: ReflectJavaClassFinder.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class d implements InterfaceC2156u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ClassLoader f13400a;

    public d(ClassLoader classLoader) {
        l.g(classLoader, "classLoader");
        this.f13400a = classLoader;
    }

    @Override // p081ed.InterfaceC2156u
    public u a(c fqName, boolean z10) {
        l.g(fqName, "fqName");
        return new B(fqName);
    }

    @Override // p081ed.InterfaceC2156u
    public g b(InterfaceC2156u.a request) {
        l.g(request, "request");
        b bVarA = request.a();
        c cVarF = bVarA.f();
        String strB = bVarA.g().b();
        l.f(strB, "asString(...)");
        String strA = Zd.l.A(strB, '.', '$', false, 4, null);
        if (!cVarF.d()) {
            strA = cVarF.b() + '.' + strA;
        }
        Class<?> clsA = e.a(this.f13400a, strA);
        if (clsA != null) {
            return new q(clsA);
        }
        return null;
    }

    @Override // p081ed.InterfaceC2156u
    public Set<String> c(c packageFqName) {
        l.g(packageFqName, "packageFqName");
        return null;
    }
}
