package p218nd;

import Id.C0757i;
import Id.InterfaceC0758j;
import Wd.c;
import kotlin.jvm.internal.l;
import p323ud.b;

/* JADX INFO: compiled from: JavaClassDataFinder.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class o implements InterfaceC0758j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final v f41005a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final n f41006b;

    public o(v kotlinClassFinder, n deserializedDescriptorResolver) {
        l.g(kotlinClassFinder, "kotlinClassFinder");
        l.g(deserializedDescriptorResolver, "deserializedDescriptorResolver");
        this.f41005a = kotlinClassFinder;
        this.f41006b = deserializedDescriptorResolver;
    }

    @Override // Id.InterfaceC0758j
    public C0757i a(b classId) {
        l.g(classId, "classId");
        x xVarB = w.b(this.f41005a, classId, c.a(this.f41006b.f().g()));
        if (xVarB == null) {
            return null;
        }
        l.c(xVarB.f(), classId);
        return this.f41006b.l(xVarB);
    }
}
