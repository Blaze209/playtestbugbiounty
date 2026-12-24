package p218nd;

import Ad.B;
import Ad.C;
import Ad.C0654a;
import Ad.C0657d;
import Ad.C0659f;
import Ad.D;
import Ad.E;
import Ad.g;
import Ad.i;
import Ad.k;
import Ad.t;
import Ad.u;
import Ad.x;
import Id.C0755g;
import Ld.n;
import Md.U;
import Vc.C1185y;
import Vc.I;
import Vc.InterfaceC1166e;
import Vc.N;
import Vc.i0;
import Vc.u0;
import Wc.c;
import Wc.d;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.l;
import p277rc.C3181o;
import p308td.e;
import p323ud.f;

/* JADX INFO: renamed from: nd.h, reason: case insensitive filesystem */
/* JADX INFO: compiled from: BinaryClassAnnotationAndConstantLoaderImpl.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class C3037h extends AbstractC3033d<c, g<?>> {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final I f40969d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final N f40970e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final C0755g f40971f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private e f40972g;

    /* JADX INFO: renamed from: nd.h$a */
    /* JADX INFO: compiled from: BinaryClassAnnotationAndConstantLoaderImpl.kt */
    private abstract class a implements x.a {

        /* JADX INFO: renamed from: nd.h$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: BinaryClassAnnotationAndConstantLoaderImpl.kt */
        public static final class C0461a implements x.a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final /* synthetic */ x.a f40974a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ x.a f40975b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ a f40976c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ f f40977d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            final /* synthetic */ ArrayList<c> f40978e;

            C0461a(x.a aVar, a aVar2, f fVar, ArrayList<c> arrayList) {
                this.f40975b = aVar;
                this.f40976c = aVar2;
                this.f40977d = fVar;
                this.f40978e = arrayList;
                this.f40974a = aVar;
            }

            @Override // nd.x.a
            public void a() {
                this.f40975b.a();
                this.f40976c.h(this.f40977d, new C0654a((c) C3181o.D0(this.f40978e)));
            }

            @Override // nd.x.a
            public void b(f fVar, Object obj) {
                this.f40974a.b(fVar, obj);
            }

            @Override // nd.x.a
            public x.a c(f fVar, p323ud.b classId) {
                l.g(classId, "classId");
                return this.f40974a.c(fVar, classId);
            }

            @Override // nd.x.a
            public void d(f fVar, p323ud.b enumClassId, f enumEntryName) {
                l.g(enumClassId, "enumClassId");
                l.g(enumEntryName, "enumEntryName");
                this.f40974a.d(fVar, enumClassId, enumEntryName);
            }

            @Override // nd.x.a
            public void e(f fVar, C0659f value) {
                l.g(value, "value");
                this.f40974a.e(fVar, value);
            }

            @Override // nd.x.a
            public x.b f(f fVar) {
                return this.f40974a.f(fVar);
            }
        }

        /* JADX INFO: renamed from: nd.h$a$b */
        /* JADX INFO: compiled from: BinaryClassAnnotationAndConstantLoaderImpl.kt */
        public static final class b implements x.b {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final ArrayList<g<?>> f40979a = new ArrayList<>();

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ C3037h f40980b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ f f40981c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ a f40982d;

            /* JADX INFO: renamed from: nd.h$a$b$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: BinaryClassAnnotationAndConstantLoaderImpl.kt */
            public static final class C0462a implements x.a {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                private final /* synthetic */ x.a f40983a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                final /* synthetic */ x.a f40984b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                final /* synthetic */ b f40985c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                final /* synthetic */ ArrayList<c> f40986d;

                C0462a(x.a aVar, b bVar, ArrayList<c> arrayList) {
                    this.f40984b = aVar;
                    this.f40985c = bVar;
                    this.f40986d = arrayList;
                    this.f40983a = aVar;
                }

                @Override // nd.x.a
                public void a() {
                    this.f40984b.a();
                    this.f40985c.f40979a.add(new C0654a((c) C3181o.D0(this.f40986d)));
                }

                @Override // nd.x.a
                public void b(f fVar, Object obj) {
                    this.f40983a.b(fVar, obj);
                }

                @Override // nd.x.a
                public x.a c(f fVar, p323ud.b classId) {
                    l.g(classId, "classId");
                    return this.f40983a.c(fVar, classId);
                }

                @Override // nd.x.a
                public void d(f fVar, p323ud.b enumClassId, f enumEntryName) {
                    l.g(enumClassId, "enumClassId");
                    l.g(enumEntryName, "enumEntryName");
                    this.f40983a.d(fVar, enumClassId, enumEntryName);
                }

                @Override // nd.x.a
                public void e(f fVar, C0659f value) {
                    l.g(value, "value");
                    this.f40983a.e(fVar, value);
                }

                @Override // nd.x.a
                public x.b f(f fVar) {
                    return this.f40983a.f(fVar);
                }
            }

            b(C3037h c3037h, f fVar, a aVar) {
                this.f40980b = c3037h;
                this.f40981c = fVar;
                this.f40982d = aVar;
            }

            @Override // nd.x.b
            public void a() {
                this.f40982d.g(this.f40981c, this.f40979a);
            }

            @Override // nd.x.b
            public void b(p323ud.b enumClassId, f enumEntryName) {
                l.g(enumClassId, "enumClassId");
                l.g(enumEntryName, "enumEntryName");
                this.f40979a.add(new k(enumClassId, enumEntryName));
            }

            @Override // nd.x.b
            public void c(C0659f value) {
                l.g(value, "value");
                this.f40979a.add(new t(value));
            }

            @Override // nd.x.b
            public x.a d(p323ud.b classId) {
                l.g(classId, "classId");
                ArrayList arrayList = new ArrayList();
                C3037h c3037h = this.f40980b;
                i0 NO_SOURCE = i0.f10124a;
                l.f(NO_SOURCE, "NO_SOURCE");
                x.a aVarX = c3037h.x(classId, NO_SOURCE, arrayList);
                l.d(aVarX);
                return new C0462a(aVarX, this, arrayList);
            }

            @Override // nd.x.b
            public void e(Object obj) {
                this.f40979a.add(this.f40980b.O(this.f40981c, obj));
            }
        }

        public a() {
        }

        @Override // nd.x.a
        public void b(f fVar, Object obj) {
            h(fVar, C3037h.this.O(fVar, obj));
        }

        @Override // nd.x.a
        public x.a c(f fVar, p323ud.b classId) {
            l.g(classId, "classId");
            ArrayList arrayList = new ArrayList();
            C3037h c3037h = C3037h.this;
            i0 NO_SOURCE = i0.f10124a;
            l.f(NO_SOURCE, "NO_SOURCE");
            x.a aVarX = c3037h.x(classId, NO_SOURCE, arrayList);
            l.d(aVarX);
            return new C0461a(aVarX, this, fVar, arrayList);
        }

        @Override // nd.x.a
        public void d(f fVar, p323ud.b enumClassId, f enumEntryName) {
            l.g(enumClassId, "enumClassId");
            l.g(enumEntryName, "enumEntryName");
            h(fVar, new k(enumClassId, enumEntryName));
        }

        @Override // nd.x.a
        public void e(f fVar, C0659f value) {
            l.g(value, "value");
            h(fVar, new t(value));
        }

        @Override // nd.x.a
        public x.b f(f fVar) {
            return new b(C3037h.this, fVar, this);
        }

        public abstract void g(f fVar, ArrayList<g<?>> arrayList);

        public abstract void h(f fVar, g<?> gVar);
    }

    /* JADX INFO: renamed from: nd.h$b */
    /* JADX INFO: compiled from: BinaryClassAnnotationAndConstantLoaderImpl.kt */
    public static final class b extends a {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final HashMap<f, g<?>> f40987b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ InterfaceC1166e f40989d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ p323ud.b f40990e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ List<c> f40991f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ i0 f40992g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(InterfaceC1166e interfaceC1166e, p323ud.b bVar, List<c> list, i0 i0Var) {
            super();
            this.f40989d = interfaceC1166e;
            this.f40990e = bVar;
            this.f40991f = list;
            this.f40992g = i0Var;
            this.f40987b = new HashMap<>();
        }

        @Override // nd.x.a
        public void a() {
            if (C3037h.this.F(this.f40990e, this.f40987b) || C3037h.this.w(this.f40990e)) {
                return;
            }
            this.f40991f.add(new d(this.f40989d.t(), this.f40987b, this.f40992g));
        }

        @Override // p218nd.C3037h.a
        public void g(f fVar, ArrayList<g<?>> elements) {
            l.g(elements, "elements");
            if (fVar == null) {
                return;
            }
            u0 u0VarB = p097fd.a.b(fVar, this.f40989d);
            if (u0VarB != null) {
                HashMap<f, g<?>> map = this.f40987b;
                i iVar = i.f557a;
                List<? extends g<?>> listC = Wd.a.c(elements);
                U type = u0VarB.getType();
                l.f(type, "getType(...)");
                map.put(fVar, iVar.b(listC, type));
                return;
            }
            if (C3037h.this.w(this.f40990e) && l.c(fVar.d(), "value")) {
                ArrayList arrayList = new ArrayList();
                for (Object obj : elements) {
                    if (obj instanceof C0654a) {
                        arrayList.add(obj);
                    }
                }
                List<c> list = this.f40991f;
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    list.add(((C0654a) it.next()).b());
                }
            }
        }

        @Override // p218nd.C3037h.a
        public void h(f fVar, g<?> value) {
            l.g(value, "value");
            if (fVar != null) {
                this.f40987b.put(fVar, value);
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3037h(I module, N notFoundClasses, n storageManager, v kotlinClassFinder) {
        super(storageManager, kotlinClassFinder);
        l.g(module, "module");
        l.g(notFoundClasses, "notFoundClasses");
        l.g(storageManager, "storageManager");
        l.g(kotlinClassFinder, "kotlinClassFinder");
        this.f40969d = module;
        this.f40970e = notFoundClasses;
        this.f40971f = new C0755g(module, notFoundClasses);
        this.f40972g = e.f46865i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final g<?> O(f fVar, Object obj) {
        g<?> gVarE = i.f557a.e(obj, this.f40969d);
        if (gVarE != null) {
            return gVarE;
        }
        return Ad.l.f560b.a("Unsupported annotation argument: " + fVar);
    }

    private final InterfaceC1166e R(p323ud.b bVar) {
        return C1185y.d(this.f40969d, bVar, this.f40970e);
    }

    @Override // p218nd.AbstractC3034e, Id.InterfaceC0756h
    /* JADX INFO: renamed from: P, reason: merged with bridge method [inline-methods] */
    public c i(p248pd.b proto, p278rd.c nameResolver) {
        l.g(proto, "proto");
        l.g(nameResolver, "nameResolver");
        return this.f40971f.a(proto, nameResolver);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // p218nd.AbstractC3033d
    /* JADX INFO: renamed from: Q, reason: merged with bridge method [inline-methods] */
    public g<?> I(String desc, Object initializer) {
        l.g(desc, "desc");
        l.g(initializer, "initializer");
        if (Zd.l.M("ZBCS", desc, false, 2, null)) {
            int iIntValue = ((Integer) initializer).intValue();
            int iHashCode = desc.hashCode();
            if (iHashCode == 66) {
                if (desc.equals("B")) {
                    initializer = Byte.valueOf((byte) iIntValue);
                }
                throw new AssertionError(desc);
            }
            if (iHashCode == 67) {
                if (desc.equals("C")) {
                    initializer = Character.valueOf((char) iIntValue);
                }
                throw new AssertionError(desc);
            }
            if (iHashCode == 83) {
                if (desc.equals("S")) {
                    initializer = Short.valueOf((short) iIntValue);
                }
                throw new AssertionError(desc);
            }
            if (iHashCode == 90 && desc.equals("Z")) {
                initializer = Boolean.valueOf(iIntValue != 0);
            }
            throw new AssertionError(desc);
        }
        return i.f557a.e(initializer, this.f40969d);
    }

    public void S(e eVar) {
        l.g(eVar, "<set-?>");
        this.f40972g = eVar;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // p218nd.AbstractC3033d
    /* JADX INFO: renamed from: T, reason: merged with bridge method [inline-methods] */
    public g<?> M(g<?> constant) {
        g<?> d10;
        l.g(constant, "constant");
        if (constant instanceof C0657d) {
            d10 = new B(((C0657d) constant).b().byteValue());
        } else if (constant instanceof x) {
            d10 = new E(((x) constant).b().shortValue());
        } else if (constant instanceof Ad.n) {
            d10 = new C(((Ad.n) constant).b().intValue());
        } else {
            if (!(constant instanceof u)) {
                return constant;
            }
            d10 = new D(((u) constant).b().longValue());
        }
        return d10;
    }

    @Override // p218nd.AbstractC3034e
    public e u() {
        return this.f40972g;
    }

    @Override // p218nd.AbstractC3034e
    protected x.a x(p323ud.b annotationClassId, i0 source, List<c> result) {
        l.g(annotationClassId, "annotationClassId");
        l.g(source, "source");
        l.g(result, "result");
        return new b(R(annotationClassId), annotationClassId, result, source);
    }
}
