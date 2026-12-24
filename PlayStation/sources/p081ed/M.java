package p081ed;

import Ld.f;
import Ld.h;
import java.util.Map;
import kotlin.jvm.internal.l;
import p323ud.c;
import p323ud.e;

/* JADX INFO: compiled from: JavaNullabilityAnnotationSettings.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class M<T> implements K<T> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map<c, T> f32179b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final f f32180c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final h<c, T> f32181d;

    /* JADX WARN: Multi-variable type inference failed */
    public M(Map<c, ? extends T> states) {
        l.g(states, "states");
        this.f32179b = states;
        f fVar = new f("Java nullability annotation states");
        this.f32180c = fVar;
        h<c, T> hVarI = fVar.i(new L(this));
        l.f(hVarI, "createMemoizedFunctionWithNullableValues(...)");
        this.f32181d = hVarI;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object c(M m10, c cVar) {
        l.d(cVar);
        return e.a(cVar, m10.f32179b);
    }

    @Override // p081ed.K
    public T a(c fqName) {
        l.g(fqName, "fqName");
        return this.f32181d.invoke(fqName);
    }
}
