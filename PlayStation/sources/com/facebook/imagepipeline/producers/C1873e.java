package com.facebook.imagepipeline.producers;

import K5.InterfaceC0794v;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: renamed from: com.facebook.imagepipeline.producers.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: BaseProducerContext.java */
/* JADX INFO: loaded from: classes2.dex */
public class C1873e implements f0 {

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public static final Set<String> f23956G = L4.h.f("id", "uri_source");

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public static final Object f23957H = new Object();

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private boolean f23958A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private J5.e f23959B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private boolean f23960C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private boolean f23961D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private final List<g0> f23962E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private final InterfaceC0794v f23963F;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final U5.b f23964q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final String f23965u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final String f23966v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final h0 f23967w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final Object f23968x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final U5.b.c f23969y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private final Map<String, Object> f23970z;

    public C1873e(U5.b bVar, String str, h0 h0Var, Object obj, U5.b.c cVar, boolean z10, boolean z11, J5.e eVar, InterfaceC0794v interfaceC0794v) {
        this(bVar, str, null, null, h0Var, obj, cVar, z10, z11, eVar, interfaceC0794v);
    }

    public static void a(List<g0> list) {
        if (list == null) {
            return;
        }
        Iterator<g0> it = list.iterator();
        while (it.hasNext()) {
            it.next().a();
        }
    }

    public static void d(List<g0> list) {
        if (list == null) {
            return;
        }
        Iterator<g0> it = list.iterator();
        while (it.hasNext()) {
            it.next().b();
        }
    }

    public static void e(List<g0> list) {
        if (list == null) {
            return;
        }
        Iterator<g0> it = list.iterator();
        while (it.hasNext()) {
            it.next().d();
        }
    }

    public static void f(List<g0> list) {
        if (list == null) {
            return;
        }
        Iterator<g0> it = list.iterator();
        while (it.hasNext()) {
            it.next().c();
        }
    }

    @Override // com.facebook.imagepipeline.producers.f0
    public InterfaceC0794v A() {
        return this.f23963F;
    }

    @Override // com.facebook.imagepipeline.producers.f0
    public void D(String str, String str2) {
        this.f23970z.put("origin", str);
        this.f23970z.put("origin_sub", str2);
    }

    @Override // p330v5.a
    public void I(Map<String, ?> map) {
        if (map == null) {
            return;
        }
        for (Map.Entry<String, ?> entry : map.entrySet()) {
            e0(entry.getKey(), entry.getValue());
        }
    }

    @Override // com.facebook.imagepipeline.producers.f0
    public synchronized boolean S() {
        return this.f23958A;
    }

    @Override // p330v5.a
    public <T> T T(String str) {
        return (T) this.f23970z.get(str);
    }

    @Override // com.facebook.imagepipeline.producers.f0
    public synchronized J5.e b() {
        return this.f23959B;
    }

    @Override // com.facebook.imagepipeline.producers.f0
    public String b0() {
        return this.f23966v;
    }

    @Override // com.facebook.imagepipeline.producers.f0
    public Object c() {
        return this.f23968x;
    }

    @Override // p330v5.a
    public void e0(String str, Object obj) {
        if (f23956G.contains(str)) {
            return;
        }
        this.f23970z.put(str, obj);
    }

    public void g() {
        a(h());
    }

    @Override // p330v5.a
    public Map<String, Object> getExtras() {
        return this.f23970z;
    }

    @Override // com.facebook.imagepipeline.producers.f0
    public String getId() {
        return this.f23965u;
    }

    public synchronized List<g0> h() {
        if (this.f23961D) {
            return null;
        }
        this.f23961D = true;
        return new ArrayList(this.f23962E);
    }

    public synchronized List<g0> i(boolean z10) {
        if (z10 == this.f23960C) {
            return null;
        }
        this.f23960C = z10;
        return new ArrayList(this.f23962E);
    }

    @Override // com.facebook.imagepipeline.producers.f0
    public void i0(String str) {
        D(str, "default");
    }

    public synchronized List<g0> j(boolean z10) {
        if (z10 == this.f23958A) {
            return null;
        }
        this.f23958A = z10;
        return new ArrayList(this.f23962E);
    }

    @Override // com.facebook.imagepipeline.producers.f0
    public h0 j0() {
        return this.f23967w;
    }

    public synchronized List<g0> k(J5.e eVar) {
        if (eVar == this.f23959B) {
            return null;
        }
        this.f23959B = eVar;
        return new ArrayList(this.f23962E);
    }

    @Override // com.facebook.imagepipeline.producers.f0
    public synchronized boolean m0() {
        return this.f23960C;
    }

    @Override // com.facebook.imagepipeline.producers.f0
    public U5.b p() {
        return this.f23964q;
    }

    @Override // com.facebook.imagepipeline.producers.f0
    public void t(g0 g0Var) {
        boolean z10;
        synchronized (this) {
            this.f23962E.add(g0Var);
            z10 = this.f23961D;
        }
        if (z10) {
            g0Var.a();
        }
    }

    @Override // com.facebook.imagepipeline.producers.f0
    public U5.b.c v0() {
        return this.f23969y;
    }

    public C1873e(U5.b bVar, String str, String str2, Map<String, ?> map, h0 h0Var, Object obj, U5.b.c cVar, boolean z10, boolean z11, J5.e eVar, InterfaceC0794v interfaceC0794v) {
        this.f23964q = bVar;
        this.f23965u = str;
        HashMap map2 = new HashMap();
        this.f23970z = map2;
        map2.put("id", str);
        map2.put("uri_source", bVar == null ? "null-request" : bVar.v());
        I(map);
        this.f23966v = str2;
        this.f23967w = h0Var;
        this.f23968x = obj == null ? f23957H : obj;
        this.f23969y = cVar;
        this.f23958A = z10;
        this.f23959B = eVar;
        this.f23960C = z11;
        this.f23961D = false;
        this.f23962E = new ArrayList();
        this.f23963F = interfaceC0794v;
    }
}
