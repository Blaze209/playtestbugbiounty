package Nd;

import Md.x0;

/* JADX INFO: renamed from: Nd.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ClassicTypeCheckerState.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class C0961a {
    public static final x0 a(boolean z10, boolean z11, InterfaceC0962b typeSystemContext, f kotlinTypePreparator, g kotlinTypeRefiner) {
        kotlin.jvm.internal.l.g(typeSystemContext, "typeSystemContext");
        kotlin.jvm.internal.l.g(kotlinTypePreparator, "kotlinTypePreparator");
        kotlin.jvm.internal.l.g(kotlinTypeRefiner, "kotlinTypeRefiner");
        return new x0(z10, z11, true, typeSystemContext, kotlinTypePreparator, kotlinTypeRefiner);
    }

    public static /* synthetic */ x0 b(boolean z10, boolean z11, InterfaceC0962b interfaceC0962b, f fVar, g gVar, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z11 = true;
        }
        if ((i10 & 4) != 0) {
            interfaceC0962b = u.f6374a;
        }
        if ((i10 & 8) != 0) {
            fVar = f.a.f6347a;
        }
        if ((i10 & 16) != 0) {
            gVar = g.a.f6348a;
        }
        return a(z10, z11, interfaceC0962b, fVar, gVar);
    }
}
