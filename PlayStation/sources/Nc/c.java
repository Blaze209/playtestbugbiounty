package Nc;

import Mc.e;
import Mc.o;
import Mc.q;
import Mc.r;
import Md.AbstractC0880f0;
import Md.C0894m0;
import Md.G0;
import Md.Q0;
import Md.U;
import Md.X;
import Md.u0;
import Md.y0;
import Pc.U0;
import Pc.Y;
import Pc.Y0;
import Qd.l;
import Vc.InterfaceC1169h;
import Vc.n0;
import java.lang.annotation.Annotation;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import p277rc.C3181o;

/* JADX INFO: compiled from: KClassifiers.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u001b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a=\u0010\t\u001a\u00020\b*\u00020\u00002\u000e\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u00012\b\b\u0002\u0010\u0005\u001a\u00020\u00042\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0001H\u0007¢\u0006\u0004\b\t\u0010\n\u001a5\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r2\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"LMc/e;", "", "LMc/q;", "arguments", "", "nullable", "", "annotations", "LMc/o;", "b", "(LMc/e;Ljava/util/List;ZLjava/util/List;)LMc/o;", "LMd/u0;", "attributes", "LMd/y0;", "typeConstructor", "LMd/f0;", "a", "(LMd/u0;LMd/y0;Ljava/util/List;Z)LMd/f0;", "kotlin-reflection"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class c {

    /* JADX INFO: compiled from: KClassifiers.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f6333a;

        static {
            int[] iArr = new int[r.values().length];
            try {
                iArr[r.INVARIANT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[r.IN.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[r.OUT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f6333a = iArr;
        }
    }

    private static final AbstractC0880f0 a(u0 u0Var, y0 y0Var, List<q> list, boolean z10) {
        l c0894m0;
        List<n0> parameters = y0Var.getParameters();
        kotlin.jvm.internal.l.f(parameters, "getParameters(...)");
        ArrayList arrayList = new ArrayList(C3181o.w(list, 10));
        int i10 = 0;
        for (Object obj : list) {
            int i11 = i10 + 1;
            if (i10 < 0) {
                C3181o.v();
            }
            q qVar = (q) obj;
            U0 u10 = (U0) qVar.c();
            U uW = u10 != null ? u10.getType() : null;
            r rVarD = qVar.d();
            int i12 = rVarD == null ? -1 : a.f6333a[rVarD.ordinal()];
            if (i12 == -1) {
                n0 n0Var = parameters.get(i10);
                kotlin.jvm.internal.l.f(n0Var, "get(...)");
                c0894m0 = new C0894m0(n0Var);
            } else if (i12 == 1) {
                Q0 q10 = Q0.INVARIANT;
                kotlin.jvm.internal.l.d(uW);
                c0894m0 = new G0(q10, uW);
            } else if (i12 == 2) {
                Q0 q11 = Q0.IN_VARIANCE;
                kotlin.jvm.internal.l.d(uW);
                c0894m0 = new G0(q11, uW);
            } else {
                if (i12 != 3) {
                    throw new p262qc.l();
                }
                Q0 q12 = Q0.OUT_VARIANCE;
                kotlin.jvm.internal.l.d(uW);
                c0894m0 = new G0(q12, uW);
            }
            arrayList.add(c0894m0);
            i10 = i11;
        }
        return X.k(u0Var, y0Var, arrayList, z10, null, 16, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final o b(e eVar, List<q> arguments, boolean z10, List<? extends Annotation> annotations) {
        InterfaceC1169h interfaceC1169hH;
        kotlin.jvm.internal.l.g(eVar, "<this>");
        kotlin.jvm.internal.l.g(arguments, "arguments");
        kotlin.jvm.internal.l.g(annotations, "annotations");
        Fc.a aVar = null;
        Object[] objArr = 0;
        Y y10 = eVar instanceof Y ? (Y) eVar : null;
        if (y10 == null || (interfaceC1169hH = y10.getDescriptor()) == null) {
            throw new Y0("Cannot create type for an unsupported classifier: " + eVar + " (" + eVar.getClass() + ')');
        }
        y0 y0VarL = interfaceC1169hH.l();
        kotlin.jvm.internal.l.f(y0VarL, "getTypeConstructor(...)");
        List<n0> parameters = y0VarL.getParameters();
        kotlin.jvm.internal.l.f(parameters, "getParameters(...)");
        if (parameters.size() == arguments.size()) {
            return new U0(a(annotations.isEmpty() ? u0.f6192u.j() : u0.f6192u.j(), y0VarL, arguments, z10), aVar, 2, objArr == true ? 1 : 0);
        }
        throw new IllegalArgumentException("Class declares " + parameters.size() + " type parameters, but " + arguments.size() + " were provided.");
    }
}
