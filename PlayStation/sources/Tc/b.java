package Tc;

import Fd.k;
import Ld.n;
import Md.AbstractC0871b;
import Md.AbstractC0880f0;
import Md.G0;
import Md.Q0;
import Md.U;
import Md.X;
import Md.u0;
import Md.y0;
import Sc.p;
import Vc.AbstractC1181u;
import Vc.C1180t;
import Vc.C1185y;
import Vc.EnumC1167f;
import Vc.F;
import Vc.I;
import Vc.InterfaceC1165d;
import Vc.InterfaceC1166e;
import Vc.O;
import Vc.i0;
import Vc.l0;
import Vc.n0;
import Vc.s0;
import Wc.h;
import Yc.AbstractC1233a;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.l;
import p262qc.E;
import p277rc.C3181o;
import p277rc.G;

/* JADX INFO: compiled from: FunctionClassDescriptor.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class b extends AbstractC1233a {

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public static final a f8821G = new a(null);

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    private static final p323ud.b f8822H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    private static final p323ud.b f8823I;

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private final f f8824A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private final int f8825B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private final C0128b f8826C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private final d f8827D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private final List<n0> f8828E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private final c f8829F;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final n f8830y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private final O f8831z;

    /* JADX INFO: compiled from: FunctionClassDescriptor.kt */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    /* JADX INFO: renamed from: Tc.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: FunctionClassDescriptor.kt */
    private final class C0128b extends AbstractC0871b {
        public C0128b() {
            super(b.this.f8830y);
        }

        @Override // Md.AbstractC0908w, Md.y0
        /* JADX INFO: renamed from: K, reason: merged with bridge method [inline-methods] */
        public b t() {
            return b.this;
        }

        @Override // Md.y0
        public List<n0> getParameters() {
            return b.this.f8828E;
        }

        @Override // Md.AbstractC0901q
        protected Collection<U> n() {
            List<p323ud.b> listO;
            f fVarU0 = b.this.U0();
            f.a aVar = f.a.f8846e;
            if (l.c(fVarU0, aVar)) {
                listO = C3181o.e(b.f8822H);
            } else if (l.c(fVarU0, f.b.f8847e)) {
                listO = C3181o.o(b.f8823I, new p323ud.b(p.f8283A, aVar.c(b.this.Q0())));
            } else {
                f.d dVar = f.d.f8849e;
                if (l.c(fVarU0, dVar)) {
                    listO = C3181o.e(b.f8822H);
                } else {
                    if (!l.c(fVarU0, f.c.f8848e)) {
                        Xd.a.b(null, 1, null);
                        throw null;
                    }
                    listO = C3181o.o(b.f8823I, new p323ud.b(p.f8309s, dVar.c(b.this.Q0())));
                }
            }
            I iB = b.this.f8831z.b();
            ArrayList arrayList = new ArrayList(C3181o.w(listO, 10));
            for (p323ud.b bVar : listO) {
                InterfaceC1166e interfaceC1166eB = C1185y.b(iB, bVar);
                if (interfaceC1166eB == null) {
                    throw new IllegalStateException(("Built-in class " + bVar + " not found").toString());
                }
                List listL0 = C3181o.L0(getParameters(), interfaceC1166eB.l().getParameters().size());
                ArrayList arrayList2 = new ArrayList(C3181o.w(listL0, 10));
                Iterator it = listL0.iterator();
                while (it.hasNext()) {
                    arrayList2.add(new G0(((n0) it.next()).t()));
                }
                arrayList.add(X.h(u0.f6192u.j(), interfaceC1166eB, arrayList2));
            }
            return C3181o.P0(arrayList);
        }

        public String toString() {
            return t().toString();
        }

        @Override // Md.y0
        public boolean u() {
            return true;
        }

        @Override // Md.AbstractC0901q
        protected l0 w() {
            return l0.a.f10127a;
        }
    }

    static {
        p323ud.c cVar = p.f8283A;
        p323ud.f fVarJ = p323ud.f.j("Function");
        l.f(fVarJ, "identifier(...)");
        f8822H = new p323ud.b(cVar, fVarJ);
        p323ud.c cVar2 = p.f8314x;
        p323ud.f fVarJ2 = p323ud.f.j("KFunction");
        l.f(fVarJ2, "identifier(...)");
        f8823I = new p323ud.b(cVar2, fVarJ2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(n storageManager, O containingDeclaration, f functionTypeKind, int i10) {
        super(storageManager, functionTypeKind.c(i10));
        l.g(storageManager, "storageManager");
        l.g(containingDeclaration, "containingDeclaration");
        l.g(functionTypeKind, "functionTypeKind");
        this.f8830y = storageManager;
        this.f8831z = containingDeclaration;
        this.f8824A = functionTypeKind;
        this.f8825B = i10;
        this.f8826C = new C0128b();
        this.f8827D = new d(storageManager, this);
        ArrayList arrayList = new ArrayList();
        Lc.f fVar = new Lc.f(1, i10);
        ArrayList arrayList2 = new ArrayList(C3181o.w(fVar, 10));
        Iterator<Integer> it = fVar.iterator();
        while (it.hasNext()) {
            int iC = ((G) it).c();
            Q0 q10 = Q0.IN_VARIANCE;
            StringBuilder sb2 = new StringBuilder();
            sb2.append('P');
            sb2.append(iC);
            K0(arrayList, this, q10, sb2.toString());
            arrayList2.add(E.f45250a);
        }
        K0(arrayList, this, Q0.OUT_VARIANCE, "R");
        this.f8828E = C3181o.P0(arrayList);
        this.f8829F = c.f8834q.a(this.f8824A);
    }

    private static final void K0(ArrayList<n0> arrayList, b bVar, Q0 q10, String str) {
        arrayList.add(Yc.U.R0(bVar, h.f10353d.b(), false, q10, p323ud.f.j(str), arrayList.size(), bVar.f8830y));
    }

    @Override // Vc.InterfaceC1166e
    public boolean C() {
        return false;
    }

    @Override // Vc.E
    public boolean E0() {
        return false;
    }

    @Override // Vc.InterfaceC1166e
    public boolean I0() {
        return false;
    }

    @Override // Vc.E
    public boolean J() {
        return false;
    }

    @Override // Vc.InterfaceC1170i
    public boolean K() {
        return false;
    }

    @Override // Vc.InterfaceC1166e
    public /* bridge */ /* synthetic */ InterfaceC1165d N() {
        return (InterfaceC1165d) Y0();
    }

    @Override // Vc.InterfaceC1166e
    public /* bridge */ /* synthetic */ InterfaceC1166e Q() {
        return (InterfaceC1166e) R0();
    }

    public final int Q0() {
        return this.f8825B;
    }

    public Void R0() {
        return null;
    }

    @Override // Vc.InterfaceC1166e
    /* JADX INFO: renamed from: S0, reason: merged with bridge method [inline-methods] */
    public List<InterfaceC1165d> n() {
        return C3181o.l();
    }

    @Override // Vc.InterfaceC1166e, Vc.InterfaceC1175n, Vc.InterfaceC1174m
    /* JADX INFO: renamed from: T0, reason: merged with bridge method [inline-methods] */
    public O b() {
        return this.f8831z;
    }

    public final f U0() {
        return this.f8824A;
    }

    @Override // Vc.InterfaceC1166e
    /* JADX INFO: renamed from: V0, reason: merged with bridge method [inline-methods] */
    public List<InterfaceC1166e> I() {
        return C3181o.l();
    }

    @Override // Vc.InterfaceC1166e
    /* JADX INFO: renamed from: W0, reason: merged with bridge method [inline-methods] */
    public k.b O() {
        return k.b.f2600b;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // Yc.z
    /* JADX INFO: renamed from: X0, reason: merged with bridge method [inline-methods] */
    public d Y(Nd.g kotlinTypeRefiner) {
        l.g(kotlinTypeRefiner, "kotlinTypeRefiner");
        return this.f8827D;
    }

    public Void Y0() {
        return null;
    }

    @Override // Wc.a
    public h getAnnotations() {
        return h.f10353d.b();
    }

    @Override // Vc.InterfaceC1166e, Vc.E, Vc.InterfaceC1178q
    public AbstractC1181u getVisibility() {
        AbstractC1181u PUBLIC = C1180t.f10136e;
        l.f(PUBLIC, "PUBLIC");
        return PUBLIC;
    }

    @Override // Vc.InterfaceC1166e
    public EnumC1167f i() {
        return EnumC1167f.INTERFACE;
    }

    @Override // Vc.E
    public boolean isExternal() {
        return false;
    }

    @Override // Vc.InterfaceC1166e
    public boolean isInline() {
        return false;
    }

    @Override // Vc.InterfaceC1177p
    public i0 j() {
        i0 NO_SOURCE = i0.f10124a;
        l.f(NO_SOURCE, "NO_SOURCE");
        return NO_SOURCE;
    }

    @Override // Vc.InterfaceC1169h
    public y0 l() {
        return this.f8826C;
    }

    @Override // Vc.InterfaceC1166e, Vc.E
    public F m() {
        return F.ABSTRACT;
    }

    @Override // Vc.InterfaceC1166e
    public boolean o() {
        return false;
    }

    public String toString() {
        String strD = getName().d();
        l.f(strD, "asString(...)");
        return strD;
    }

    @Override // Vc.InterfaceC1166e, Vc.InterfaceC1170i
    public List<n0> v() {
        return this.f8828E;
    }

    @Override // Vc.InterfaceC1166e
    public boolean x() {
        return false;
    }

    @Override // Vc.InterfaceC1166e
    public s0<AbstractC0880f0> z0() {
        return null;
    }
}
