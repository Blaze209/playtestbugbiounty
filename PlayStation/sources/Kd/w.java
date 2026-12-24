package Kd;

import Id.C0764p;
import Vc.InterfaceC1166e;
import Vc.InterfaceC1169h;
import Vc.InterfaceC1174m;
import Vc.a0;
import Vc.h0;
import Vc.m0;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.functions.Function1;
import p277rc.C3181o;

/* JADX INFO: compiled from: DeserializedMemberScope.kt */
/* JADX INFO: loaded from: classes3.dex */
public abstract class w extends Fd.l {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    static final /* synthetic */ Mc.l<Object>[] f5185f = {kotlin.jvm.internal.D.h(new kotlin.jvm.internal.x(kotlin.jvm.internal.D.b(w.class), "classNames", "getClassNames$deserialization()Ljava/util/Set;")), kotlin.jvm.internal.D.h(new kotlin.jvm.internal.x(kotlin.jvm.internal.D.b(w.class), "classifierNamesLazy", "getClassifierNamesLazy()Ljava/util/Set;"))};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final C0764p f5186b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final a f5187c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Ld.i f5188d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Ld.j f5189e;

    /* JADX INFO: compiled from: DeserializedMemberScope.kt */
    private interface a {
        Collection<h0> a(p323ud.f fVar, p065dd.b bVar);

        Set<p323ud.f> b();

        Collection<a0> c(p323ud.f fVar, p065dd.b bVar);

        Set<p323ud.f> d();

        m0 e(p323ud.f fVar);

        void f(Collection<InterfaceC1174m> collection, Fd.d dVar, Function1<? super p323ud.f, Boolean> function1, p065dd.b bVar);

        Set<p323ud.f> g();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: DeserializedMemberScope.kt */
    final class b implements a {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        static final /* synthetic */ Mc.l<Object>[] f5190o = {kotlin.jvm.internal.D.h(new kotlin.jvm.internal.x(kotlin.jvm.internal.D.b(b.class), "declaredFunctions", "getDeclaredFunctions()Ljava/util/List;")), kotlin.jvm.internal.D.h(new kotlin.jvm.internal.x(kotlin.jvm.internal.D.b(b.class), "declaredProperties", "getDeclaredProperties()Ljava/util/List;")), kotlin.jvm.internal.D.h(new kotlin.jvm.internal.x(kotlin.jvm.internal.D.b(b.class), "allTypeAliases", "getAllTypeAliases()Ljava/util/List;")), kotlin.jvm.internal.D.h(new kotlin.jvm.internal.x(kotlin.jvm.internal.D.b(b.class), "allFunctions", "getAllFunctions()Ljava/util/List;")), kotlin.jvm.internal.D.h(new kotlin.jvm.internal.x(kotlin.jvm.internal.D.b(b.class), "allProperties", "getAllProperties()Ljava/util/List;")), kotlin.jvm.internal.D.h(new kotlin.jvm.internal.x(kotlin.jvm.internal.D.b(b.class), "typeAliasesByName", "getTypeAliasesByName()Ljava/util/Map;")), kotlin.jvm.internal.D.h(new kotlin.jvm.internal.x(kotlin.jvm.internal.D.b(b.class), "functionsByName", "getFunctionsByName()Ljava/util/Map;")), kotlin.jvm.internal.D.h(new kotlin.jvm.internal.x(kotlin.jvm.internal.D.b(b.class), "propertiesByName", "getPropertiesByName()Ljava/util/Map;")), kotlin.jvm.internal.D.h(new kotlin.jvm.internal.x(kotlin.jvm.internal.D.b(b.class), "functionNames", "getFunctionNames()Ljava/util/Set;")), kotlin.jvm.internal.D.h(new kotlin.jvm.internal.x(kotlin.jvm.internal.D.b(b.class), "variableNames", "getVariableNames()Ljava/util/Set;"))};

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final List<p248pd.i> f5191a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final List<p248pd.n> f5192b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final List<p248pd.r> f5193c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final Ld.i f5194d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final Ld.i f5195e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final Ld.i f5196f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final Ld.i f5197g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private final Ld.i f5198h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private final Ld.i f5199i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private final Ld.i f5200j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private final Ld.i f5201k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private final Ld.i f5202l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private final Ld.i f5203m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        final /* synthetic */ w f5204n;

        public b(w wVar, List<p248pd.i> functionList, List<p248pd.n> propertyList, List<p248pd.r> typeAliasList) {
            kotlin.jvm.internal.l.g(functionList, "functionList");
            kotlin.jvm.internal.l.g(propertyList, "propertyList");
            kotlin.jvm.internal.l.g(typeAliasList, "typeAliasList");
            this.f5204n = wVar;
            this.f5191a = functionList;
            this.f5192b = propertyList;
            this.f5193c = wVar.s().c().g().g() ? typeAliasList : C3181o.l();
            this.f5194d = wVar.s().h().f(new x(this));
            this.f5195e = wVar.s().h().f(new y(this));
            this.f5196f = wVar.s().h().f(new z(this));
            this.f5197g = wVar.s().h().f(new A(this));
            this.f5198h = wVar.s().h().f(new B(this));
            this.f5199i = wVar.s().h().f(new C(this));
            this.f5200j = wVar.s().h().f(new D(this));
            this.f5201k = wVar.s().h().f(new E(this));
            this.f5202l = wVar.s().h().f(new F(this, wVar));
            this.f5203m = wVar.s().h().f(new G(this, wVar));
        }

        private final List<m0> A() {
            List<p248pd.r> list = this.f5193c;
            w wVar = this.f5204n;
            ArrayList arrayList = new ArrayList();
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                m0 m0VarZ = wVar.s().f().z((p248pd.r) ((p353wd.q) it.next()));
                if (m0VarZ != null) {
                    arrayList.add(m0VarZ);
                }
            }
            return arrayList;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final List B(b bVar) {
            return bVar.w();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final List C(b bVar) {
            return bVar.z();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Set D(b bVar, w wVar) {
            List<p248pd.i> list = bVar.f5191a;
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            w wVar2 = bVar.f5204n;
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                linkedHashSet.add(Id.L.b(wVar2.s().g(), ((p248pd.i) ((p353wd.q) it.next())).f0()));
            }
            return p277rc.Q.k(linkedHashSet, wVar.w());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Map E(b bVar) {
            List<h0> listF = bVar.F();
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Object obj : listF) {
                p323ud.f name = ((h0) obj).getName();
                kotlin.jvm.internal.l.f(name, "getName(...)");
                Object arrayList = linkedHashMap.get(name);
                if (arrayList == null) {
                    arrayList = new ArrayList();
                    linkedHashMap.put(name, arrayList);
                }
                ((List) arrayList).add(obj);
            }
            return linkedHashMap;
        }

        private final List<h0> F() {
            return (List) Ld.m.a(this.f5197g, this, f5190o[3]);
        }

        private final List<a0> G() {
            return (List) Ld.m.a(this.f5198h, this, f5190o[4]);
        }

        private final List<m0> H() {
            return (List) Ld.m.a(this.f5196f, this, f5190o[2]);
        }

        private final List<h0> I() {
            return (List) Ld.m.a(this.f5194d, this, f5190o[0]);
        }

        private final List<a0> J() {
            return (List) Ld.m.a(this.f5195e, this, f5190o[1]);
        }

        private final Map<p323ud.f, Collection<h0>> K() {
            return (Map) Ld.m.a(this.f5200j, this, f5190o[6]);
        }

        private final Map<p323ud.f, Collection<a0>> L() {
            return (Map) Ld.m.a(this.f5201k, this, f5190o[7]);
        }

        private final Map<p323ud.f, m0> M() {
            return (Map) Ld.m.a(this.f5199i, this, f5190o[5]);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Map N(b bVar) {
            List<a0> listG = bVar.G();
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Object obj : listG) {
                p323ud.f name = ((a0) obj).getName();
                kotlin.jvm.internal.l.f(name, "getName(...)");
                Object arrayList = linkedHashMap.get(name);
                if (arrayList == null) {
                    arrayList = new ArrayList();
                    linkedHashMap.put(name, arrayList);
                }
                ((List) arrayList).add(obj);
            }
            return linkedHashMap;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Map O(b bVar) {
            List<m0> listH = bVar.H();
            LinkedHashMap linkedHashMap = new LinkedHashMap(Lc.g.d(p277rc.I.d(C3181o.w(listH, 10)), 16));
            for (Object obj : listH) {
                p323ud.f name = ((m0) obj).getName();
                kotlin.jvm.internal.l.f(name, "getName(...)");
                linkedHashMap.put(name, obj);
            }
            return linkedHashMap;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Set P(b bVar, w wVar) {
            List<p248pd.n> list = bVar.f5192b;
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            w wVar2 = bVar.f5204n;
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                linkedHashSet.add(Id.L.b(wVar2.s().g(), ((p248pd.n) ((p353wd.q) it.next())).e0()));
            }
            return p277rc.Q.k(linkedHashSet, wVar.x());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final List r(b bVar) {
            return C3181o.z0(bVar.I(), bVar.u());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final List s(b bVar) {
            return C3181o.z0(bVar.J(), bVar.v());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final List t(b bVar) {
            return bVar.A();
        }

        private final List<h0> u() {
            Set<p323ud.f> setW = this.f5204n.w();
            ArrayList arrayList = new ArrayList();
            Iterator<T> it = setW.iterator();
            while (it.hasNext()) {
                C3181o.C(arrayList, x((p323ud.f) it.next()));
            }
            return arrayList;
        }

        private final List<a0> v() {
            Set<p323ud.f> setX = this.f5204n.x();
            ArrayList arrayList = new ArrayList();
            Iterator<T> it = setX.iterator();
            while (it.hasNext()) {
                C3181o.C(arrayList, y((p323ud.f) it.next()));
            }
            return arrayList;
        }

        private final List<h0> w() {
            List<p248pd.i> list = this.f5191a;
            w wVar = this.f5204n;
            ArrayList arrayList = new ArrayList();
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                h0 h0VarS = wVar.s().f().s((p248pd.i) ((p353wd.q) it.next()));
                if (!wVar.A(h0VarS)) {
                    h0VarS = null;
                }
                if (h0VarS != null) {
                    arrayList.add(h0VarS);
                }
            }
            return arrayList;
        }

        private final List<h0> x(p323ud.f fVar) {
            List<h0> listI = I();
            w wVar = this.f5204n;
            ArrayList arrayList = new ArrayList();
            for (Object obj : listI) {
                if (kotlin.jvm.internal.l.c(((InterfaceC1174m) obj).getName(), fVar)) {
                    arrayList.add(obj);
                }
            }
            int size = arrayList.size();
            wVar.n(fVar, arrayList);
            return arrayList.subList(size, arrayList.size());
        }

        private final List<a0> y(p323ud.f fVar) {
            List<a0> listJ = J();
            w wVar = this.f5204n;
            ArrayList arrayList = new ArrayList();
            for (Object obj : listJ) {
                if (kotlin.jvm.internal.l.c(((InterfaceC1174m) obj).getName(), fVar)) {
                    arrayList.add(obj);
                }
            }
            int size = arrayList.size();
            wVar.o(fVar, arrayList);
            return arrayList.subList(size, arrayList.size());
        }

        private final List<a0> z() {
            List<p248pd.n> list = this.f5192b;
            w wVar = this.f5204n;
            ArrayList arrayList = new ArrayList();
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                a0 a0VarU = wVar.s().f().u((p248pd.n) ((p353wd.q) it.next()));
                if (a0VarU != null) {
                    arrayList.add(a0VarU);
                }
            }
            return arrayList;
        }

        @Override // Kd.w.a
        public Collection<h0> a(p323ud.f name, p065dd.b location) {
            kotlin.jvm.internal.l.g(name, "name");
            kotlin.jvm.internal.l.g(location, "location");
            if (!b().contains(name)) {
                return C3181o.l();
            }
            Collection<h0> collection = K().get(name);
            return collection == null ? C3181o.l() : collection;
        }

        @Override // Kd.w.a
        public Set<p323ud.f> b() {
            return (Set) Ld.m.a(this.f5202l, this, f5190o[8]);
        }

        @Override // Kd.w.a
        public Collection<a0> c(p323ud.f name, p065dd.b location) {
            kotlin.jvm.internal.l.g(name, "name");
            kotlin.jvm.internal.l.g(location, "location");
            if (!d().contains(name)) {
                return C3181o.l();
            }
            Collection<a0> collection = L().get(name);
            return collection == null ? C3181o.l() : collection;
        }

        @Override // Kd.w.a
        public Set<p323ud.f> d() {
            return (Set) Ld.m.a(this.f5203m, this, f5190o[9]);
        }

        @Override // Kd.w.a
        public m0 e(p323ud.f name) {
            kotlin.jvm.internal.l.g(name, "name");
            return M().get(name);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // Kd.w.a
        public void f(Collection<InterfaceC1174m> result, Fd.d kindFilter, Function1<? super p323ud.f, Boolean> nameFilter, p065dd.b location) {
            kotlin.jvm.internal.l.g(result, "result");
            kotlin.jvm.internal.l.g(kindFilter, "kindFilter");
            kotlin.jvm.internal.l.g(nameFilter, "nameFilter");
            kotlin.jvm.internal.l.g(location, "location");
            if (kindFilter.a(Fd.d.f2559c.i())) {
                for (Object obj : G()) {
                    p323ud.f name = ((a0) obj).getName();
                    kotlin.jvm.internal.l.f(name, "getName(...)");
                    if (nameFilter.invoke(name).booleanValue()) {
                        result.add(obj);
                    }
                }
            }
            if (kindFilter.a(Fd.d.f2559c.d())) {
                for (Object obj2 : F()) {
                    p323ud.f name2 = ((h0) obj2).getName();
                    kotlin.jvm.internal.l.f(name2, "getName(...)");
                    if (nameFilter.invoke(name2).booleanValue()) {
                        result.add(obj2);
                    }
                }
            }
        }

        @Override // Kd.w.a
        public Set<p323ud.f> g() {
            List<p248pd.r> list = this.f5193c;
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            w wVar = this.f5204n;
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                linkedHashSet.add(Id.L.b(wVar.s().g(), ((p248pd.r) ((p353wd.q) it.next())).Y()));
            }
            return linkedHashSet;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: DeserializedMemberScope.kt */
    final class c implements a {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        static final /* synthetic */ Mc.l<Object>[] f5205j = {kotlin.jvm.internal.D.h(new kotlin.jvm.internal.x(kotlin.jvm.internal.D.b(c.class), "functionNames", "getFunctionNames()Ljava/util/Set;")), kotlin.jvm.internal.D.h(new kotlin.jvm.internal.x(kotlin.jvm.internal.D.b(c.class), "variableNames", "getVariableNames()Ljava/util/Set;"))};

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Map<p323ud.f, byte[]> f5206a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Map<p323ud.f, byte[]> f5207b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final Map<p323ud.f, byte[]> f5208c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final Ld.g<p323ud.f, Collection<h0>> f5209d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final Ld.g<p323ud.f, Collection<a0>> f5210e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final Ld.h<p323ud.f, m0> f5211f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final Ld.i f5212g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private final Ld.i f5213h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final /* synthetic */ w f5214i;

        /* JADX INFO: compiled from: DeserializedMemberScope.kt */
        public static final class a implements Fc.a {

            /* JADX INFO: renamed from: q, reason: collision with root package name */
            final /* synthetic */ p353wd.s f5215q;

            /* JADX INFO: renamed from: u, reason: collision with root package name */
            final /* synthetic */ ByteArrayInputStream f5216u;

            /* JADX INFO: renamed from: v, reason: collision with root package name */
            final /* synthetic */ w f5217v;

            public a(p353wd.s sVar, ByteArrayInputStream byteArrayInputStream, w wVar) {
                this.f5215q = sVar;
                this.f5216u = byteArrayInputStream;
                this.f5217v = wVar;
            }

            @Override // Fc.a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final p353wd.q invoke() {
                return (p353wd.q) this.f5215q.a(this.f5216u, this.f5217v.s().c().k());
            }
        }

        public c(w wVar, List<p248pd.i> functionList, List<p248pd.n> propertyList, List<p248pd.r> typeAliasList) throws IOException {
            Map<p323ud.f, byte[]> mapH;
            kotlin.jvm.internal.l.g(functionList, "functionList");
            kotlin.jvm.internal.l.g(propertyList, "propertyList");
            kotlin.jvm.internal.l.g(typeAliasList, "typeAliasList");
            this.f5214i = wVar;
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Object obj : functionList) {
                p323ud.f fVarB = Id.L.b(wVar.s().g(), ((p248pd.i) ((p353wd.q) obj)).f0());
                Object arrayList = linkedHashMap.get(fVarB);
                if (arrayList == null) {
                    arrayList = new ArrayList();
                    linkedHashMap.put(fVarB, arrayList);
                }
                ((List) arrayList).add(obj);
            }
            this.f5206a = r(linkedHashMap);
            w wVar2 = this.f5214i;
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            for (Object obj2 : propertyList) {
                p323ud.f fVarB2 = Id.L.b(wVar2.s().g(), ((p248pd.n) ((p353wd.q) obj2)).e0());
                Object arrayList2 = linkedHashMap2.get(fVarB2);
                if (arrayList2 == null) {
                    arrayList2 = new ArrayList();
                    linkedHashMap2.put(fVarB2, arrayList2);
                }
                ((List) arrayList2).add(obj2);
            }
            this.f5207b = r(linkedHashMap2);
            if (this.f5214i.s().c().g().g()) {
                w wVar3 = this.f5214i;
                LinkedHashMap linkedHashMap3 = new LinkedHashMap();
                for (Object obj3 : typeAliasList) {
                    p323ud.f fVarB3 = Id.L.b(wVar3.s().g(), ((p248pd.r) ((p353wd.q) obj3)).Y());
                    Object arrayList3 = linkedHashMap3.get(fVarB3);
                    if (arrayList3 == null) {
                        arrayList3 = new ArrayList();
                        linkedHashMap3.put(fVarB3, arrayList3);
                    }
                    ((List) arrayList3).add(obj3);
                }
                mapH = r(linkedHashMap3);
            } else {
                mapH = p277rc.I.h();
            }
            this.f5208c = mapH;
            this.f5209d = this.f5214i.s().h().h(new H(this));
            this.f5210e = this.f5214i.s().h().h(new I(this));
            this.f5211f = this.f5214i.s().h().i(new J(this));
            this.f5212g = this.f5214i.s().h().f(new K(this, this.f5214i));
            this.f5213h = this.f5214i.s().h().f(new L(this, this.f5214i));
        }

        /* JADX WARN: Code duplicated, block: B:7:0x002a  */
        private final Collection<h0> m(p323ud.f fVar) {
            List<p248pd.i> listL;
            Map<p323ud.f, byte[]> map = this.f5206a;
            p353wd.s<p248pd.i> PARSER = p248pd.i.f43502P;
            kotlin.jvm.internal.l.f(PARSER, "PARSER");
            w wVar = this.f5214i;
            byte[] bArr = map.get(fVar);
            if (bArr != null) {
                listL = Yd.l.I(Yd.l.h(new a(PARSER, new ByteArrayInputStream(bArr), this.f5214i)));
                if (listL == null) {
                    listL = C3181o.l();
                }
            } else {
                listL = C3181o.l();
            }
            ArrayList arrayList = new ArrayList(listL.size());
            for (p248pd.i iVar : listL) {
                Id.K kF = wVar.s().f();
                kotlin.jvm.internal.l.d(iVar);
                h0 h0VarS = kF.s(iVar);
                if (!wVar.A(h0VarS)) {
                    h0VarS = null;
                }
                if (h0VarS != null) {
                    arrayList.add(h0VarS);
                }
            }
            wVar.n(fVar, arrayList);
            return Wd.a.c(arrayList);
        }

        /* JADX WARN: Code duplicated, block: B:7:0x002a  */
        private final Collection<a0> n(p323ud.f fVar) {
            List<p248pd.n> listL;
            Map<p323ud.f, byte[]> map = this.f5207b;
            p353wd.s<p248pd.n> PARSER = p248pd.n.f43584P;
            kotlin.jvm.internal.l.f(PARSER, "PARSER");
            w wVar = this.f5214i;
            byte[] bArr = map.get(fVar);
            if (bArr != null) {
                listL = Yd.l.I(Yd.l.h(new a(PARSER, new ByteArrayInputStream(bArr), this.f5214i)));
                if (listL == null) {
                    listL = C3181o.l();
                }
            } else {
                listL = C3181o.l();
            }
            ArrayList arrayList = new ArrayList(listL.size());
            for (p248pd.n nVar : listL) {
                Id.K kF = wVar.s().f();
                kotlin.jvm.internal.l.d(nVar);
                a0 a0VarU = kF.u(nVar);
                if (a0VarU != null) {
                    arrayList.add(a0VarU);
                }
            }
            wVar.o(fVar, arrayList);
            return Wd.a.c(arrayList);
        }

        private final m0 o(p323ud.f fVar) {
            p248pd.r rVarP0;
            byte[] bArr = this.f5208c.get(fVar);
            if (bArr == null || (rVarP0 = p248pd.r.p0(new ByteArrayInputStream(bArr), this.f5214i.s().c().k())) == null) {
                return null;
            }
            return this.f5214i.s().f().z(rVarP0);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Set p(c cVar, w wVar) {
            return p277rc.Q.k(cVar.f5206a.keySet(), wVar.w());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Collection q(c cVar, p323ud.f it) {
            kotlin.jvm.internal.l.g(it, "it");
            return cVar.m(it);
        }

        private final Map<p323ud.f, byte[]> r(Map<p323ud.f, ? extends Collection<? extends p353wd.a>> map) throws IOException {
            LinkedHashMap linkedHashMap = new LinkedHashMap(p277rc.I.d(map.size()));
            Iterator<T> it = map.entrySet().iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                Object key = entry.getKey();
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                Iterable iterable = (Iterable) entry.getValue();
                ArrayList arrayList = new ArrayList(C3181o.w(iterable, 10));
                Iterator it2 = iterable.iterator();
                while (it2.hasNext()) {
                    ((p353wd.a) it2.next()).j(byteArrayOutputStream);
                    arrayList.add(p262qc.E.f45250a);
                }
                linkedHashMap.put(key, byteArrayOutputStream.toByteArray());
            }
            return linkedHashMap;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Collection s(c cVar, p323ud.f it) {
            kotlin.jvm.internal.l.g(it, "it");
            return cVar.n(it);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final m0 t(c cVar, p323ud.f it) {
            kotlin.jvm.internal.l.g(it, "it");
            return cVar.o(it);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Set u(c cVar, w wVar) {
            return p277rc.Q.k(cVar.f5207b.keySet(), wVar.x());
        }

        @Override // Kd.w.a
        public Collection<h0> a(p323ud.f name, p065dd.b location) {
            kotlin.jvm.internal.l.g(name, "name");
            kotlin.jvm.internal.l.g(location, "location");
            return !b().contains(name) ? C3181o.l() : this.f5209d.invoke(name);
        }

        @Override // Kd.w.a
        public Set<p323ud.f> b() {
            return (Set) Ld.m.a(this.f5212g, this, f5205j[0]);
        }

        @Override // Kd.w.a
        public Collection<a0> c(p323ud.f name, p065dd.b location) {
            kotlin.jvm.internal.l.g(name, "name");
            kotlin.jvm.internal.l.g(location, "location");
            return !d().contains(name) ? C3181o.l() : this.f5210e.invoke(name);
        }

        @Override // Kd.w.a
        public Set<p323ud.f> d() {
            return (Set) Ld.m.a(this.f5213h, this, f5205j[1]);
        }

        @Override // Kd.w.a
        public m0 e(p323ud.f name) {
            kotlin.jvm.internal.l.g(name, "name");
            return this.f5211f.invoke(name);
        }

        @Override // Kd.w.a
        public void f(Collection<InterfaceC1174m> result, Fd.d kindFilter, Function1<? super p323ud.f, Boolean> nameFilter, p065dd.b location) {
            kotlin.jvm.internal.l.g(result, "result");
            kotlin.jvm.internal.l.g(kindFilter, "kindFilter");
            kotlin.jvm.internal.l.g(nameFilter, "nameFilter");
            kotlin.jvm.internal.l.g(location, "location");
            if (kindFilter.a(Fd.d.f2559c.i())) {
                Set<p323ud.f> setD = d();
                ArrayList arrayList = new ArrayList();
                for (p323ud.f fVar : setD) {
                    if (nameFilter.invoke(fVar).booleanValue()) {
                        arrayList.addAll(c(fVar, location));
                    }
                }
                p383yd.l INSTANCE = p383yd.l.f50087q;
                kotlin.jvm.internal.l.f(INSTANCE, "INSTANCE");
                C3181o.A(arrayList, INSTANCE);
                result.addAll(arrayList);
            }
            if (kindFilter.a(Fd.d.f2559c.d())) {
                Set<p323ud.f> setB = b();
                ArrayList arrayList2 = new ArrayList();
                for (p323ud.f fVar2 : setB) {
                    if (nameFilter.invoke(fVar2).booleanValue()) {
                        arrayList2.addAll(a(fVar2, location));
                    }
                }
                p383yd.l INSTANCE2 = p383yd.l.f50087q;
                kotlin.jvm.internal.l.f(INSTANCE2, "INSTANCE");
                C3181o.A(arrayList2, INSTANCE2);
                result.addAll(arrayList2);
            }
        }

        @Override // Kd.w.a
        public Set<p323ud.f> g() {
            return this.f5208c.keySet();
        }
    }

    protected w(C0764p c10, List<p248pd.i> functionList, List<p248pd.n> propertyList, List<p248pd.r> typeAliasList, Fc.a<? extends Collection<p323ud.f>> classNames) {
        kotlin.jvm.internal.l.g(c10, "c");
        kotlin.jvm.internal.l.g(functionList, "functionList");
        kotlin.jvm.internal.l.g(propertyList, "propertyList");
        kotlin.jvm.internal.l.g(typeAliasList, "typeAliasList");
        kotlin.jvm.internal.l.g(classNames, "classNames");
        this.f5186b = c10;
        this.f5187c = q(functionList, propertyList, typeAliasList);
        this.f5188d = c10.h().f(new u(classNames));
        this.f5189e = c10.h().d(new v(this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Set k(Fc.a aVar) {
        return C3181o.T0((Iterable) aVar.invoke());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Set l(w wVar) {
        Set<p323ud.f> setV = wVar.v();
        if (setV == null) {
            return null;
        }
        return p277rc.Q.k(p277rc.Q.k(wVar.t(), wVar.f5187c.g()), setV);
    }

    private final a q(List<p248pd.i> list, List<p248pd.n> list2, List<p248pd.r> list3) {
        return this.f5186b.c().g().a() ? new b(this, list, list2, list3) : new c(this, list, list2, list3);
    }

    private final InterfaceC1166e r(p323ud.f fVar) {
        return this.f5186b.c().b(p(fVar));
    }

    private final Set<p323ud.f> u() {
        return (Set) Ld.m.b(this.f5189e, this, f5185f[1]);
    }

    private final m0 y(p323ud.f fVar) {
        return this.f5187c.e(fVar);
    }

    protected boolean A(h0 function) {
        kotlin.jvm.internal.l.g(function, "function");
        return true;
    }

    @Override // Fd.l, Fd.k
    public Collection<h0> a(p323ud.f name, p065dd.b location) {
        kotlin.jvm.internal.l.g(name, "name");
        kotlin.jvm.internal.l.g(location, "location");
        return this.f5187c.a(name, location);
    }

    @Override // Fd.l, Fd.k
    public Set<p323ud.f> b() {
        return this.f5187c.b();
    }

    @Override // Fd.l, Fd.k
    public Collection<a0> c(p323ud.f name, p065dd.b location) {
        kotlin.jvm.internal.l.g(name, "name");
        kotlin.jvm.internal.l.g(location, "location");
        return this.f5187c.c(name, location);
    }

    @Override // Fd.l, Fd.k
    public Set<p323ud.f> d() {
        return this.f5187c.d();
    }

    @Override // Fd.l, Fd.k
    public Set<p323ud.f> f() {
        return u();
    }

    @Override // Fd.l, Fd.n
    public InterfaceC1169h g(p323ud.f name, p065dd.b location) {
        kotlin.jvm.internal.l.g(name, "name");
        kotlin.jvm.internal.l.g(location, "location");
        if (z(name)) {
            return r(name);
        }
        if (this.f5187c.g().contains(name)) {
            return y(name);
        }
        return null;
    }

    protected abstract void j(Collection<InterfaceC1174m> collection, Function1<? super p323ud.f, Boolean> function1);

    protected final Collection<InterfaceC1174m> m(Fd.d kindFilter, Function1<? super p323ud.f, Boolean> nameFilter, p065dd.b location) {
        kotlin.jvm.internal.l.g(kindFilter, "kindFilter");
        kotlin.jvm.internal.l.g(nameFilter, "nameFilter");
        kotlin.jvm.internal.l.g(location, "location");
        ArrayList arrayList = new ArrayList(0);
        Fd.d.a aVar = Fd.d.f2559c;
        if (kindFilter.a(aVar.g())) {
            j(arrayList, nameFilter);
        }
        this.f5187c.f(arrayList, kindFilter, nameFilter, location);
        if (kindFilter.a(aVar.c())) {
            for (p323ud.f fVar : t()) {
                if (nameFilter.invoke(fVar).booleanValue()) {
                    Wd.a.a(arrayList, r(fVar));
                }
            }
        }
        if (kindFilter.a(Fd.d.f2559c.h())) {
            for (p323ud.f fVar2 : this.f5187c.g()) {
                if (nameFilter.invoke(fVar2).booleanValue()) {
                    Wd.a.a(arrayList, this.f5187c.e(fVar2));
                }
            }
        }
        return Wd.a.c(arrayList);
    }

    protected void n(p323ud.f name, List<h0> functions) {
        kotlin.jvm.internal.l.g(name, "name");
        kotlin.jvm.internal.l.g(functions, "functions");
    }

    protected void o(p323ud.f name, List<a0> descriptors) {
        kotlin.jvm.internal.l.g(name, "name");
        kotlin.jvm.internal.l.g(descriptors, "descriptors");
    }

    protected abstract p323ud.b p(p323ud.f fVar);

    protected final C0764p s() {
        return this.f5186b;
    }

    public final Set<p323ud.f> t() {
        return (Set) Ld.m.a(this.f5188d, this, f5185f[0]);
    }

    protected abstract Set<p323ud.f> v();

    protected abstract Set<p323ud.f> w();

    protected abstract Set<p323ud.f> x();

    protected boolean z(p323ud.f name) {
        kotlin.jvm.internal.l.g(name, "name");
        return t().contains(name);
    }
}
