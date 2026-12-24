package p097fd;

import Ad.C0655b;
import Ad.g;
import Md.U;
import Od.k;
import Sc.p;
import Vc.u0;
import Wc.q;
import Wc.r;
import androidx.credentials.playservices.controllers.CredentialProviderBaseController;
import java.util.ArrayList;
import java.util.EnumSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.l;
import p188ld.InterfaceC2970b;
import p188ld.m;
import p262qc.t;
import p277rc.C3181o;
import p277rc.I;
import p277rc.Q;
import p323ud.b;

/* JADX INFO: compiled from: JavaAnnotationMapper.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final f f33649a = new f();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Map<String, EnumSet<r>> f33650b = I.l(t.a("PACKAGE", EnumSet.noneOf(r.class)), t.a(CredentialProviderBaseController.TYPE_TAG, EnumSet.of(r.f10391M, r.f10404Z)), t.a("ANNOTATION_TYPE", EnumSet.of(r.f10392N)), t.a("TYPE_PARAMETER", EnumSet.of(r.f10393O)), t.a("FIELD", EnumSet.of(r.f10395Q)), t.a("LOCAL_VARIABLE", EnumSet.of(r.f10396R)), t.a("PARAMETER", EnumSet.of(r.f10397S)), t.a("CONSTRUCTOR", EnumSet.of(r.f10398T)), t.a("METHOD", EnumSet.of(r.f10399U, r.f10400V, r.f10401W)), t.a("TYPE_USE", EnumSet.of(r.f10402X)));

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Map<String, q> f33651c = I.l(t.a("RUNTIME", q.RUNTIME), t.a("CLASS", q.BINARY), t.a("SOURCE", q.SOURCE));

    private f() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final U e(Vc.I module) {
        U type;
        l.g(module, "module");
        u0 u0VarB = a.b(d.f33643a.d(), module.q().o(p.a.f8331H));
        return (u0VarB == null || (type = u0VarB.getType()) == null) ? Od.l.d(k.f6781W0, new String[0]) : type;
    }

    public final g<?> b(InterfaceC2970b interfaceC2970b) {
        m mVar = interfaceC2970b instanceof m ? (m) interfaceC2970b : null;
        if (mVar == null) {
            return null;
        }
        Map<String, q> map = f33651c;
        p323ud.f fVarD = mVar.d();
        q qVar = map.get(fVarD != null ? fVarD.d() : null);
        if (qVar == null) {
            return null;
        }
        b bVarC = b.f47541d.c(p.a.f8337K);
        p323ud.f fVarJ = p323ud.f.j(qVar.name());
        l.f(fVarJ, "identifier(...)");
        return new Ad.k(bVarC, fVarJ);
    }

    public final Set<r> c(String str) {
        EnumSet<r> enumSet = f33650b.get(str);
        return enumSet != null ? enumSet : Q.d();
    }

    public final g<?> d(List<? extends InterfaceC2970b> arguments) {
        l.g(arguments, "arguments");
        ArrayList<m> arrayList = new ArrayList();
        for (Object obj : arguments) {
            if (obj instanceof m) {
                arrayList.add(obj);
            }
        }
        ArrayList<r> arrayList2 = new ArrayList();
        for (m mVar : arrayList) {
            f fVar = f33649a;
            p323ud.f fVarD = mVar.d();
            C3181o.C(arrayList2, fVar.c(fVarD != null ? fVarD.d() : null));
        }
        ArrayList arrayList3 = new ArrayList(C3181o.w(arrayList2, 10));
        for (r rVar : arrayList2) {
            b bVarC = b.f47541d.c(p.a.f8335J);
            p323ud.f fVarJ = p323ud.f.j(rVar.name());
            l.f(fVarJ, "identifier(...)");
            arrayList3.add(new Ad.k(bVarC, fVarJ));
        }
        return new C0655b(arrayList3, e.f33648q);
    }
}
