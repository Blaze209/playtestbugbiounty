package p081ed;

import Cd.e;
import Sc.j;
import Vc.InterfaceC1163b;
import Vc.h0;
import java.util.Map;
import kotlin.jvm.internal.l;
import p218nd.C;
import p323ud.f;

/* JADX INFO: renamed from: ed.f, reason: case insensitive filesystem */
/* JADX INFO: compiled from: specialBuiltinMembers.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class C2142f extends U {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final C2142f f32240o = new C2142f();

    private C2142f() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean l(h0 h0Var, InterfaceC1163b it) {
        l.g(it, "it");
        return U.f32192a.j().containsKey(C.d(h0Var));
    }

    public final f j(h0 functionDescriptor) {
        l.g(functionDescriptor, "functionDescriptor");
        Map<String, f> mapJ = U.f32192a.j();
        String strD = C.d(functionDescriptor);
        if (strD == null) {
            return null;
        }
        return mapJ.get(strD);
    }

    public final boolean k(h0 functionDescriptor) {
        l.g(functionDescriptor, "functionDescriptor");
        return j.g0(functionDescriptor) && e.i(functionDescriptor, false, new C2141e(functionDescriptor), 1, null) != null;
    }

    public final boolean m(h0 h0Var) {
        l.g(h0Var, "<this>");
        return l.c(h0Var.getName().d(), "removeAt") && l.c(C.d(h0Var), U.f32192a.h().d());
    }
}
