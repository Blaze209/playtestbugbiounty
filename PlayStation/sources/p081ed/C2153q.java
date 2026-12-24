package p081ed;

import Md.D0;
import Md.U;
import Vc.InterfaceC1162a;
import Vc.InterfaceC1166e;
import Vc.d0;
import Vc.h0;
import Vc.n0;
import Vc.u0;
import Yd.i;
import java.util.List;
import kotlin.jvm.internal.l;
import p113gd.e;
import p158jd.k;
import p277rc.C3181o;
import p383yd.j;
import p383yd.o;

/* JADX INFO: renamed from: ed.q, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ErasedOverridabilityCondition.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class C2153q implements j {

    /* JADX INFO: renamed from: ed.q$a */
    /* JADX INFO: compiled from: ErasedOverridabilityCondition.kt */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f32254a;

        static {
            int[] iArr = new int[o.i.a.values().length];
            try {
                iArr[o.i.a.OVERRIDABLE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            f32254a = iArr;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final U d(u0 u0Var) {
        return u0Var.getType();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p383yd.j
    public j.b a(InterfaceC1162a superDescriptor, InterfaceC1162a subDescriptor, InterfaceC1166e interfaceC1166e) {
        l.g(superDescriptor, "superDescriptor");
        l.g(subDescriptor, "subDescriptor");
        if (subDescriptor instanceof e) {
            e eVar = (e) subDescriptor;
            List<n0> typeParameters = eVar.getTypeParameters();
            l.f(typeParameters, "getTypeParameters(...)");
            if (typeParameters.isEmpty()) {
                o.i iVarW = o.w(superDescriptor, subDescriptor);
                D0 d10 = null;
                Object[] objArr = 0;
                if ((iVarW != null ? iVarW.c() : null) != null) {
                    return j.b.UNKNOWN;
                }
                List<u0> listH = eVar.h();
                l.f(listH, "getValueParameters(...)");
                i iVarA = Yd.l.A(C3181o.W(listH), C2152p.f32253q);
                U returnType = eVar.getReturnType();
                l.d(returnType);
                i iVarF = Yd.l.F(iVarA, returnType);
                d0 d0VarJ0 = eVar.j0();
                for (U u10 : Yd.l.E(iVarF, C3181o.p(d0VarJ0 != null ? d0VarJ0.getType() : null))) {
                    if (!u10.L0().isEmpty() && !(u10.Q0() instanceof k)) {
                        return j.b.UNKNOWN;
                    }
                }
                InterfaceC1162a interfaceC1162aC = superDescriptor.c(new p158jd.i(d10, 1, objArr == true ? 1 : 0).c());
                if (interfaceC1162aC == null) {
                    return j.b.UNKNOWN;
                }
                if (interfaceC1162aC instanceof h0) {
                    h0 h0Var = (h0) interfaceC1162aC;
                    List<n0> typeParameters2 = h0Var.getTypeParameters();
                    l.f(typeParameters2, "getTypeParameters(...)");
                    if (!typeParameters2.isEmpty()) {
                        interfaceC1162aC = h0Var.u().o(C3181o.l()).b();
                        l.d(interfaceC1162aC);
                    }
                }
                o.i.a aVarC = o.f50089f.F(interfaceC1162aC, subDescriptor, false).c();
                l.f(aVarC, "getResult(...)");
                return a.f32254a[aVarC.ordinal()] == 1 ? j.b.OVERRIDABLE : j.b.UNKNOWN;
            }
        }
        return j.b.UNKNOWN;
    }

    @Override // p383yd.j
    public j.a b() {
        return j.a.SUCCESS_ONLY;
    }
}
