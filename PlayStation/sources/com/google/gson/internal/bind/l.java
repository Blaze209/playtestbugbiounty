package com.google.gson.internal.bind;

import com.google.gson.q;
import com.google.gson.r;
import com.google.gson.y;
import com.google.gson.z;
import java.io.IOException;

/* JADX INFO: compiled from: TreeTypeAdapter.java */
/* JADX INFO: loaded from: classes2.dex */
public final class l<T> extends k<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final r<T> f28993a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.google.gson.j<T> f28994b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final com.google.gson.f f28995c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final com.google.gson.reflect.a<T> f28996d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final z f28997e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final l<T>.b f28998f = new b();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final boolean f28999g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private volatile y<T> f29000h;

    /* JADX INFO: compiled from: TreeTypeAdapter.java */
    private final class b implements q, com.google.gson.i {
        private b() {
        }
    }

    public l(r<T> rVar, com.google.gson.j<T> jVar, com.google.gson.f fVar, com.google.gson.reflect.a<T> aVar, z zVar, boolean z10) {
        this.f28993a = rVar;
        this.f28994b = jVar;
        this.f28995c = fVar;
        this.f28996d = aVar;
        this.f28997e = zVar;
        this.f28999g = z10;
    }

    private y<T> f() {
        y<T> yVar = this.f29000h;
        if (yVar != null) {
            return yVar;
        }
        y<T> yVarN = this.f28995c.n(this.f28997e, this.f28996d);
        this.f29000h = yVarN;
        return yVarN;
    }

    @Override // com.google.gson.y
    public T b(B9.a aVar) {
        if (this.f28994b == null) {
            return f().b(aVar);
        }
        com.google.gson.k kVarA = p379y9.n.a(aVar);
        if (this.f28999g && kVarA.n()) {
            return null;
        }
        return this.f28994b.a(kVarA, this.f28996d.getType(), this.f28998f);
    }

    @Override // com.google.gson.y
    public void d(B9.c cVar, T t10) throws IOException {
        r<T> rVar = this.f28993a;
        if (rVar == null) {
            f().d(cVar, t10);
        } else if (this.f28999g && t10 == null) {
            cVar.v0();
        } else {
            p379y9.n.b(rVar.a(t10, this.f28996d.getType(), this.f28998f), cVar);
        }
    }

    @Override // com.google.gson.internal.bind.k
    public y<T> e() {
        return this.f28993a != null ? this : f();
    }
}
