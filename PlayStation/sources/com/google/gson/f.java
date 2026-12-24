package com.google.gson;

import java.io.EOFException;
import java.io.IOException;
import java.io.Reader;
import java.io.StringReader;
import java.io.StringWriter;
import java.io.Writer;
import java.lang.reflect.Type;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicLongArray;

/* JADX INFO: compiled from: Gson.java */
/* JADX INFO: loaded from: classes2.dex */
public final class f {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    static final com.google.gson.e f28889A = com.google.gson.e.f28884d;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    static final String f28890B = null;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    static final com.google.gson.d f28891C = com.google.gson.c.f28877q;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    static final x f28892D = w.f29100q;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    static final x f28893E = w.f29101u;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    static final v f28894z = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ThreadLocal<Map<com.google.gson.reflect.a<?>, y<?>>> f28895a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ConcurrentMap<com.google.gson.reflect.a<?>, y<?>> f28896b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final p379y9.c f28897c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final com.google.gson.internal.bind.d f28898d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final List<z> f28899e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final p379y9.d f28900f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    final com.google.gson.d f28901g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    final Map<Type, g<?>> f28902h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    final boolean f28903i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    final boolean f28904j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    final boolean f28905k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    final boolean f28906l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    final com.google.gson.e f28907m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    final v f28908n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    final boolean f28909o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    final boolean f28910p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    final String f28911q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    final int f28912r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    final int f28913s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    final t f28914t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    final List<z> f28915u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    final List<z> f28916v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    final x f28917w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    final x f28918x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    final List<u> f28919y;

    /* JADX INFO: compiled from: Gson.java */
    class a extends y<Number> {
        a() {
        }

        @Override // com.google.gson.y
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public Double b(B9.a aVar) throws IOException {
            if (aVar.J1() != B9.b.NULL) {
                return Double.valueOf(aVar.T0());
            }
            aVar.n1();
            return null;
        }

        @Override // com.google.gson.y
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public void d(B9.c cVar, Number number) throws IOException {
            if (number == null) {
                cVar.v0();
                return;
            }
            double dDoubleValue = number.doubleValue();
            f.d(dDoubleValue);
            cVar.u1(dDoubleValue);
        }
    }

    /* JADX INFO: compiled from: Gson.java */
    class b extends y<Number> {
        b() {
        }

        @Override // com.google.gson.y
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public Float b(B9.a aVar) throws IOException {
            if (aVar.J1() != B9.b.NULL) {
                return Float.valueOf((float) aVar.T0());
            }
            aVar.n1();
            return null;
        }

        @Override // com.google.gson.y
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public void d(B9.c cVar, Number number) throws IOException {
            if (number == null) {
                cVar.v0();
                return;
            }
            float fFloatValue = number.floatValue();
            f.d(fFloatValue);
            if (!(number instanceof Float)) {
                number = Float.valueOf(fFloatValue);
            }
            cVar.K1(number);
        }
    }

    /* JADX INFO: compiled from: Gson.java */
    class c extends y<Number> {
        c() {
        }

        @Override // com.google.gson.y
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public Number b(B9.a aVar) throws IOException {
            if (aVar.J1() != B9.b.NULL) {
                return Long.valueOf(aVar.Y0());
            }
            aVar.n1();
            return null;
        }

        @Override // com.google.gson.y
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public void d(B9.c cVar, Number number) throws IOException {
            if (number == null) {
                cVar.v0();
            } else {
                cVar.L1(number.toString());
            }
        }
    }

    /* JADX INFO: compiled from: Gson.java */
    class d extends y<AtomicLong> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ y f28922a;

        d(y yVar) {
            this.f28922a = yVar;
        }

        @Override // com.google.gson.y
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public AtomicLong b(B9.a aVar) {
            return new AtomicLong(((Number) this.f28922a.b(aVar)).longValue());
        }

        @Override // com.google.gson.y
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public void d(B9.c cVar, AtomicLong atomicLong) {
            this.f28922a.d(cVar, Long.valueOf(atomicLong.get()));
        }
    }

    /* JADX INFO: compiled from: Gson.java */
    class e extends y<AtomicLongArray> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ y f28923a;

        e(y yVar) {
            this.f28923a = yVar;
        }

        @Override // com.google.gson.y
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public AtomicLongArray b(B9.a aVar) throws IOException {
            ArrayList arrayList = new ArrayList();
            aVar.c();
            while (aVar.j0()) {
                arrayList.add(Long.valueOf(((Number) this.f28923a.b(aVar)).longValue()));
            }
            aVar.I();
            int size = arrayList.size();
            AtomicLongArray atomicLongArray = new AtomicLongArray(size);
            for (int i10 = 0; i10 < size; i10++) {
                atomicLongArray.set(i10, ((Long) arrayList.get(i10)).longValue());
            }
            return atomicLongArray;
        }

        @Override // com.google.gson.y
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public void d(B9.c cVar, AtomicLongArray atomicLongArray) throws IOException {
            cVar.p();
            int length = atomicLongArray.length();
            for (int i10 = 0; i10 < length; i10++) {
                this.f28923a.d(cVar, Long.valueOf(atomicLongArray.get(i10)));
            }
            cVar.D();
        }
    }

    /* JADX INFO: renamed from: com.google.gson.f$f, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Gson.java */
    static class C0345f<T> extends com.google.gson.internal.bind.k<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private y<T> f28924a = null;

        C0345f() {
        }

        private y<T> f() {
            y<T> yVar = this.f28924a;
            if (yVar != null) {
                return yVar;
            }
            throw new IllegalStateException("Adapter for type with cyclic dependency has been used before dependency has been resolved");
        }

        @Override // com.google.gson.y
        public T b(B9.a aVar) {
            return f().b(aVar);
        }

        @Override // com.google.gson.y
        public void d(B9.c cVar, T t10) {
            f().d(cVar, t10);
        }

        @Override // com.google.gson.internal.bind.k
        public y<T> e() {
            return f();
        }

        public void g(y<T> yVar) {
            if (this.f28924a != null) {
                throw new AssertionError("Delegate is already set");
            }
            this.f28924a = yVar;
        }
    }

    public f() {
        this(p379y9.d.f50001z, f28891C, Collections.emptyMap(), false, false, false, true, f28889A, f28894z, false, true, t.f29088q, f28890B, 2, 2, Collections.emptyList(), Collections.emptyList(), Collections.emptyList(), f28892D, f28893E, Collections.emptyList());
    }

    private static void a(Object obj, B9.a aVar) {
        if (obj != null) {
            try {
                if (aVar.J1() == B9.b.END_DOCUMENT) {
                } else {
                    throw new s("JSON document was not fully consumed.");
                }
            } catch (B9.d e10) {
                throw new s(e10);
            } catch (IOException e11) {
                throw new l(e11);
            }
        }
    }

    private static y<AtomicLong> b(y<Number> yVar) {
        return new d(yVar).a();
    }

    private static y<AtomicLongArray> c(y<Number> yVar) {
        return new e(yVar).a();
    }

    static void d(double d10) {
        if (Double.isNaN(d10) || Double.isInfinite(d10)) {
            throw new IllegalArgumentException(d10 + " is not a valid double value as per JSON specification. To override this behavior, use GsonBuilder.serializeSpecialFloatingPointValues() method.");
        }
    }

    private y<Number> e(boolean z10) {
        return z10 ? com.google.gson.internal.bind.n.f29050v : new a();
    }

    private y<Number> f(boolean z10) {
        return z10 ? com.google.gson.internal.bind.n.f29049u : new b();
    }

    private static y<Number> o(t tVar) {
        return tVar == t.f29088q ? com.google.gson.internal.bind.n.f29048t : new c();
    }

    public <T> T g(B9.a aVar, com.google.gson.reflect.a<T> aVar2) {
        boolean z10;
        v vVarI0 = aVar.i0();
        v vVar = this.f28908n;
        if (vVar != null) {
            aVar.O1(vVar);
        } else if (aVar.i0() == v.LEGACY_STRICT) {
            aVar.O1(v.LENIENT);
        }
        try {
            try {
                try {
                    try {
                        aVar.J1();
                        z10 = false;
                        try {
                            T tB = l(aVar2).b(aVar);
                            aVar.O1(vVarI0);
                            return tB;
                        } catch (EOFException e10) {
                            e = e10;
                            if (!z10) {
                                throw new s(e);
                            }
                            aVar.O1(vVarI0);
                            return null;
                        }
                    } catch (Throwable th) {
                        aVar.O1(vVarI0);
                        throw th;
                    }
                } catch (EOFException e11) {
                    e = e11;
                    z10 = true;
                }
            } catch (IOException e12) {
                throw new s(e12);
            }
        } catch (AssertionError e13) {
            throw new AssertionError("AssertionError (GSON 2.11.0): " + e13.getMessage(), e13);
        } catch (IllegalStateException e14) {
            throw new s(e14);
        }
    }

    public <T> T h(Reader reader, com.google.gson.reflect.a<T> aVar) {
        B9.a aVarP = p(reader);
        T t10 = (T) g(aVarP, aVar);
        a(t10, aVarP);
        return t10;
    }

    public <T> T i(String str, com.google.gson.reflect.a<T> aVar) {
        if (str == null) {
            return null;
        }
        return (T) h(new StringReader(str), aVar);
    }

    public <T> T j(String str, Class<T> cls) {
        return (T) p379y9.l.b(cls).cast(i(str, com.google.gson.reflect.a.get((Class) cls)));
    }

    public <T> T k(String str, Type type) {
        return (T) i(str, com.google.gson.reflect.a.get(type));
    }

    public <T> y<T> l(com.google.gson.reflect.a<T> aVar) {
        boolean z10;
        Objects.requireNonNull(aVar, "type must not be null");
        y<T> yVar = (y) this.f28896b.get(aVar);
        if (yVar != null) {
            return yVar;
        }
        Map<? extends com.google.gson.reflect.a<?>, ? extends y<?>> map = this.f28895a.get();
        if (map == null) {
            map = new HashMap<>();
            this.f28895a.set((Map<com.google.gson.reflect.a<?>, y<?>>) map);
            z10 = true;
        } else {
            y<T> yVar2 = (y) map.get(aVar);
            if (yVar2 != null) {
                return yVar2;
            }
            z10 = false;
        }
        try {
            C0345f c0345f = new C0345f();
            map.put(aVar, c0345f);
            Iterator<z> it = this.f28899e.iterator();
            y<T> yVarA = null;
            while (it.hasNext()) {
                yVarA = it.next().a(this, aVar);
                if (yVarA != null) {
                    c0345f.g(yVarA);
                    map.put(aVar, yVarA);
                    break;
                }
            }
            if (z10) {
                this.f28895a.remove();
            }
            if (yVarA != null) {
                if (z10) {
                    this.f28896b.putAll(map);
                }
                return yVarA;
            }
            throw new IllegalArgumentException("GSON (2.11.0) cannot handle " + aVar);
        } catch (Throwable th) {
            if (z10) {
                this.f28895a.remove();
            }
            throw th;
        }
    }

    public <T> y<T> m(Class<T> cls) {
        return l(com.google.gson.reflect.a.get((Class) cls));
    }

    public <T> y<T> n(z zVar, com.google.gson.reflect.a<T> aVar) {
        Objects.requireNonNull(zVar, "skipPast must not be null");
        Objects.requireNonNull(aVar, "type must not be null");
        if (this.f28898d.e(aVar, zVar)) {
            zVar = this.f28898d;
        }
        boolean z10 = false;
        for (z zVar2 : this.f28899e) {
            if (z10) {
                y<T> yVarA = zVar2.a(this, aVar);
                if (yVarA != null) {
                    return yVarA;
                }
            } else if (zVar2 == zVar) {
                z10 = true;
            }
        }
        if (!z10) {
            return l(aVar);
        }
        throw new IllegalArgumentException("GSON cannot serialize or deserialize " + aVar);
    }

    public B9.a p(Reader reader) {
        B9.a aVar = new B9.a(reader);
        v vVar = this.f28908n;
        if (vVar == null) {
            vVar = v.LEGACY_STRICT;
        }
        aVar.O1(vVar);
        return aVar;
    }

    public B9.c q(Writer writer) throws IOException {
        if (this.f28905k) {
            writer.write(")]}'\n");
        }
        B9.c cVar = new B9.c(writer);
        cVar.Y0(this.f28907m);
        cVar.b1(this.f28906l);
        v vVar = this.f28908n;
        if (vVar == null) {
            vVar = v.LEGACY_STRICT;
        }
        cVar.n1(vVar);
        cVar.d1(this.f28903i);
        return cVar;
    }

    public String r(k kVar) {
        StringWriter stringWriter = new StringWriter();
        v(kVar, stringWriter);
        return stringWriter.toString();
    }

    public String s(Object obj) {
        return obj == null ? r(m.f29085q) : t(obj, obj.getClass());
    }

    public String t(Object obj, Type type) {
        StringWriter stringWriter = new StringWriter();
        x(obj, type, stringWriter);
        return stringWriter.toString();
    }

    public String toString() {
        return "{serializeNulls:" + this.f28903i + ",factories:" + this.f28899e + ",instanceCreators:" + this.f28897c + "}";
    }

    public void u(k kVar, B9.c cVar) {
        v vVarT = cVar.T();
        boolean zB0 = cVar.b0();
        boolean zS = cVar.S();
        cVar.b1(this.f28906l);
        cVar.d1(this.f28903i);
        v vVar = this.f28908n;
        if (vVar != null) {
            cVar.n1(vVar);
        } else if (cVar.T() == v.LEGACY_STRICT) {
            cVar.n1(v.LENIENT);
        }
        try {
            try {
                p379y9.n.b(kVar, cVar);
                cVar.n1(vVarT);
                cVar.b1(zB0);
                cVar.d1(zS);
            } catch (IOException e10) {
                throw new l(e10);
            } catch (AssertionError e11) {
                throw new AssertionError("AssertionError (GSON 2.11.0): " + e11.getMessage(), e11);
            }
        } catch (Throwable th) {
            cVar.n1(vVarT);
            cVar.b1(zB0);
            cVar.d1(zS);
            throw th;
        }
    }

    public void v(k kVar, Appendable appendable) {
        try {
            u(kVar, q(p379y9.n.c(appendable)));
        } catch (IOException e10) {
            throw new l(e10);
        }
    }

    public void w(Object obj, Type type, B9.c cVar) {
        y yVarL = l(com.google.gson.reflect.a.get(type));
        v vVarT = cVar.T();
        v vVar = this.f28908n;
        if (vVar != null) {
            cVar.n1(vVar);
        } else if (cVar.T() == v.LEGACY_STRICT) {
            cVar.n1(v.LENIENT);
        }
        boolean zB0 = cVar.b0();
        boolean zS = cVar.S();
        cVar.b1(this.f28906l);
        cVar.d1(this.f28903i);
        try {
            try {
                try {
                    yVarL.d(cVar, obj);
                    cVar.n1(vVarT);
                    cVar.b1(zB0);
                    cVar.d1(zS);
                } catch (AssertionError e10) {
                    throw new AssertionError("AssertionError (GSON 2.11.0): " + e10.getMessage(), e10);
                }
            } catch (IOException e11) {
                throw new l(e11);
            }
        } catch (Throwable th) {
            cVar.n1(vVarT);
            cVar.b1(zB0);
            cVar.d1(zS);
            throw th;
        }
    }

    public void x(Object obj, Type type, Appendable appendable) {
        try {
            w(obj, type, q(p379y9.n.c(appendable)));
        } catch (IOException e10) {
            throw new l(e10);
        }
    }

    f(p379y9.d dVar, com.google.gson.d dVar2, Map<Type, g<?>> map, boolean z10, boolean z11, boolean z12, boolean z13, com.google.gson.e eVar, v vVar, boolean z14, boolean z15, t tVar, String str, int i10, int i11, List<z> list, List<z> list2, List<z> list3, x xVar, x xVar2, List<u> list4) {
        this.f28895a = new ThreadLocal<>();
        this.f28896b = new ConcurrentHashMap();
        this.f28900f = dVar;
        this.f28901g = dVar2;
        this.f28902h = map;
        p379y9.c cVar = new p379y9.c(map, z15, list4);
        this.f28897c = cVar;
        this.f28903i = z10;
        this.f28904j = z11;
        this.f28905k = z12;
        this.f28906l = z13;
        this.f28907m = eVar;
        this.f28908n = vVar;
        this.f28909o = z14;
        this.f28910p = z15;
        this.f28914t = tVar;
        this.f28911q = str;
        this.f28912r = i10;
        this.f28913s = i11;
        this.f28915u = list;
        this.f28916v = list2;
        this.f28917w = xVar;
        this.f28918x = xVar2;
        this.f28919y = list4;
        ArrayList arrayList = new ArrayList();
        arrayList.add(com.google.gson.internal.bind.n.f29027W);
        arrayList.add(com.google.gson.internal.bind.i.e(xVar));
        arrayList.add(dVar);
        arrayList.addAll(list3);
        arrayList.add(com.google.gson.internal.bind.n.f29007C);
        arrayList.add(com.google.gson.internal.bind.n.f29041m);
        arrayList.add(com.google.gson.internal.bind.n.f29035g);
        arrayList.add(com.google.gson.internal.bind.n.f29037i);
        arrayList.add(com.google.gson.internal.bind.n.f29039k);
        y<Number> yVarO = o(tVar);
        arrayList.add(com.google.gson.internal.bind.n.b(Long.TYPE, Long.class, yVarO));
        arrayList.add(com.google.gson.internal.bind.n.b(Double.TYPE, Double.class, e(z14)));
        arrayList.add(com.google.gson.internal.bind.n.b(Float.TYPE, Float.class, f(z14)));
        arrayList.add(com.google.gson.internal.bind.h.e(xVar2));
        arrayList.add(com.google.gson.internal.bind.n.f29043o);
        arrayList.add(com.google.gson.internal.bind.n.f29045q);
        arrayList.add(com.google.gson.internal.bind.n.a(AtomicLong.class, b(yVarO)));
        arrayList.add(com.google.gson.internal.bind.n.a(AtomicLongArray.class, c(yVarO)));
        arrayList.add(com.google.gson.internal.bind.n.f29047s);
        arrayList.add(com.google.gson.internal.bind.n.f29052x);
        arrayList.add(com.google.gson.internal.bind.n.f29009E);
        arrayList.add(com.google.gson.internal.bind.n.f29011G);
        arrayList.add(com.google.gson.internal.bind.n.a(BigDecimal.class, com.google.gson.internal.bind.n.f29054z));
        arrayList.add(com.google.gson.internal.bind.n.a(BigInteger.class, com.google.gson.internal.bind.n.f29005A));
        arrayList.add(com.google.gson.internal.bind.n.a(p379y9.g.class, com.google.gson.internal.bind.n.f29006B));
        arrayList.add(com.google.gson.internal.bind.n.f29013I);
        arrayList.add(com.google.gson.internal.bind.n.f29015K);
        arrayList.add(com.google.gson.internal.bind.n.f29019O);
        arrayList.add(com.google.gson.internal.bind.n.f29021Q);
        arrayList.add(com.google.gson.internal.bind.n.f29025U);
        arrayList.add(com.google.gson.internal.bind.n.f29017M);
        arrayList.add(com.google.gson.internal.bind.n.f29032d);
        arrayList.add(com.google.gson.internal.bind.c.f28932c);
        arrayList.add(com.google.gson.internal.bind.n.f29023S);
        if (com.google.gson.internal.sql.d.f29079a) {
            arrayList.add(com.google.gson.internal.sql.d.f29083e);
            arrayList.add(com.google.gson.internal.sql.d.f29082d);
            arrayList.add(com.google.gson.internal.sql.d.f29084f);
        }
        arrayList.add(com.google.gson.internal.bind.a.f28926c);
        arrayList.add(com.google.gson.internal.bind.n.f29030b);
        arrayList.add(new com.google.gson.internal.bind.b(cVar));
        arrayList.add(new com.google.gson.internal.bind.g(cVar, z11));
        com.google.gson.internal.bind.d dVar3 = new com.google.gson.internal.bind.d(cVar);
        this.f28898d = dVar3;
        arrayList.add(dVar3);
        arrayList.add(com.google.gson.internal.bind.n.f29028X);
        arrayList.add(new com.google.gson.internal.bind.j(cVar, dVar2, dVar, dVar3, list4));
        this.f28899e = Collections.unmodifiableList(arrayList);
    }
}
