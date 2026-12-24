package Tc;

import Ld.n;
import Sc.h;
import Vc.I;
import Vc.InterfaceC1166e;
import Vc.O;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.jvm.internal.l;
import p277rc.C3181o;
import p277rc.Q;

/* JADX INFO: compiled from: BuiltInFictitiousFunctionClassFactory.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class a implements Xc.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final n f8819a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final I f8820b;

    public a(n storageManager, I module) {
        l.g(storageManager, "storageManager");
        l.g(module, "module");
        this.f8819a = storageManager;
        this.f8820b = module;
    }

    @Override // Xc.b
    public Collection<InterfaceC1166e> a(p323ud.c packageFqName) {
        l.g(packageFqName, "packageFqName");
        return Q.d();
    }

    @Override // Xc.b
    public InterfaceC1166e b(p323ud.b classId) {
        p323ud.c cVarF;
        g.b bVarC;
        l.g(classId, "classId");
        if (classId.i() || classId.j()) {
            return null;
        }
        String strB = classId.g().b();
        l.f(strB, "asString(...)");
        if (!Zd.l.M(strB, "Function", false, 2, null) || (bVarC = g.f8850c.a().c((cVarF = classId.f()), strB)) == null) {
            return null;
        }
        f fVarA = bVarC.a();
        int iB = bVarC.b();
        List<O> listH = this.f8820b.W(cVarF).H();
        ArrayList arrayList = new ArrayList();
        for (Object obj : listH) {
            if (obj instanceof Sc.c) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : arrayList) {
            if (obj2 instanceof h) {
                arrayList2.add(obj2);
            }
        }
        O o10 = (h) C3181o.i0(arrayList2);
        if (o10 == null) {
            o10 = (Sc.c) C3181o.g0(arrayList);
        }
        return new b(this.f8819a, o10, fVarA, iB);
    }

    @Override // Xc.b
    public boolean c(p323ud.c packageFqName, p323ud.f name) {
        l.g(packageFqName, "packageFqName");
        l.g(name, "name");
        String strD = name.d();
        l.f(strD, "asString(...)");
        return (Zd.l.H(strD, "Function", false, 2, null) || Zd.l.H(strD, "KFunction", false, 2, null) || Zd.l.H(strD, "SuspendFunction", false, 2, null) || Zd.l.H(strD, "KSuspendFunction", false, 2, null)) && g.f8850c.a().c(packageFqName, strD) != null;
    }
}
