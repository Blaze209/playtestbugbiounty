package Kd;

import Id.C0762n;
import Id.C0764p;
import Id.InterfaceC0770w;
import Id.X;
import Id.Z;
import Md.AbstractC0871b;
import Md.AbstractC0880f0;
import Md.U;
import Md.y0;
import Vc.AbstractC1181u;
import Vc.C1182v;
import Vc.EnumC1167f;
import Vc.InterfaceC1163b;
import Vc.InterfaceC1165d;
import Vc.InterfaceC1166e;
import Vc.InterfaceC1169h;
import Vc.InterfaceC1174m;
import Vc.a0;
import Vc.d0;
import Vc.g0;
import Vc.h0;
import Vc.i0;
import Vc.l0;
import Vc.n0;
import Vc.r0;
import Vc.s0;
import Vc.u0;
import Yc.AbstractC1233a;
import Yc.AbstractC1250s;
import Yc.C1241i;
import Yc.C1249q;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.C2925i;
import p277rc.C3181o;

/* JADX INFO: renamed from: Kd.m, reason: case insensitive filesystem */
/* JADX INFO: compiled from: DeserializedClassDescriptor.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class C0813m extends AbstractC1233a implements InterfaceC1174m {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private final i0 f5141A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private final p323ud.b f5142B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private final Vc.F f5143C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private final AbstractC1181u f5144D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private final EnumC1167f f5145E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private final C0764p f5146F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private final boolean f5147G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    private final Fd.l f5148H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    private final b f5149I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private final g0<a> f5150J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    private final c f5151K;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    private final InterfaceC1174m f5152L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    private final Ld.j<InterfaceC1165d> f5153M;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    private final Ld.i<Collection<InterfaceC1165d>> f5154N;

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    private final Ld.j<InterfaceC1166e> f5155O;

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    private final Ld.i<Collection<InterfaceC1166e>> f5156P;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    private final Ld.j<s0<AbstractC0880f0>> f5157Q;

    /* JADX INFO: renamed from: R, reason: collision with root package name */
    private final Id.N.a f5158R;

    /* JADX INFO: renamed from: S, reason: collision with root package name */
    private final Wc.h f5159S;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final p248pd.c f5160y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private final p278rd.a f5161z;

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: Kd.m$b */
    /* JADX INFO: compiled from: DeserializedClassDescriptor.kt */
    final class b extends AbstractC0871b {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final Ld.i<List<n0>> f5167d;

        public b() {
            super(C0813m.this.d1().h());
            this.f5167d = C0813m.this.d1().h().f(new C0814n(C0813m.this));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final List M(C0813m c0813m) {
            return r0.g(c0813m);
        }

        @Override // Md.AbstractC0908w, Md.y0
        /* JADX INFO: renamed from: L, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public C0813m t() {
            return C0813m.this;
        }

        @Override // Md.y0
        public List<n0> getParameters() {
            return this.f5167d.invoke();
        }

        @Override // Md.AbstractC0901q
        protected Collection<U> n() {
            String strD;
            p323ud.c cVarA;
            List<p248pd.q> listO = p278rd.f.o(C0813m.this.e1(), C0813m.this.d1().j());
            C0813m c0813m = C0813m.this;
            ArrayList arrayList = new ArrayList(C3181o.w(listO, 10));
            Iterator<T> it = listO.iterator();
            while (it.hasNext()) {
                arrayList.add(c0813m.d1().i().u((p248pd.q) it.next()));
            }
            List listZ0 = C3181o.z0(arrayList, C0813m.this.d1().c().c().e(C0813m.this));
            ArrayList<Vc.N.b> arrayList2 = new ArrayList();
            Iterator it2 = listZ0.iterator();
            while (it2.hasNext()) {
                InterfaceC1169h interfaceC1169hT = ((U) it2.next()).N0().t();
                Vc.N.b bVar = interfaceC1169hT instanceof Vc.N.b ? (Vc.N.b) interfaceC1169hT : null;
                if (bVar != null) {
                    arrayList2.add(bVar);
                }
            }
            if (!arrayList2.isEmpty()) {
                InterfaceC0770w interfaceC0770wJ = C0813m.this.d1().c().j();
                C0813m c0813m2 = C0813m.this;
                ArrayList arrayList3 = new ArrayList(C3181o.w(arrayList2, 10));
                for (Vc.N.b bVar2 : arrayList2) {
                    p323ud.b bVarN = Cd.e.n(bVar2);
                    if (bVarN == null || (cVarA = bVarN.a()) == null || (strD = cVarA.b()) == null) {
                        strD = bVar2.getName().d();
                        kotlin.jvm.internal.l.f(strD, "asString(...)");
                    }
                    arrayList3.add(strD);
                }
                interfaceC0770wJ.a(c0813m2, arrayList3);
            }
            return C3181o.P0(listZ0);
        }

        public String toString() {
            String string = C0813m.this.getName().toString();
            kotlin.jvm.internal.l.f(string, "toString(...)");
            return string;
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

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: Kd.m$c */
    /* JADX INFO: compiled from: DeserializedClassDescriptor.kt */
    final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Map<p323ud.f, p248pd.g> f5169a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Ld.h<p323ud.f, InterfaceC1166e> f5170b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final Ld.i<Set<p323ud.f>> f5171c;

        public c() {
            List<p248pd.g> listE0 = C0813m.this.e1().E0();
            kotlin.jvm.internal.l.f(listE0, "getEnumEntryList(...)");
            LinkedHashMap linkedHashMap = new LinkedHashMap(Lc.g.d(p277rc.I.d(C3181o.w(listE0, 10)), 16));
            for (Object obj : listE0) {
                linkedHashMap.put(Id.L.b(C0813m.this.d1().g(), ((p248pd.g) obj).H()), obj);
            }
            this.f5169a = linkedHashMap;
            this.f5170b = C0813m.this.d1().h().i(new C0815o(this, C0813m.this));
            this.f5171c = C0813m.this.d1().h().f(new C0816p(this));
        }

        private final Set<p323ud.f> e() {
            HashSet hashSet = new HashSet();
            Iterator<U> it = C0813m.this.l().r().iterator();
            while (it.hasNext()) {
                for (InterfaceC1174m interfaceC1174m : Fd.n.a.a(it.next().r(), null, null, 3, null)) {
                    if ((interfaceC1174m instanceof h0) || (interfaceC1174m instanceof a0)) {
                        hashSet.add(((InterfaceC1163b) interfaceC1174m).getName());
                    }
                }
            }
            List<p248pd.i> listJ0 = C0813m.this.e1().J0();
            kotlin.jvm.internal.l.f(listJ0, "getFunctionList(...)");
            C0813m c0813m = C0813m.this;
            Iterator<T> it2 = listJ0.iterator();
            while (it2.hasNext()) {
                hashSet.add(Id.L.b(c0813m.d1().g(), ((p248pd.i) it2.next()).f0()));
            }
            List<p248pd.n> listX0 = C0813m.this.e1().X0();
            kotlin.jvm.internal.l.f(listX0, "getPropertyList(...)");
            C0813m c0813m2 = C0813m.this;
            Iterator<T> it3 = listX0.iterator();
            while (it3.hasNext()) {
                hashSet.add(Id.L.b(c0813m2.d1().g(), ((p248pd.n) it3.next()).e0()));
            }
            return p277rc.Q.k(hashSet, hashSet);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final InterfaceC1166e f(c cVar, C0813m c0813m, p323ud.f name) {
            kotlin.jvm.internal.l.g(name, "name");
            p248pd.g gVar = cVar.f5169a.get(name);
            if (gVar != null) {
                return C1249q.L0(c0813m.d1().h(), c0813m, name, cVar.f5171c, new C0801a(c0813m.d1().h(), new C0817q(c0813m, gVar)), i0.f10124a);
            }
            return null;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final List g(C0813m c0813m, p248pd.g gVar) {
            return C3181o.P0(c0813m.d1().c().d().l(c0813m.i1(), gVar));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Set h(c cVar) {
            return cVar.e();
        }

        public final Collection<InterfaceC1166e> d() {
            Set<p323ud.f> setKeySet = this.f5169a.keySet();
            ArrayList arrayList = new ArrayList();
            Iterator<T> it = setKeySet.iterator();
            while (it.hasNext()) {
                InterfaceC1166e interfaceC1166eI = i((p323ud.f) it.next());
                if (interfaceC1166eI != null) {
                    arrayList.add(interfaceC1166eI);
                }
            }
            return arrayList;
        }

        public final InterfaceC1166e i(p323ud.f name) {
            kotlin.jvm.internal.l.g(name, "name");
            return this.f5170b.invoke(name);
        }
    }

    /* JADX INFO: renamed from: Kd.m$d */
    /* JADX INFO: compiled from: DeserializedClassDescriptor.kt */
    /* synthetic */ class d extends C2925i implements Function1<p248pd.q, AbstractC0880f0> {
        d(Object obj) {
            super(1, obj);
        }

        @Override // kotlin.jvm.internal.AbstractC2919c, Mc.c
        public final String getName() {
            return "simpleType";
        }

        @Override // kotlin.jvm.internal.AbstractC2919c
        public final Mc.f getOwner() {
            return kotlin.jvm.internal.D.b(kotlin.jvm.internal.l.a.class);
        }

        @Override // kotlin.jvm.internal.AbstractC2919c
        public final String getSignature() {
            return "computeValueClassRepresentation$simpleType(Lorg/jetbrains/kotlin/serialization/deserialization/TypeDeserializer;Lorg/jetbrains/kotlin/metadata/ProtoBuf$Type;)Lorg/jetbrains/kotlin/types/SimpleType;";
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public final AbstractC0880f0 invoke(p248pd.q p10) {
            kotlin.jvm.internal.l.g(p10, "p0");
            return X.q((X) this.receiver, p10, false, 2, null);
        }
    }

    /* JADX INFO: renamed from: Kd.m$e */
    /* JADX INFO: compiled from: DeserializedClassDescriptor.kt */
    /* synthetic */ class e extends C2925i implements Function1<p323ud.f, AbstractC0880f0> {
        e(Object obj) {
            super(1, obj);
        }

        @Override // kotlin.jvm.internal.AbstractC2919c, Mc.c
        public final String getName() {
            return "getValueClassPropertyType";
        }

        @Override // kotlin.jvm.internal.AbstractC2919c
        public final Mc.f getOwner() {
            return kotlin.jvm.internal.D.b(C0813m.class);
        }

        @Override // kotlin.jvm.internal.AbstractC2919c
        public final String getSignature() {
            return "getValueClassPropertyType(Lorg/jetbrains/kotlin/name/Name;)Lorg/jetbrains/kotlin/types/SimpleType;";
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public final AbstractC0880f0 invoke(p323ud.f p10) {
            kotlin.jvm.internal.l.g(p10, "p0");
            return ((C0813m) this.receiver).j1(p10);
        }
    }

    /* JADX INFO: renamed from: Kd.m$f */
    /* JADX INFO: compiled from: DeserializedClassDescriptor.kt */
    /* synthetic */ class f extends C2925i implements Function1<Nd.g, a> {
        f(Object obj) {
            super(1, obj);
        }

        @Override // kotlin.jvm.internal.AbstractC2919c, Mc.c
        public final String getName() {
            return "<init>";
        }

        @Override // kotlin.jvm.internal.AbstractC2919c
        public final Mc.f getOwner() {
            return kotlin.jvm.internal.D.b(a.class);
        }

        @Override // kotlin.jvm.internal.AbstractC2919c
        public final String getSignature() {
            return "<init>(Lorg/jetbrains/kotlin/serialization/deserialization/descriptors/DeserializedClassDescriptor;Lorg/jetbrains/kotlin/types/checker/KotlinTypeRefiner;)V";
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public final a invoke(Nd.g p10) {
            kotlin.jvm.internal.l.g(p10, "p0");
            return new a((C0813m) this.receiver, p10);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0813m(C0764p outerContext, p248pd.c classProto, p278rd.c nameResolver, p278rd.a metadataVersion, i0 sourceElement) {
        Fd.l qVar;
        super(outerContext.h(), Id.L.a(nameResolver, classProto.G0()).h());
        kotlin.jvm.internal.l.g(outerContext, "outerContext");
        kotlin.jvm.internal.l.g(classProto, "classProto");
        kotlin.jvm.internal.l.g(nameResolver, "nameResolver");
        kotlin.jvm.internal.l.g(metadataVersion, "metadataVersion");
        kotlin.jvm.internal.l.g(sourceElement, "sourceElement");
        this.f5160y = classProto;
        this.f5161z = metadataVersion;
        this.f5141A = sourceElement;
        this.f5142B = Id.L.a(nameResolver, classProto.G0());
        Id.O o10 = Id.O.f3979a;
        this.f5143C = o10.b(p278rd.b.f45830e.d(classProto.F0()));
        this.f5144D = Id.P.a(o10, p278rd.b.f45829d.d(classProto.F0()));
        EnumC1167f enumC1167fA = o10.a(p278rd.b.f45831f.d(classProto.F0()));
        this.f5145E = enumC1167fA;
        List<p248pd.s> listI1 = classProto.i1();
        kotlin.jvm.internal.l.f(listI1, "getTypeParameterList(...)");
        p248pd.t tVarJ1 = classProto.j1();
        kotlin.jvm.internal.l.f(tVarJ1, "getTypeTable(...)");
        p278rd.g gVar = new p278rd.g(tVarJ1);
        rd.h.a aVar = p278rd.h.f45859b;
        p248pd.w wVarL1 = classProto.l1();
        kotlin.jvm.internal.l.f(wVarL1, "getVersionRequirementTable(...)");
        C0764p c0764pA = outerContext.a(this, listI1, nameResolver, gVar, aVar.a(wVarL1), metadataVersion);
        this.f5146F = c0764pA;
        Boolean boolD = p278rd.b.f45838m.d(classProto.F0());
        kotlin.jvm.internal.l.f(boolD, "get(...)");
        boolean zBooleanValue = boolD.booleanValue();
        this.f5147G = zBooleanValue;
        EnumC1167f enumC1167f = EnumC1167f.ENUM_CLASS;
        if (enumC1167fA == enumC1167f) {
            qVar = new Fd.q(c0764pA.h(), this, zBooleanValue || kotlin.jvm.internal.l.c(c0764pA.c().i().a(), Boolean.TRUE));
        } else {
            qVar = Fd.k.b.f2600b;
        }
        this.f5148H = qVar;
        this.f5149I = new b();
        this.f5150J = g0.f10118e.a(this, c0764pA.h(), c0764pA.c().n().c(), new f(this));
        this.f5151K = enumC1167fA == enumC1167f ? new c() : null;
        InterfaceC1174m interfaceC1174mE = outerContext.e();
        this.f5152L = interfaceC1174mE;
        this.f5153M = c0764pA.h().d(new C0804d(this));
        this.f5154N = c0764pA.h().f(new C0805e(this));
        this.f5155O = c0764pA.h().d(new C0806f(this));
        this.f5156P = c0764pA.h().f(new C0807g(this));
        this.f5157Q = c0764pA.h().d(new C0808h(this));
        p278rd.c cVarG = c0764pA.g();
        p278rd.g gVarJ = c0764pA.j();
        C0813m c0813m = interfaceC1174mE instanceof C0813m ? (C0813m) interfaceC1174mE : null;
        this.f5158R = new Id.N.a(classProto, cVarG, gVarJ, sourceElement, c0813m != null ? c0813m.f5158R : null);
        this.f5159S = !p278rd.b.f45828c.d(classProto.F0()).booleanValue() ? Wc.h.f10353d.b() : new T(c0764pA.h(), new C0809i(this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List U0(C0813m c0813m) {
        return C3181o.P0(c0813m.f5146F.c().d().k(c0813m.f5158R));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final InterfaceC1166e V0(C0813m c0813m) {
        return c0813m.W0();
    }

    private final InterfaceC1166e W0() {
        if (!this.f5160y.m1()) {
            return null;
        }
        InterfaceC1169h interfaceC1169hG = f1().g(Id.L.b(this.f5146F.g(), this.f5160y.s0()), p065dd.d.FROM_DESERIALIZATION);
        if (interfaceC1169hG instanceof InterfaceC1166e) {
            return (InterfaceC1166e) interfaceC1169hG;
        }
        return null;
    }

    private final Collection<InterfaceC1165d> X0() {
        return C3181o.z0(C3181o.z0(Z0(), C3181o.p(N())), this.f5146F.c().c().b(this));
    }

    private final InterfaceC1165d Y0() {
        Object next;
        if (this.f5145E.d()) {
            C1241i c1241iL = p383yd.h.l(this, i0.f10124a);
            c1241iL.g1(t());
            return c1241iL;
        }
        List<p248pd.d> listV0 = this.f5160y.v0();
        kotlin.jvm.internal.l.f(listV0, "getConstructorList(...)");
        Iterator<T> it = listV0.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (p278rd.b.f45839n.d(((p248pd.d) next).L()).booleanValue());
        p248pd.d dVar = (p248pd.d) next;
        if (dVar != null) {
            return this.f5146F.f().r(dVar, true);
        }
        return null;
    }

    private final List<InterfaceC1165d> Z0() {
        List<p248pd.d> listV0 = this.f5160y.v0();
        kotlin.jvm.internal.l.f(listV0, "getConstructorList(...)");
        ArrayList<p248pd.d> arrayList = new ArrayList();
        for (Object obj : listV0) {
            Boolean boolD = p278rd.b.f45839n.d(((p248pd.d) obj).L());
            kotlin.jvm.internal.l.f(boolD, "get(...)");
            if (boolD.booleanValue()) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(C3181o.w(arrayList, 10));
        for (p248pd.d dVar : arrayList) {
            Id.K kF = this.f5146F.f();
            kotlin.jvm.internal.l.d(dVar);
            arrayList2.add(kF.r(dVar, false));
        }
        return arrayList2;
    }

    private final Collection<InterfaceC1166e> a1() {
        if (this.f5143C != Vc.F.SEALED) {
            return C3181o.l();
        }
        List<Integer> listY0 = this.f5160y.Y0();
        kotlin.jvm.internal.l.d(listY0);
        if (listY0.isEmpty()) {
            return p383yd.a.f50066a.a(this, false);
        }
        ArrayList arrayList = new ArrayList();
        for (Integer num : listY0) {
            C0762n c0762nC = this.f5146F.c();
            p278rd.c cVarG = this.f5146F.g();
            kotlin.jvm.internal.l.d(num);
            InterfaceC1166e interfaceC1166eB = c0762nC.b(Id.L.a(cVarG, num.intValue()));
            if (interfaceC1166eB != null) {
                arrayList.add(interfaceC1166eB);
            }
        }
        return arrayList;
    }

    private final s0<AbstractC0880f0> b1() {
        if (!isInline() && !o()) {
            return null;
        }
        s0<AbstractC0880f0> s0VarA = Z.a(this.f5160y, this.f5146F.g(), this.f5146F.j(), new d(this.f5146F.i()), new e(this));
        if (s0VarA != null) {
            return s0VarA;
        }
        if (this.f5161z.c(1, 5, 1)) {
            return null;
        }
        InterfaceC1165d interfaceC1165dN = N();
        if (interfaceC1165dN == null) {
            throw new IllegalStateException(("Inline class has no primary constructor: " + this).toString());
        }
        List<u0> listH = interfaceC1165dN.h();
        kotlin.jvm.internal.l.f(listH, "getValueParameters(...)");
        p323ud.f name = ((u0) C3181o.g0(listH)).getName();
        kotlin.jvm.internal.l.f(name, "getName(...)");
        AbstractC0880f0 abstractC0880f0J1 = j1(name);
        if (abstractC0880f0J1 != null) {
            return new Vc.A(name, abstractC0880f0J1);
        }
        throw new IllegalStateException(("Value class has no underlying property: " + this).toString());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Collection c1(C0813m c0813m) {
        return c0813m.X0();
    }

    private final a f1() {
        return (a) this.f5150J.c(this.f5146F.c().n().c());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final AbstractC0880f0 j1(p323ud.f fVar) {
        Iterator<T> it = f1().c(fVar, p065dd.d.FROM_DESERIALIZATION).iterator();
        boolean z10 = false;
        Object obj = null;
        while (true) {
            if (!it.hasNext()) {
                if (!z10) {
                    break;
                }
                break;
            }
            Object next = it.next();
            if (((a0) next).j0() == null) {
                if (!z10) {
                    z10 = true;
                    obj = next;
                }
            }
            obj = null;
            break;
        }
        a0 a0Var = (a0) obj;
        return (AbstractC0880f0) (a0Var != null ? a0Var.getType() : null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final InterfaceC1165d l1(C0813m c0813m) {
        return c0813m.Y0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Collection m1(C0813m c0813m) {
        return c0813m.a1();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final s0 n1(C0813m c0813m) {
        return c0813m.b1();
    }

    @Override // Vc.InterfaceC1166e
    public boolean C() {
        Boolean boolD = p278rd.b.f45837l.d(this.f5160y.F0());
        kotlin.jvm.internal.l.f(boolD, "get(...)");
        return boolD.booleanValue();
    }

    @Override // Vc.E
    public boolean E0() {
        return false;
    }

    @Override // Yc.AbstractC1233a, Vc.InterfaceC1166e
    public List<d0> G0() {
        List<p248pd.q> listB = p278rd.f.b(this.f5160y, this.f5146F.j());
        ArrayList arrayList = new ArrayList(C3181o.w(listB, 10));
        Iterator<T> it = listB.iterator();
        while (it.hasNext()) {
            arrayList.add(new Yc.N(J0(), new Gd.b(this, this.f5146F.i().u((p248pd.q) it.next()), null, null), Wc.h.f10353d.b()));
        }
        return arrayList;
    }

    @Override // Vc.InterfaceC1166e
    public Collection<InterfaceC1166e> I() {
        return this.f5156P.invoke();
    }

    @Override // Vc.InterfaceC1166e
    public boolean I0() {
        Boolean boolD = p278rd.b.f45833h.d(this.f5160y.F0());
        kotlin.jvm.internal.l.f(boolD, "get(...)");
        return boolD.booleanValue();
    }

    @Override // Vc.E
    public boolean J() {
        Boolean boolD = p278rd.b.f45835j.d(this.f5160y.F0());
        kotlin.jvm.internal.l.f(boolD, "get(...)");
        return boolD.booleanValue();
    }

    @Override // Vc.InterfaceC1170i
    public boolean K() {
        Boolean boolD = p278rd.b.f45832g.d(this.f5160y.F0());
        kotlin.jvm.internal.l.f(boolD, "get(...)");
        return boolD.booleanValue();
    }

    @Override // Vc.InterfaceC1166e
    public InterfaceC1165d N() {
        return this.f5153M.invoke();
    }

    @Override // Vc.InterfaceC1166e
    public InterfaceC1166e Q() {
        return this.f5155O.invoke();
    }

    @Override // Yc.z
    protected Fd.k Y(Nd.g kotlinTypeRefiner) {
        kotlin.jvm.internal.l.g(kotlinTypeRefiner, "kotlinTypeRefiner");
        return this.f5150J.c(kotlinTypeRefiner);
    }

    @Override // Vc.InterfaceC1166e, Vc.InterfaceC1175n, Vc.InterfaceC1174m
    public InterfaceC1174m b() {
        return this.f5152L;
    }

    public final C0764p d1() {
        return this.f5146F;
    }

    public final p248pd.c e1() {
        return this.f5160y;
    }

    public final p278rd.a g1() {
        return this.f5161z;
    }

    @Override // Wc.a
    public Wc.h getAnnotations() {
        return this.f5159S;
    }

    @Override // Vc.InterfaceC1166e, Vc.E, Vc.InterfaceC1178q
    public AbstractC1181u getVisibility() {
        return this.f5144D;
    }

    @Override // Vc.InterfaceC1166e
    /* JADX INFO: renamed from: h1, reason: merged with bridge method [inline-methods] */
    public Fd.l O() {
        return this.f5148H;
    }

    @Override // Vc.InterfaceC1166e
    public EnumC1167f i() {
        return this.f5145E;
    }

    public final Id.N.a i1() {
        return this.f5158R;
    }

    @Override // Vc.E
    public boolean isExternal() {
        Boolean boolD = p278rd.b.f45834i.d(this.f5160y.F0());
        kotlin.jvm.internal.l.f(boolD, "get(...)");
        return boolD.booleanValue();
    }

    @Override // Vc.InterfaceC1166e
    public boolean isInline() {
        return p278rd.b.f45836k.d(this.f5160y.F0()).booleanValue() && this.f5161z.e(1, 4, 1);
    }

    @Override // Vc.InterfaceC1177p
    public i0 j() {
        return this.f5141A;
    }

    public final boolean k1(p323ud.f name) {
        kotlin.jvm.internal.l.g(name, "name");
        return f1().t().contains(name);
    }

    @Override // Vc.InterfaceC1169h
    public y0 l() {
        return this.f5149I;
    }

    @Override // Vc.InterfaceC1166e, Vc.E
    public Vc.F m() {
        return this.f5143C;
    }

    @Override // Vc.InterfaceC1166e
    public Collection<InterfaceC1165d> n() {
        return this.f5154N.invoke();
    }

    @Override // Vc.InterfaceC1166e
    public boolean o() {
        return p278rd.b.f45836k.d(this.f5160y.F0()).booleanValue() && this.f5161z.c(1, 4, 2);
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("deserialized ");
        sb2.append(J() ? "expect " : "");
        sb2.append("class ");
        sb2.append(getName());
        return sb2.toString();
    }

    @Override // Vc.InterfaceC1166e, Vc.InterfaceC1170i
    public List<n0> v() {
        return this.f5146F.i().m();
    }

    @Override // Vc.InterfaceC1166e
    public boolean x() {
        return p278rd.b.f45831f.d(this.f5160y.F0()) == p248pd.c.EnumC0491c.COMPANION_OBJECT;
    }

    @Override // Vc.InterfaceC1166e
    public s0<AbstractC0880f0> z0() {
        return this.f5157Q.invoke();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: Kd.m$a */
    /* JADX INFO: compiled from: DeserializedClassDescriptor.kt */
    final class a extends w {

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final Nd.g f5162g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private final Ld.i<Collection<InterfaceC1174m>> f5163h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private final Ld.i<Collection<U>> f5164i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        final /* synthetic */ C0813m f5165j;

        /* JADX INFO: renamed from: Kd.m$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: DeserializedClassDescriptor.kt */
        public static final class C0069a extends p383yd.m {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ List<D> f5166a;

            C0069a(List<D> list) {
                this.f5166a = list;
            }

            /* JADX WARN: Type inference incomplete: some casts might be missing */
            @Override // p383yd.n
            public void a(InterfaceC1163b fakeOverride) {
                kotlin.jvm.internal.l.g(fakeOverride, "fakeOverride");
                p383yd.o.K(fakeOverride, null);
                this.f5166a.add((D) fakeOverride);
            }

            @Override // p383yd.m
            protected void e(InterfaceC1163b fromSuper, InterfaceC1163b fromCurrent) {
                kotlin.jvm.internal.l.g(fromSuper, "fromSuper");
                kotlin.jvm.internal.l.g(fromCurrent, "fromCurrent");
                if (fromCurrent instanceof AbstractC1250s) {
                    ((AbstractC1250s) fromCurrent).U0(C1182v.f10149a, fromSuper);
                }
            }
        }

        public a(C0813m c0813m, Nd.g kotlinTypeRefiner) {
            kotlin.jvm.internal.l.g(kotlinTypeRefiner, "kotlinTypeRefiner");
            this.f5165j = c0813m;
            C0764p c0764pD1 = c0813m.d1();
            List<p248pd.i> listJ0 = c0813m.e1().J0();
            kotlin.jvm.internal.l.f(listJ0, "getFunctionList(...)");
            List<p248pd.n> listX0 = c0813m.e1().X0();
            kotlin.jvm.internal.l.f(listX0, "getPropertyList(...)");
            List<p248pd.r> listF1 = c0813m.e1().f1();
            kotlin.jvm.internal.l.f(listF1, "getTypeAliasList(...)");
            List<Integer> listU0 = c0813m.e1().U0();
            kotlin.jvm.internal.l.f(listU0, "getNestedClassNameList(...)");
            p278rd.c cVarG = c0813m.d1().g();
            ArrayList arrayList = new ArrayList(C3181o.w(listU0, 10));
            Iterator<T> it = listU0.iterator();
            while (it.hasNext()) {
                arrayList.add(Id.L.b(cVarG, ((Number) it.next()).intValue()));
            }
            super(c0764pD1, listJ0, listX0, listF1, new C0810j(arrayList));
            this.f5162g = kotlinTypeRefiner;
            this.f5163h = s().h().f(new C0811k(this));
            this.f5164i = s().h().f(new C0812l(this));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Collection F(a aVar) {
            return aVar.m(Fd.d.f2571o, Fd.k.f2597a.c(), p065dd.d.WHEN_GET_ALL_DESCRIPTORS);
        }

        private final <D extends InterfaceC1163b> void G(p323ud.f fVar, Collection<? extends D> collection, List<D> list) {
            s().c().n().a().v(fVar, collection, new ArrayList(list), H(), new C0069a(list));
        }

        private final C0813m H() {
            return this.f5165j;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Collection J(a aVar) {
            return aVar.f5162g.g(aVar.H());
        }

        @Override // Kd.w
        protected boolean A(h0 function) {
            kotlin.jvm.internal.l.g(function, "function");
            return s().c().t().c(this.f5165j, function);
        }

        public void I(p323ud.f name, p065dd.b location) {
            kotlin.jvm.internal.l.g(name, "name");
            kotlin.jvm.internal.l.g(location, "location");
            p049cd.a.a(s().c().p(), location, H(), name);
        }

        @Override // Kd.w, Fd.l, Fd.k
        public Collection<h0> a(p323ud.f name, p065dd.b location) {
            kotlin.jvm.internal.l.g(name, "name");
            kotlin.jvm.internal.l.g(location, "location");
            I(name, location);
            return super.a(name, location);
        }

        @Override // Kd.w, Fd.l, Fd.k
        public Collection<a0> c(p323ud.f name, p065dd.b location) {
            kotlin.jvm.internal.l.g(name, "name");
            kotlin.jvm.internal.l.g(location, "location");
            I(name, location);
            return super.c(name, location);
        }

        @Override // Fd.l, Fd.n
        public Collection<InterfaceC1174m> e(Fd.d kindFilter, Function1<? super p323ud.f, Boolean> nameFilter) {
            kotlin.jvm.internal.l.g(kindFilter, "kindFilter");
            kotlin.jvm.internal.l.g(nameFilter, "nameFilter");
            return this.f5163h.invoke();
        }

        @Override // Kd.w, Fd.l, Fd.n
        public InterfaceC1169h g(p323ud.f name, p065dd.b location) {
            InterfaceC1166e interfaceC1166eI;
            kotlin.jvm.internal.l.g(name, "name");
            kotlin.jvm.internal.l.g(location, "location");
            I(name, location);
            c cVar = H().f5151K;
            return (cVar == null || (interfaceC1166eI = cVar.i(name)) == null) ? super.g(name, location) : interfaceC1166eI;
        }

        @Override // Kd.w
        protected void j(Collection<InterfaceC1174m> result, Function1<? super p323ud.f, Boolean> nameFilter) {
            kotlin.jvm.internal.l.g(result, "result");
            kotlin.jvm.internal.l.g(nameFilter, "nameFilter");
            c cVar = H().f5151K;
            Collection<InterfaceC1166e> collectionD = cVar != null ? cVar.d() : null;
            if (collectionD == null) {
                collectionD = C3181o.l();
            }
            result.addAll(collectionD);
        }

        @Override // Kd.w
        protected void n(p323ud.f name, List<h0> functions) {
            kotlin.jvm.internal.l.g(name, "name");
            kotlin.jvm.internal.l.g(functions, "functions");
            ArrayList arrayList = new ArrayList();
            Iterator<U> it = this.f5164i.invoke().iterator();
            while (it.hasNext()) {
                arrayList.addAll(it.next().r().a(name, p065dd.d.FOR_ALREADY_TRACKED));
            }
            functions.addAll(s().c().c().d(name, this.f5165j));
            G(name, arrayList, functions);
        }

        @Override // Kd.w
        protected void o(p323ud.f name, List<a0> descriptors) {
            kotlin.jvm.internal.l.g(name, "name");
            kotlin.jvm.internal.l.g(descriptors, "descriptors");
            ArrayList arrayList = new ArrayList();
            Iterator<U> it = this.f5164i.invoke().iterator();
            while (it.hasNext()) {
                arrayList.addAll(it.next().r().c(name, p065dd.d.FOR_ALREADY_TRACKED));
            }
            G(name, arrayList, descriptors);
        }

        @Override // Kd.w
        protected p323ud.b p(p323ud.f name) {
            kotlin.jvm.internal.l.g(name, "name");
            return this.f5165j.f5142B.d(name);
        }

        @Override // Kd.w
        protected Set<p323ud.f> v() {
            List<U> listR = H().f5149I.r();
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            Iterator<T> it = listR.iterator();
            while (it.hasNext()) {
                Set<p323ud.f> setF = ((U) it.next()).r().f();
                if (setF == null) {
                    return null;
                }
                C3181o.C(linkedHashSet, setF);
            }
            return linkedHashSet;
        }

        @Override // Kd.w
        protected Set<p323ud.f> w() {
            List<U> listR = H().f5149I.r();
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            Iterator<T> it = listR.iterator();
            while (it.hasNext()) {
                C3181o.C(linkedHashSet, ((U) it.next()).r().b());
            }
            linkedHashSet.addAll(s().c().c().a(this.f5165j));
            return linkedHashSet;
        }

        @Override // Kd.w
        protected Set<p323ud.f> x() {
            List<U> listR = H().f5149I.r();
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            Iterator<T> it = listR.iterator();
            while (it.hasNext()) {
                C3181o.C(linkedHashSet, ((U) it.next()).r().d());
            }
            return linkedHashSet;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final List B(List list) {
            return list;
        }
    }
}
