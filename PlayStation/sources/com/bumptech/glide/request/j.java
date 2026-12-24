package com.bumptech.glide.request;

import Z3.q;
import Z3.v;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.Log;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: SingleRequest.java */
/* JADX INFO: loaded from: classes.dex */
public final class j<R> implements d, p239p4.i, i {

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private static final boolean f23381D = Log.isLoggable("Request", 2);

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private int f23382A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private boolean f23383B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private RuntimeException f23384C;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f23385a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p299t4.c f23386b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Object f23387c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final g<R> f23388d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final e f23389e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Context f23390f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final com.bumptech.glide.e f23391g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final Object f23392h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final Class<R> f23393i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final com.bumptech.glide.request.a<?> f23394j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final int f23395k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final int f23396l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final com.bumptech.glide.h f23397m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final p239p4.j<R> f23398n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final List<g<R>> f23399o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final p254q4.e<? super R> f23400p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final Executor f23401q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private v<R> f23402r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private Z3.k.d f23403s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private long f23404t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private volatile Z3.k f23405u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private a f23406v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private Drawable f23407w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private Drawable f23408x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private Drawable f23409y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private int f23410z;

    /* JADX INFO: compiled from: SingleRequest.java */
    private enum a {
        PENDING,
        RUNNING,
        WAITING_FOR_SIZE,
        COMPLETE,
        FAILED,
        CLEARED
    }

    private j(Context context, com.bumptech.glide.e eVar, Object obj, Object obj2, Class<R> cls, com.bumptech.glide.request.a<?> aVar, int i10, int i11, com.bumptech.glide.h hVar, p239p4.j<R> jVar, g<R> gVar, List<g<R>> list, e eVar2, Z3.k kVar, p254q4.e<? super R> eVar3, Executor executor) {
        this.f23385a = f23381D ? String.valueOf(super.hashCode()) : null;
        this.f23386b = p299t4.c.a();
        this.f23387c = obj;
        this.f23390f = context;
        this.f23391g = eVar;
        this.f23392h = obj2;
        this.f23393i = cls;
        this.f23394j = aVar;
        this.f23395k = i10;
        this.f23396l = i11;
        this.f23397m = hVar;
        this.f23398n = jVar;
        this.f23388d = gVar;
        this.f23399o = list;
        this.f23389e = eVar2;
        this.f23405u = kVar;
        this.f23400p = eVar3;
        this.f23401q = executor;
        this.f23406v = a.PENDING;
        if (this.f23384C == null && eVar.g().a(com.bumptech.glide.d.c.class)) {
            this.f23384C = new RuntimeException("Glide request origin trace");
        }
    }

    private void A(v<R> vVar, R r10, X3.a aVar, boolean z10) {
        boolean zOnResourceReady;
        boolean zS = s();
        this.f23406v = a.COMPLETE;
        this.f23402r = vVar;
        if (this.f23391g.h() <= 3) {
            Log.d("Glide", "Finished loading " + r10.getClass().getSimpleName() + " from " + aVar + " for " + this.f23392h + " with size [" + this.f23410z + "x" + this.f23382A + "] in " + p284s4.f.a(this.f23404t) + " ms");
        }
        boolean z11 = true;
        this.f23383B = true;
        try {
            List<g<R>> list = this.f23399o;
            if (list != null) {
                Iterator<g<R>> it = list.iterator();
                zOnResourceReady = false;
                while (it.hasNext()) {
                    zOnResourceReady |= it.next().onResourceReady(r10, this.f23392h, this.f23398n, aVar, zS);
                }
            } else {
                zOnResourceReady = false;
            }
            g<R> gVar = this.f23388d;
            if (gVar == null || !gVar.onResourceReady(r10, this.f23392h, this.f23398n, aVar, zS)) {
                z11 = false;
            }
            if (!(z11 | zOnResourceReady)) {
                this.f23398n.h(r10, this.f23400p.a(aVar, zS));
            }
            this.f23383B = false;
            x();
        } catch (Throwable th) {
            this.f23383B = false;
            throw th;
        }
    }

    private void B() {
        if (m()) {
            Drawable drawableQ = this.f23392h == null ? q() : null;
            if (drawableQ == null) {
                drawableQ = p();
            }
            if (drawableQ == null) {
                drawableQ = r();
            }
            this.f23398n.g(drawableQ);
        }
    }

    private void j() {
        if (this.f23383B) {
            throw new IllegalStateException("You can't start or clear loads in RequestListener or Target callbacks. If you're trying to start a fallback request when a load fails, use RequestBuilder#error(RequestBuilder). Otherwise consider posting your into() or clear() calls to the main thread using a Handler instead.");
        }
    }

    private boolean l() {
        e eVar = this.f23389e;
        return eVar == null || eVar.l(this);
    }

    private boolean m() {
        e eVar = this.f23389e;
        return eVar == null || eVar.f(this);
    }

    private boolean n() {
        e eVar = this.f23389e;
        return eVar == null || eVar.h(this);
    }

    private void o() {
        j();
        this.f23386b.c();
        this.f23398n.c(this);
        Z3.k.d dVar = this.f23403s;
        if (dVar != null) {
            dVar.a();
            this.f23403s = null;
        }
    }

    private Drawable p() {
        if (this.f23407w == null) {
            Drawable errorPlaceholder = this.f23394j.getErrorPlaceholder();
            this.f23407w = errorPlaceholder;
            if (errorPlaceholder == null && this.f23394j.getErrorId() > 0) {
                this.f23407w = t(this.f23394j.getErrorId());
            }
        }
        return this.f23407w;
    }

    private Drawable q() {
        if (this.f23409y == null) {
            Drawable fallbackDrawable = this.f23394j.getFallbackDrawable();
            this.f23409y = fallbackDrawable;
            if (fallbackDrawable == null && this.f23394j.getFallbackId() > 0) {
                this.f23409y = t(this.f23394j.getFallbackId());
            }
        }
        return this.f23409y;
    }

    private Drawable r() {
        if (this.f23408x == null) {
            Drawable placeholderDrawable = this.f23394j.getPlaceholderDrawable();
            this.f23408x = placeholderDrawable;
            if (placeholderDrawable == null && this.f23394j.getPlaceholderId() > 0) {
                this.f23408x = t(this.f23394j.getPlaceholderId());
            }
        }
        return this.f23408x;
    }

    private boolean s() {
        e eVar = this.f23389e;
        return eVar == null || !eVar.d().b();
    }

    private Drawable t(int i10) {
        return p134i4.a.a(this.f23391g, i10, this.f23394j.getTheme() != null ? this.f23394j.getTheme() : this.f23390f.getTheme());
    }

    private void u(String str) {
        Log.v("Request", str + " this: " + this.f23385a);
    }

    private static int v(int i10, float f10) {
        return i10 == Integer.MIN_VALUE ? i10 : Math.round(f10 * i10);
    }

    private void w() {
        e eVar = this.f23389e;
        if (eVar != null) {
            eVar.c(this);
        }
    }

    private void x() {
        e eVar = this.f23389e;
        if (eVar != null) {
            eVar.j(this);
        }
    }

    public static <R> j<R> y(Context context, com.bumptech.glide.e eVar, Object obj, Object obj2, Class<R> cls, com.bumptech.glide.request.a<?> aVar, int i10, int i11, com.bumptech.glide.h hVar, p239p4.j<R> jVar, g<R> gVar, List<g<R>> list, e eVar2, Z3.k kVar, p254q4.e<? super R> eVar3, Executor executor) {
        return new j<>(context, eVar, obj, obj2, cls, aVar, i10, i11, hVar, jVar, gVar, list, eVar2, kVar, eVar3, executor);
    }

    private void z(q qVar, int i10) {
        boolean zOnLoadFailed;
        this.f23386b.c();
        synchronized (this.f23387c) {
            try {
                qVar.k(this.f23384C);
                int iH = this.f23391g.h();
                if (iH <= i10) {
                    Log.w("Glide", "Load failed for " + this.f23392h + " with size [" + this.f23410z + "x" + this.f23382A + "]", qVar);
                    if (iH <= 4) {
                        qVar.g("Glide");
                    }
                }
                this.f23403s = null;
                this.f23406v = a.FAILED;
                boolean z10 = true;
                this.f23383B = true;
                try {
                    List<g<R>> list = this.f23399o;
                    if (list != null) {
                        Iterator<g<R>> it = list.iterator();
                        zOnLoadFailed = false;
                        while (it.hasNext()) {
                            zOnLoadFailed |= it.next().onLoadFailed(qVar, this.f23392h, this.f23398n, s());
                        }
                    } else {
                        zOnLoadFailed = false;
                    }
                    g<R> gVar = this.f23388d;
                    if (gVar == null || !gVar.onLoadFailed(qVar, this.f23392h, this.f23398n, s())) {
                        z10 = false;
                    }
                    if (!(zOnLoadFailed | z10)) {
                        B();
                    }
                    this.f23383B = false;
                    w();
                } catch (Throwable th) {
                    this.f23383B = false;
                    throw th;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // com.bumptech.glide.request.d
    public void a() {
        synchronized (this.f23387c) {
            try {
                if (isRunning()) {
                    clear();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.bumptech.glide.request.d
    public boolean b() {
        boolean z10;
        synchronized (this.f23387c) {
            z10 = this.f23406v == a.COMPLETE;
        }
        return z10;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bumptech.glide.request.i
    public void c(v<?> vVar, X3.a aVar, boolean z10) {
        this.f23386b.c();
        v<?> vVar2 = null;
        try {
            synchronized (this.f23387c) {
                try {
                    this.f23403s = null;
                    if (vVar == null) {
                        d(new q("Expected to receive a Resource<R> with an object of " + this.f23393i + " inside, but instead got null."));
                        return;
                    }
                    Object obj = vVar.get();
                    try {
                        if (obj != null && this.f23393i.isAssignableFrom(obj.getClass())) {
                            if (n()) {
                                A(vVar, obj, aVar, z10);
                                return;
                            }
                            this.f23402r = null;
                            this.f23406v = a.COMPLETE;
                            this.f23405u.l(vVar);
                            return;
                        }
                        this.f23402r = null;
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append("Expected to receive an object of ");
                        sb2.append(this.f23393i);
                        sb2.append(" but instead got ");
                        sb2.append(obj != null ? obj.getClass() : "");
                        sb2.append("{");
                        sb2.append(obj);
                        sb2.append("} inside Resource{");
                        sb2.append(vVar);
                        sb2.append("}.");
                        sb2.append(obj != null ? "" : " To indicate failure return a null Resource object, rather than a Resource object containing null data.");
                        d(new q(sb2.toString()));
                        this.f23405u.l(vVar);
                    } catch (Throwable th) {
                        vVar2 = vVar;
                        th = th;
                        throw th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                }
            }
        } catch (Throwable th3) {
            if (vVar2 != null) {
                this.f23405u.l(vVar2);
            }
            throw th3;
        }
    }

    @Override // com.bumptech.glide.request.d
    public void clear() {
        synchronized (this.f23387c) {
            try {
                j();
                this.f23386b.c();
                a aVar = this.f23406v;
                a aVar2 = a.CLEARED;
                if (aVar == aVar2) {
                    return;
                }
                o();
                v<R> vVar = this.f23402r;
                if (vVar != null) {
                    this.f23402r = null;
                } else {
                    vVar = null;
                }
                if (l()) {
                    this.f23398n.j(r());
                }
                this.f23406v = aVar2;
                if (vVar != null) {
                    this.f23405u.l(vVar);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.bumptech.glide.request.i
    public void d(q qVar) {
        z(qVar, 5);
    }

    @Override // com.bumptech.glide.request.d
    public boolean e(d dVar) {
        int i10;
        int i11;
        Object obj;
        Class<R> cls;
        com.bumptech.glide.request.a<?> aVar;
        com.bumptech.glide.h hVar;
        int size;
        int i12;
        int i13;
        Object obj2;
        Class<R> cls2;
        com.bumptech.glide.request.a<?> aVar2;
        com.bumptech.glide.h hVar2;
        int size2;
        if (!(dVar instanceof j)) {
            return false;
        }
        synchronized (this.f23387c) {
            try {
                i10 = this.f23395k;
                i11 = this.f23396l;
                obj = this.f23392h;
                cls = this.f23393i;
                aVar = this.f23394j;
                hVar = this.f23397m;
                List<g<R>> list = this.f23399o;
                size = list != null ? list.size() : 0;
            } catch (Throwable th) {
                throw th;
            }
        }
        j jVar = (j) dVar;
        synchronized (jVar.f23387c) {
            try {
                i12 = jVar.f23395k;
                i13 = jVar.f23396l;
                obj2 = jVar.f23392h;
                cls2 = jVar.f23393i;
                aVar2 = jVar.f23394j;
                hVar2 = jVar.f23397m;
                List<g<R>> list2 = jVar.f23399o;
                size2 = list2 != null ? list2.size() : 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return i10 == i12 && i11 == i13 && p284s4.k.c(obj, obj2) && cls.equals(cls2) && aVar.equals(aVar2) && hVar == hVar2 && size == size2;
    }

    @Override // p239p4.i
    public void f(int i10, int i11) throws Throwable {
        Object obj;
        this.f23386b.c();
        Object obj2 = this.f23387c;
        synchronized (obj2) {
            try {
                try {
                    boolean z10 = f23381D;
                    if (z10) {
                        u("Got onSizeReady in " + p284s4.f.a(this.f23404t));
                    }
                    if (this.f23406v == a.WAITING_FOR_SIZE) {
                        a aVar = a.RUNNING;
                        this.f23406v = aVar;
                        float sizeMultiplier = this.f23394j.getSizeMultiplier();
                        this.f23410z = v(i10, sizeMultiplier);
                        this.f23382A = v(i11, sizeMultiplier);
                        if (z10) {
                            u("finished setup for calling load in " + p284s4.f.a(this.f23404t));
                        }
                        obj = obj2;
                        try {
                            this.f23403s = this.f23405u.g(this.f23391g, this.f23392h, this.f23394j.getSignature(), this.f23410z, this.f23382A, this.f23394j.getResourceClass(), this.f23393i, this.f23397m, this.f23394j.getDiskCacheStrategy(), this.f23394j.getTransformations(), this.f23394j.isTransformationRequired(), this.f23394j.isScaleOnlyOrNoTransform(), this.f23394j.getOptions(), this.f23394j.isMemoryCacheable(), this.f23394j.getUseUnlimitedSourceGeneratorsPool(), this.f23394j.getUseAnimationPool(), this.f23394j.getOnlyRetrieveFromCache(), this, this.f23401q);
                            if (this.f23406v != aVar) {
                                this.f23403s = null;
                            }
                            if (z10) {
                                u("finished onSizeReady in " + p284s4.f.a(this.f23404t));
                            }
                        } catch (Throwable th) {
                            th = th;
                            throw th;
                        }
                    }
                } catch (Throwable th2) {
                    th = th2;
                }
            } catch (Throwable th3) {
                th = th3;
                obj = obj2;
            }
        }
    }

    @Override // com.bumptech.glide.request.d
    public boolean g() {
        boolean z10;
        synchronized (this.f23387c) {
            z10 = this.f23406v == a.CLEARED;
        }
        return z10;
    }

    @Override // com.bumptech.glide.request.i
    public Object h() {
        this.f23386b.c();
        return this.f23387c;
    }

    @Override // com.bumptech.glide.request.d
    public void i() {
        synchronized (this.f23387c) {
            try {
                j();
                this.f23386b.c();
                this.f23404t = p284s4.f.b();
                if (this.f23392h == null) {
                    if (p284s4.k.t(this.f23395k, this.f23396l)) {
                        this.f23410z = this.f23395k;
                        this.f23382A = this.f23396l;
                    }
                    z(new q("Received null model"), q() == null ? 5 : 3);
                    return;
                }
                a aVar = this.f23406v;
                a aVar2 = a.RUNNING;
                if (aVar == aVar2) {
                    throw new IllegalArgumentException("Cannot restart a running request");
                }
                if (aVar == a.COMPLETE) {
                    c(this.f23402r, X3.a.MEMORY_CACHE, false);
                    return;
                }
                a aVar3 = a.WAITING_FOR_SIZE;
                this.f23406v = aVar3;
                if (p284s4.k.t(this.f23395k, this.f23396l)) {
                    f(this.f23395k, this.f23396l);
                } else {
                    this.f23398n.f(this);
                }
                a aVar4 = this.f23406v;
                if ((aVar4 == aVar2 || aVar4 == aVar3) && m()) {
                    this.f23398n.i(r());
                }
                if (f23381D) {
                    u("finished run method in " + p284s4.f.a(this.f23404t));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.bumptech.glide.request.d
    public boolean isRunning() {
        boolean z10;
        synchronized (this.f23387c) {
            try {
                a aVar = this.f23406v;
                z10 = aVar == a.RUNNING || aVar == a.WAITING_FOR_SIZE;
            } catch (Throwable th) {
                throw th;
            }
        }
        return z10;
    }

    @Override // com.bumptech.glide.request.d
    public boolean k() {
        boolean z10;
        synchronized (this.f23387c) {
            z10 = this.f23406v == a.COMPLETE;
        }
        return z10;
    }
}
