package p081ed;

import Vc.InterfaceC1162a;
import Vc.InterfaceC1166e;
import Vc.a0;
import kotlin.jvm.internal.l;
import p143id.C2820d;
import p383yd.j;

/* JADX INFO: renamed from: ed.s, reason: case insensitive filesystem */
/* JADX INFO: compiled from: FieldOverridabilityCondition.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class C2154s implements j {
    @Override // p383yd.j
    public j.b a(InterfaceC1162a superDescriptor, InterfaceC1162a subDescriptor, InterfaceC1166e interfaceC1166e) {
        l.g(superDescriptor, "superDescriptor");
        l.g(subDescriptor, "subDescriptor");
        if (!(subDescriptor instanceof a0) || !(superDescriptor instanceof a0)) {
            return j.b.UNKNOWN;
        }
        a0 a0Var = (a0) subDescriptor;
        a0 a0Var2 = (a0) superDescriptor;
        if (!l.c(a0Var.getName(), a0Var2.getName())) {
            return j.b.UNKNOWN;
        }
        if (C2820d.a(a0Var) && C2820d.a(a0Var2)) {
            return j.b.OVERRIDABLE;
        }
        return (C2820d.a(a0Var) || C2820d.a(a0Var2)) ? j.b.INCOMPATIBLE : j.b.UNKNOWN;
    }

    @Override // p383yd.j
    public j.a b() {
        return j.a.BOTH;
    }
}
