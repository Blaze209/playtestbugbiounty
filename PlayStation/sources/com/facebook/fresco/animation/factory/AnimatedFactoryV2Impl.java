package com.facebook.fresco.animation.factory;

import I5.n;
import J4.g;
import J4.i;
import J5.c;
import K5.InterfaceC0789p;
import L4.d;
import O5.e;
import O5.j;
import O5.o;
import android.content.Context;
import android.graphics.Rect;
import com.facebook.common.time.RealtimeSinceBootClock;
import com.facebook.fresco.animation.factory.AnimatedFactoryV2Impl;
import java.util.concurrent.ExecutorService;

/* JADX INFO: loaded from: classes.dex */
@d
public class AnimatedFactoryV2Impl implements D5.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final H5.d f23508a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final InterfaceC0789p f23509b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final n<F4.d, e> f23510c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final boolean f23511d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private D5.d f23512e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private E5.b f23513f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private F5.a f23514g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private N5.a f23515h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private g f23516i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f23517j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final boolean f23518k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f23519l;

    class a implements M5.c {
        a() {
        }

        @Override // M5.c
        public e a(j jVar, int i10, o oVar, J5.c cVar) {
            return AnimatedFactoryV2Impl.this.n().b(jVar, cVar, cVar.f4210i);
        }
    }

    class b implements E5.b {
        b() {
        }

        @Override // E5.b
        public C5.a a(C5.e eVar, Rect rect) {
            return new E5.a(AnimatedFactoryV2Impl.this.m(), eVar, rect, AnimatedFactoryV2Impl.this.f23511d);
        }
    }

    class c implements E5.b {
        c() {
        }

        @Override // E5.b
        public C5.a a(C5.e eVar, Rect rect) {
            return new E5.a(AnimatedFactoryV2Impl.this.m(), eVar, rect, AnimatedFactoryV2Impl.this.f23511d);
        }
    }

    @d
    public AnimatedFactoryV2Impl(H5.d dVar, InterfaceC0789p interfaceC0789p, n<F4.d, e> nVar, boolean z10, boolean z11, int i10, int i11, g gVar) {
        this.f23508a = dVar;
        this.f23509b = interfaceC0789p;
        this.f23510c = nVar;
        this.f23517j = i10;
        this.f23518k = z11;
        this.f23511d = z10;
        this.f23516i = gVar;
        this.f23519l = i11;
    }

    private D5.d j() {
        return new D5.e(new c(), this.f23508a, this.f23518k);
    }

    private p300t5.d k() {
        L4.n nVar = new L4.n() { // from class: t5.b
            @Override // L4.n
            public final Object get() {
                return AnimatedFactoryV2Impl.o();
            }
        };
        ExecutorService dVar = this.f23516i;
        if (dVar == null) {
            dVar = new J4.d(this.f23509b.getDecodeExecutor());
        }
        L4.n nVar2 = new L4.n() { // from class: t5.c
            @Override // L4.n
            public final Object get() {
                return AnimatedFactoryV2Impl.p();
            }
        };
        L4.n<Boolean> nVar3 = L4.o.f5599b;
        return new p300t5.d(l(), i.S(), dVar, RealtimeSinceBootClock.get(), this.f23508a, this.f23510c, nVar, nVar2, nVar3, L4.o.a(Boolean.valueOf(this.f23518k)), L4.o.a(Boolean.valueOf(this.f23511d)), L4.o.a(Integer.valueOf(this.f23517j)), L4.o.a(Integer.valueOf(this.f23519l)));
    }

    private E5.b l() {
        if (this.f23513f == null) {
            this.f23513f = new b();
        }
        return this.f23513f;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public F5.a m() {
        if (this.f23514g == null) {
            this.f23514g = new F5.a();
        }
        return this.f23514g;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public D5.d n() {
        if (this.f23512e == null) {
            this.f23512e = j();
        }
        return this.f23512e;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Integer o() {
        return 2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Integer p() {
        return 3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ e q(j jVar, int i10, o oVar, J5.c cVar) {
        return n().a(jVar, cVar, cVar.f4210i);
    }

    @Override // D5.a
    public N5.a a(Context context) {
        if (this.f23515h == null) {
            this.f23515h = k();
        }
        return this.f23515h;
    }

    @Override // D5.a
    public M5.c b() {
        return new a();
    }

    @Override // D5.a
    public M5.c c() {
        return new M5.c() { // from class: t5.a
            @Override // M5.c
            public final e a(j jVar, int i10, o oVar, c cVar) {
                return this.f46780a.q(jVar, i10, oVar, cVar);
            }
        };
    }
}
