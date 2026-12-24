package Md;

import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.Set;
import p277rc.C3181o;

/* JADX INFO: renamed from: Md.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AbstractTypeChecker.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class C0873c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C0873c f6130a = new C0873c();

    private C0873c() {
    }

    private final boolean c(x0 x0Var, Qd.j jVar, Qd.m mVar) {
        Qd.o oVarJ = x0Var.j();
        if (oVarJ.C(jVar)) {
            return true;
        }
        if (oVarJ.f0(jVar)) {
            return false;
        }
        if (x0Var.n() && oVarJ.r(jVar)) {
            return true;
        }
        return oVarJ.D(oVarJ.e(jVar), mVar);
    }

    private final boolean e(x0 x0Var, Qd.j jVar, Qd.j jVar2) {
        Qd.o oVarJ = x0Var.j();
        if (C0883h.f6150b) {
            if (!oVarJ.c(jVar) && !oVarJ.t0(oVarJ.e(jVar))) {
                x0Var.l(jVar);
            }
            if (!oVarJ.c(jVar2)) {
                x0Var.l(jVar2);
            }
        }
        if (oVarJ.f0(jVar2) || oVarJ.F(jVar) || oVarJ.p(jVar)) {
            return true;
        }
        if ((jVar instanceof Qd.d) && oVarJ.V((Qd.d) jVar)) {
            return true;
        }
        C0873c c0873c = f6130a;
        if (c0873c.a(x0Var, jVar, x0.c.b.f6214a)) {
            return true;
        }
        if (oVarJ.F(jVar2) || c0873c.a(x0Var, jVar2, x0.c.d.f6216a) || oVarJ.m0(jVar)) {
            return false;
        }
        return c0873c.b(x0Var, jVar, oVarJ.e(jVar2));
    }

    public final boolean a(x0 x0Var, Qd.j type, x0.c supertypesPolicy) {
        kotlin.jvm.internal.l.g(x0Var, "<this>");
        kotlin.jvm.internal.l.g(type, "type");
        kotlin.jvm.internal.l.g(supertypesPolicy, "supertypesPolicy");
        Qd.o oVarJ = x0Var.j();
        if ((oVarJ.m0(type) && !oVarJ.f0(type)) || oVarJ.F(type)) {
            return true;
        }
        x0Var.k();
        ArrayDeque<Qd.j> arrayDequeH = x0Var.h();
        kotlin.jvm.internal.l.d(arrayDequeH);
        Set<Qd.j> setI = x0Var.i();
        kotlin.jvm.internal.l.d(setI);
        arrayDequeH.push(type);
        while (!arrayDequeH.isEmpty()) {
            if (setI.size() > 1000) {
                throw new IllegalStateException(("Too many supertypes for type: " + type + ". Supertypes = " + C3181o.p0(setI, null, null, null, 0, null, null, 63, null)).toString());
            }
            Qd.j jVarPop = arrayDequeH.pop();
            kotlin.jvm.internal.l.d(jVarPop);
            if (setI.add(jVarPop)) {
                x0.c cVar = oVarJ.f0(jVarPop) ? x0.c.C0087c.f6215a : supertypesPolicy;
                if (kotlin.jvm.internal.l.c(cVar, x0.c.C0087c.f6215a)) {
                    cVar = null;
                }
                if (cVar == null) {
                    continue;
                } else {
                    Qd.o oVarJ2 = x0Var.j();
                    Iterator<Qd.i> it = oVarJ2.N(oVarJ2.e(jVarPop)).iterator();
                    while (it.hasNext()) {
                        Qd.j jVarA = cVar.a(x0Var, it.next());
                        if ((oVarJ.m0(jVarA) && !oVarJ.f0(jVarA)) || oVarJ.F(jVarA)) {
                            x0Var.e();
                            return true;
                        }
                        arrayDequeH.add(jVarA);
                    }
                }
            }
        }
        x0Var.e();
        return false;
    }

    public final boolean b(x0 state, Qd.j start, Qd.m end) {
        kotlin.jvm.internal.l.g(state, "state");
        kotlin.jvm.internal.l.g(start, "start");
        kotlin.jvm.internal.l.g(end, "end");
        Qd.o oVarJ = state.j();
        if (f6130a.c(state, start, end)) {
            return true;
        }
        state.k();
        ArrayDeque<Qd.j> arrayDequeH = state.h();
        kotlin.jvm.internal.l.d(arrayDequeH);
        Set<Qd.j> setI = state.i();
        kotlin.jvm.internal.l.d(setI);
        arrayDequeH.push(start);
        while (!arrayDequeH.isEmpty()) {
            if (setI.size() > 1000) {
                throw new IllegalStateException(("Too many supertypes for type: " + start + ". Supertypes = " + C3181o.p0(setI, null, null, null, 0, null, null, 63, null)).toString());
            }
            Qd.j jVarPop = arrayDequeH.pop();
            kotlin.jvm.internal.l.d(jVarPop);
            if (setI.add(jVarPop)) {
                x0.c cVar = oVarJ.f0(jVarPop) ? x0.c.C0087c.f6215a : x0.c.b.f6214a;
                if (kotlin.jvm.internal.l.c(cVar, x0.c.C0087c.f6215a)) {
                    cVar = null;
                }
                if (cVar == null) {
                    continue;
                } else {
                    Qd.o oVarJ2 = state.j();
                    Iterator<Qd.i> it = oVarJ2.N(oVarJ2.e(jVarPop)).iterator();
                    while (it.hasNext()) {
                        Qd.j jVarA = cVar.a(state, it.next());
                        if (f6130a.c(state, jVarA, end)) {
                            state.e();
                            return true;
                        }
                        arrayDequeH.add(jVarA);
                    }
                }
            }
        }
        state.e();
        return false;
    }

    public final boolean d(x0 state, Qd.j subType, Qd.j superType) {
        kotlin.jvm.internal.l.g(state, "state");
        kotlin.jvm.internal.l.g(subType, "subType");
        kotlin.jvm.internal.l.g(superType, "superType");
        return e(state, subType, superType);
    }
}
