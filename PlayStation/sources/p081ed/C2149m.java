package p081ed;

import Cd.e;
import Sc.j;
import Vc.InterfaceC1163b;
import java.util.Collection;
import kotlin.jvm.internal.l;
import p277rc.C3181o;
import p323ud.f;

/* JADX INFO: renamed from: ed.m, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ClassicBuiltinSpecialProperties.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class C2149m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C2149m f32251a = new C2149m();

    private C2149m() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean c(InterfaceC1163b it) {
        l.g(it, "it");
        return f32251a.d(it);
    }

    private final boolean e(InterfaceC1163b interfaceC1163b) {
        if (C3181o.Y(C2146j.f32244a.c(), e.k(interfaceC1163b)) && interfaceC1163b.h().isEmpty()) {
            return true;
        }
        if (!j.g0(interfaceC1163b)) {
            return false;
        }
        Collection<? extends InterfaceC1163b> collectionE = interfaceC1163b.e();
        l.f(collectionE, "getOverriddenDescriptors(...)");
        if (!collectionE.isEmpty()) {
            for (InterfaceC1163b interfaceC1163b2 : collectionE) {
                C2149m c2149m = f32251a;
                l.d(interfaceC1163b2);
                if (c2149m.d(interfaceC1163b2)) {
                    return true;
                }
            }
        }
        return false;
    }

    public final String b(InterfaceC1163b interfaceC1163b) {
        f fVar;
        l.g(interfaceC1163b, "<this>");
        j.g0(interfaceC1163b);
        InterfaceC1163b interfaceC1163bI = e.i(e.w(interfaceC1163b), false, C2148l.f32250q, 1, null);
        if (interfaceC1163bI == null || (fVar = C2146j.f32244a.a().get(e.o(interfaceC1163bI))) == null) {
            return null;
        }
        return fVar.d();
    }

    public final boolean d(InterfaceC1163b callableMemberDescriptor) {
        l.g(callableMemberDescriptor, "callableMemberDescriptor");
        if (C2146j.f32244a.d().contains(callableMemberDescriptor.getName())) {
            return e(callableMemberDescriptor);
        }
        return false;
    }
}
