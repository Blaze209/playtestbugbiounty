package Id;

import Kd.C0813m;
import Vc.InterfaceC1166e;
import Vc.i0;
import java.util.Iterator;
import java.util.Set;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: renamed from: Id.l, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ClassDeserializer.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class C0760l {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final b f4030c = new b(null);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final Set<p323ud.b> f4031d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final C0762n f4032a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Function1<a, InterfaceC1166e> f4033b;

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: Id.l$a */
    /* JADX INFO: compiled from: ClassDeserializer.kt */
    static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final p323ud.b f4034a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final C0757i f4035b;

        public a(p323ud.b classId, C0757i c0757i) {
            kotlin.jvm.internal.l.g(classId, "classId");
            this.f4034a = classId;
            this.f4035b = c0757i;
        }

        public final C0757i a() {
            return this.f4035b;
        }

        public final p323ud.b b() {
            return this.f4034a;
        }

        public boolean equals(Object obj) {
            return (obj instanceof a) && kotlin.jvm.internal.l.c(this.f4034a, ((a) obj).f4034a);
        }

        public int hashCode() {
            return this.f4034a.hashCode();
        }
    }

    /* JADX INFO: renamed from: Id.l$b */
    /* JADX INFO: compiled from: ClassDeserializer.kt */
    public static final class b {
        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final Set<p323ud.b> a() {
            return C0760l.f4031d;
        }

        private b() {
        }
    }

    static {
        ud.b.a aVar = p323ud.b.f47541d;
        p323ud.c cVarL = Sc.p.a.f8364d.l();
        kotlin.jvm.internal.l.f(cVarL, "toSafe(...)");
        f4031d = p277rc.Q.c(aVar.c(cVarL));
    }

    public C0760l(C0762n components) {
        kotlin.jvm.internal.l.g(components, "components");
        this.f4032a = components;
        this.f4033b = components.u().i(new C0759k(this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final InterfaceC1166e c(C0760l c0760l, a key) {
        kotlin.jvm.internal.l.g(key, "key");
        return c0760l.d(key);
    }

    private final InterfaceC1166e d(a aVar) {
        Object next;
        C0764p c0764pA;
        Vc.O o10;
        p323ud.b bVarB = aVar.b();
        Iterator<Xc.b> it = this.f4032a.l().iterator();
        while (it.hasNext()) {
            InterfaceC1166e interfaceC1166eB = it.next().b(bVarB);
            if (interfaceC1166eB != null) {
                return interfaceC1166eB;
            }
        }
        if (f4031d.contains(bVarB)) {
            return null;
        }
        C0757i c0757iA = aVar.a();
        if (c0757iA == null && (c0757iA = this.f4032a.e().a(bVarB)) == null) {
            return null;
        }
        p278rd.c cVarA = c0757iA.a();
        p248pd.c cVarB = c0757iA.b();
        p278rd.a aVarC = c0757iA.c();
        i0 i0VarD = c0757iA.d();
        p323ud.b bVarE = bVarB.e();
        if (bVarE != null) {
            InterfaceC1166e interfaceC1166eF = f(this, bVarE, null, 2, null);
            C0813m c0813m = interfaceC1166eF instanceof C0813m ? (C0813m) interfaceC1166eF : null;
            if (c0813m == null || !c0813m.k1(bVarB.h())) {
                return null;
            }
            c0764pA = c0813m.d1();
        } else {
            Iterator<T> it2 = Vc.U.c(this.f4032a.s(), bVarB.f()).iterator();
            do {
                if (!it2.hasNext()) {
                    next = null;
                    break;
                }
                next = it2.next();
                o10 = (Vc.O) next;
                if (!(o10 instanceof r)) {
                    break;
                }
            } while (!((r) o10).K0(bVarB.h()));
            Vc.O o11 = (Vc.O) next;
            if (o11 == null) {
                return null;
            }
            C0762n c0762n = this.f4032a;
            p248pd.t tVarJ1 = cVarB.j1();
            kotlin.jvm.internal.l.f(tVarJ1, "getTypeTable(...)");
            p278rd.g gVar = new p278rd.g(tVarJ1);
            rd.h.a aVar2 = p278rd.h.f45859b;
            p248pd.w wVarL1 = cVarB.l1();
            kotlin.jvm.internal.l.f(wVarL1, "getVersionRequirementTable(...)");
            c0764pA = c0762n.a(o11, cVarA, gVar, aVar2.a(wVarL1), aVarC, null);
        }
        return new C0813m(c0764pA, cVarB, cVarA, aVarC, i0VarD);
    }

    public static /* synthetic */ InterfaceC1166e f(C0760l c0760l, p323ud.b bVar, C0757i c0757i, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            c0757i = null;
        }
        return c0760l.e(bVar, c0757i);
    }

    public final InterfaceC1166e e(p323ud.b classId, C0757i c0757i) {
        kotlin.jvm.internal.l.g(classId, "classId");
        return this.f4033b.invoke(new a(classId, c0757i));
    }
}
