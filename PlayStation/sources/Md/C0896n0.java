package Md;

import Vc.InterfaceC1169h;
import Vc.InterfaceC1170i;
import Vc.InterfaceC1174m;
import Vc.InterfaceC1186z;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p277rc.C3181o;

/* JADX INFO: renamed from: Md.n0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: StarProjectionImpl.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class C0896n0 {

    /* JADX INFO: renamed from: Md.n0$a */
    /* JADX INFO: compiled from: StarProjectionImpl.kt */
    public static final class a extends z0 {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ List<y0> f6166d;

        /* JADX WARN: Multi-variable type inference failed */
        a(List<? extends y0> list) {
            this.f6166d = list;
        }

        @Override // Md.z0
        public E0 k(y0 key) {
            kotlin.jvm.internal.l.g(key, "key");
            if (!this.f6166d.contains(key)) {
                return null;
            }
            InterfaceC1169h interfaceC1169hT = key.t();
            kotlin.jvm.internal.l.e(interfaceC1169hT, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.TypeParameterDescriptor");
            return M0.s((Vc.n0) interfaceC1169hT);
        }
    }

    private static final U a(List<? extends y0> list, List<? extends U> list2, Sc.j jVar) {
        U uP = J0.g(new a(list)).p((U) C3181o.g0(list2), Q0.OUT_VARIANCE);
        if (uP != null) {
            return uP;
        }
        AbstractC0880f0 abstractC0880f0Y = jVar.y();
        kotlin.jvm.internal.l.f(abstractC0880f0Y, "getDefaultBound(...)");
        return abstractC0880f0Y;
    }

    public static final U b(Vc.n0 n0Var) {
        kotlin.jvm.internal.l.g(n0Var, "<this>");
        InterfaceC1174m interfaceC1174mB = n0Var.b();
        kotlin.jvm.internal.l.f(interfaceC1174mB, "getContainingDeclaration(...)");
        if (interfaceC1174mB instanceof InterfaceC1170i) {
            List<Vc.n0> parameters = ((InterfaceC1170i) interfaceC1174mB).l().getParameters();
            kotlin.jvm.internal.l.f(parameters, "getParameters(...)");
            ArrayList arrayList = new ArrayList(C3181o.w(parameters, 10));
            Iterator<T> it = parameters.iterator();
            while (it.hasNext()) {
                y0 y0VarL = ((Vc.n0) it.next()).l();
                kotlin.jvm.internal.l.f(y0VarL, "getTypeConstructor(...)");
                arrayList.add(y0VarL);
            }
            List<U> upperBounds = n0Var.getUpperBounds();
            kotlin.jvm.internal.l.f(upperBounds, "getUpperBounds(...)");
            return a(arrayList, upperBounds, Cd.e.m(n0Var));
        }
        if (!(interfaceC1174mB instanceof InterfaceC1186z)) {
            throw new IllegalArgumentException("Unsupported descriptor type to build star projection type based on type parameters of it");
        }
        List<Vc.n0> typeParameters = ((InterfaceC1186z) interfaceC1174mB).getTypeParameters();
        kotlin.jvm.internal.l.f(typeParameters, "getTypeParameters(...)");
        ArrayList arrayList2 = new ArrayList(C3181o.w(typeParameters, 10));
        Iterator<T> it2 = typeParameters.iterator();
        while (it2.hasNext()) {
            y0 y0VarL2 = ((Vc.n0) it2.next()).l();
            kotlin.jvm.internal.l.f(y0VarL2, "getTypeConstructor(...)");
            arrayList2.add(y0VarL2);
        }
        List<U> upperBounds2 = n0Var.getUpperBounds();
        kotlin.jvm.internal.l.f(upperBounds2, "getUpperBounds(...)");
        return a(arrayList2, upperBounds2, Cd.e.m(n0Var));
    }
}
