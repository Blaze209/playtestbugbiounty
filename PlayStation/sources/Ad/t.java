package Ad;

import Md.AbstractC0880f0;
import Md.E0;
import Md.G0;
import Md.Q0;
import Md.U;
import Md.X;
import Md.Y;
import Md.u0;
import Vc.C1185y;
import Vc.I;
import Vc.InterfaceC1166e;
import Vc.InterfaceC1169h;
import Vc.n0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p277rc.C3181o;

/* JADX INFO: compiled from: constantValues.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class t extends g<b> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a f578b = new a(null);

    /* JADX INFO: compiled from: constantValues.kt */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final g<?> a(U argumentType) {
            kotlin.jvm.internal.l.g(argumentType, "argumentType");
            if (Y.a(argumentType)) {
                return null;
            }
            U type = argumentType;
            int i10 = 0;
            while (Sc.j.c0(type)) {
                type = ((E0) C3181o.D0(type.L0())).getType();
                i10++;
            }
            InterfaceC1169h interfaceC1169hT = type.N0().t();
            if (interfaceC1169hT instanceof InterfaceC1166e) {
                p323ud.b bVarN = Cd.e.n(interfaceC1169hT);
                return bVarN == null ? new t(new b.a(argumentType)) : new t(bVarN, i10);
            }
            if (!(interfaceC1169hT instanceof n0)) {
                return null;
            }
            ud.b.a aVar = p323ud.b.f47541d;
            p323ud.c cVarL = Sc.p.a.f8360b.l();
            kotlin.jvm.internal.l.f(cVarL, "toSafe(...)");
            return new t(aVar.c(cVarL), 0);
        }

        private a() {
        }
    }

    /* JADX INFO: compiled from: constantValues.kt */
    public static abstract class b {

        /* JADX INFO: compiled from: constantValues.kt */
        public static final class a extends b {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final U f579a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(U type) {
                super(null);
                kotlin.jvm.internal.l.g(type, "type");
                this.f579a = type;
            }

            public final U a() {
                return this.f579a;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof a) && kotlin.jvm.internal.l.c(this.f579a, ((a) obj).f579a);
            }

            public int hashCode() {
                return this.f579a.hashCode();
            }

            public String toString() {
                return "LocalClass(type=" + this.f579a + ')';
            }
        }

        /* JADX INFO: renamed from: Ad.t$b$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: constantValues.kt */
        public static final class C0007b extends b {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final C0659f f580a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0007b(C0659f value) {
                super(null);
                kotlin.jvm.internal.l.g(value, "value");
                this.f580a = value;
            }

            public final int a() {
                return this.f580a.c();
            }

            public final p323ud.b b() {
                return this.f580a.d();
            }

            public final C0659f c() {
                return this.f580a;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof C0007b) && kotlin.jvm.internal.l.c(this.f580a, ((C0007b) obj).f580a);
            }

            public int hashCode() {
                return this.f580a.hashCode();
            }

            public String toString() {
                return "NormalClass(value=" + this.f580a + ')';
            }
        }

        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private b() {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t(b value) {
        super(value);
        kotlin.jvm.internal.l.g(value, "value");
    }

    @Override // Ad.g
    public U a(I module) {
        kotlin.jvm.internal.l.g(module, "module");
        u0 u0VarJ = u0.f6192u.j();
        InterfaceC1166e interfaceC1166eE = module.q().E();
        kotlin.jvm.internal.l.f(interfaceC1166eE, "getKClass(...)");
        return X.h(u0VarJ, interfaceC1166eE, C3181o.e(new G0(c(module))));
    }

    public final U c(I module) {
        kotlin.jvm.internal.l.g(module, "module");
        b bVarB = b();
        if (bVarB instanceof b.a) {
            return ((b.a) b()).a();
        }
        if (!(bVarB instanceof b.C0007b)) {
            throw new p262qc.l();
        }
        C0659f c0659fC = ((b.C0007b) b()).c();
        p323ud.b bVarA = c0659fC.a();
        int iB = c0659fC.b();
        InterfaceC1166e interfaceC1166eB = C1185y.b(module, bVarA);
        if (interfaceC1166eB == null) {
            return Od.l.d(Od.k.f6736A, bVarA.toString(), String.valueOf(iB));
        }
        AbstractC0880f0 abstractC0880f0T = interfaceC1166eB.t();
        kotlin.jvm.internal.l.f(abstractC0880f0T, "getDefaultType(...)");
        U uD = Rd.d.D(abstractC0880f0T);
        for (int i10 = 0; i10 < iB; i10++) {
            uD = module.q().l(Q0.INVARIANT, uD);
        }
        return uD;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public t(C0659f value) {
        this(new b.C0007b(value));
        kotlin.jvm.internal.l.g(value, "value");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public t(p323ud.b classId, int i10) {
        this(new C0659f(classId, i10));
        kotlin.jvm.internal.l.g(classId, "classId");
    }
}
