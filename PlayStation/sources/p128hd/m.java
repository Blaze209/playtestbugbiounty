package p128hd;

import Ld.h;
import Vc.InterfaceC1174m;
import Vc.n0;
import Wd.a;
import java.util.Map;
import kotlin.jvm.internal.l;
import p143id.c0;
import p188ld.y;
import p188ld.z;

/* JADX INFO: compiled from: resolvers.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class m implements p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final k f36771a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final InterfaceC1174m f36772b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f36773c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Map<y, Integer> f36774d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final h<y, c0> f36775e;

    public m(k c10, InterfaceC1174m containingDeclaration, z typeParameterOwner, int i10) {
        l.g(c10, "c");
        l.g(containingDeclaration, "containingDeclaration");
        l.g(typeParameterOwner, "typeParameterOwner");
        this.f36771a = c10;
        this.f36772b = containingDeclaration;
        this.f36773c = i10;
        this.f36774d = a.d(typeParameterOwner.getTypeParameters());
        this.f36775e = c10.e().i(new l(this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final c0 c(m mVar, y typeParameter) {
        l.g(typeParameter, "typeParameter");
        Integer num = mVar.f36774d.get(typeParameter);
        if (num == null) {
            return null;
        }
        return new c0(c.k(c.d(mVar.f36771a, mVar), mVar.f36772b.getAnnotations()), typeParameter, mVar.f36773c + num.intValue(), mVar.f36772b);
    }

    @Override // p128hd.p
    public n0 a(y javaTypeParameter) {
        l.g(javaTypeParameter, "javaTypeParameter");
        c0 c0VarInvoke = this.f36775e.invoke(javaTypeParameter);
        return c0VarInvoke != null ? c0VarInvoke : this.f36771a.f().a(javaTypeParameter);
    }
}
