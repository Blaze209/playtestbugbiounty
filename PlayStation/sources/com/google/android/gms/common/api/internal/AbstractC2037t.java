package com.google.android.gms.common.api.internal;

import L7.a.b;
import M7.C0860j;
import p213n8.C3023m;

/* JADX INFO: renamed from: com.google.android.gms.common.api.internal.t, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.4.0 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC2037t<A extends L7.a.b, ResultT> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.google.android.gms.common.c[] f26662a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f26663b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f26664c;

    /* JADX INFO: renamed from: com.google.android.gms.common.api.internal.t$a */
    /* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.4.0 */
    public static class a<A extends L7.a.b, ResultT> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private InterfaceC2034p f26665a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private com.google.android.gms.common.c[] f26667c;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f26666b = true;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f26668d = 0;

        /* synthetic */ a(o0 o0Var) {
        }

        public AbstractC2037t<A, ResultT> a() {
            C0860j.b(this.f26665a != null, "execute parameter required");
            return new n0(this, this.f26667c, this.f26666b, this.f26668d);
        }

        public a<A, ResultT> b(InterfaceC2034p<A, C3023m<ResultT>> interfaceC2034p) {
            this.f26665a = interfaceC2034p;
            return this;
        }

        public a<A, ResultT> c(boolean z10) {
            this.f26666b = z10;
            return this;
        }

        public a<A, ResultT> d(com.google.android.gms.common.c... cVarArr) {
            this.f26667c = cVarArr;
            return this;
        }

        public a<A, ResultT> e(int i10) {
            this.f26668d = i10;
            return this;
        }
    }

    protected AbstractC2037t(com.google.android.gms.common.c[] cVarArr, boolean z10, int i10) {
        this.f26662a = cVarArr;
        boolean z11 = false;
        if (cVarArr != null && z10) {
            z11 = true;
        }
        this.f26663b = z11;
        this.f26664c = i10;
    }

    public static <A extends L7.a.b, ResultT> a<A, ResultT> a() {
        return new a<>(null);
    }

    protected abstract void b(A a10, C3023m<ResultT> c3023m);

    public boolean c() {
        return this.f26663b;
    }

    public final int d() {
        return this.f26664c;
    }

    public final com.google.android.gms.common.c[] e() {
        return this.f26662a;
    }
}
