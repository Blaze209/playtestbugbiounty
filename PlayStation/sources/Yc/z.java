package Yc;

import Md.H0;
import Vc.InterfaceC1166e;
import Vc.InterfaceC1169h;
import Vc.InterfaceC1174m;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: ModuleAwareClassDescriptor.kt */
/* JADX INFO: loaded from: classes3.dex */
public abstract class z implements InterfaceC1166e {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final a f11610q = new a(null);

    /* JADX INFO: compiled from: ModuleAwareClassDescriptor.kt */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final Fd.k a(InterfaceC1166e interfaceC1166e, H0 typeSubstitution, Nd.g kotlinTypeRefiner) {
            Fd.k kVarG;
            kotlin.jvm.internal.l.g(interfaceC1166e, "<this>");
            kotlin.jvm.internal.l.g(typeSubstitution, "typeSubstitution");
            kotlin.jvm.internal.l.g(kotlinTypeRefiner, "kotlinTypeRefiner");
            z zVar = interfaceC1166e instanceof z ? (z) interfaceC1166e : null;
            if (zVar != null && (kVarG = zVar.G(typeSubstitution, kotlinTypeRefiner)) != null) {
                return kVarG;
            }
            Fd.k kVarH0 = interfaceC1166e.h0(typeSubstitution);
            kotlin.jvm.internal.l.f(kVarH0, "getMemberScope(...)");
            return kVarH0;
        }

        public final Fd.k b(InterfaceC1166e interfaceC1166e, Nd.g kotlinTypeRefiner) {
            Fd.k kVarY;
            kotlin.jvm.internal.l.g(interfaceC1166e, "<this>");
            kotlin.jvm.internal.l.g(kotlinTypeRefiner, "kotlinTypeRefiner");
            z zVar = interfaceC1166e instanceof z ? (z) interfaceC1166e : null;
            if (zVar != null && (kVarY = zVar.Y(kotlinTypeRefiner)) != null) {
                return kVarY;
            }
            Fd.k kVarD0 = interfaceC1166e.D0();
            kotlin.jvm.internal.l.f(kVarD0, "getUnsubstitutedMemberScope(...)");
            return kVarD0;
        }

        private a() {
        }
    }

    protected abstract Fd.k G(H0 h10, Nd.g gVar);

    protected abstract Fd.k Y(Nd.g gVar);

    @Override // Vc.InterfaceC1166e, Vc.InterfaceC1174m
    public /* bridge */ /* synthetic */ InterfaceC1169h a() {
        return a();
    }

    @Override // Vc.InterfaceC1174m
    public /* bridge */ /* synthetic */ InterfaceC1174m a() {
        return a();
    }
}
