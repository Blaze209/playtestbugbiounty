package com.google.android.gms.common.api.internal;

import L7.a.b;
import M7.C0860j;
import p213n8.C3023m;

/* JADX INFO: renamed from: com.google.android.gms.common.api.internal.o, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.4.0 */
/* JADX INFO: loaded from: classes2.dex */
public class C2033o<A extends L7.a.b, L> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AbstractC2032n<A, L> f26649a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final AbstractC2039v f26650b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Runnable f26651c;

    /* JADX INFO: renamed from: com.google.android.gms.common.api.internal.o$a */
    /* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.4.0 */
    public static class a<A extends L7.a.b, L> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private InterfaceC2034p f26652a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private InterfaceC2034p f26653b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private C2028j f26655d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private com.google.android.gms.common.c[] f26656e;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private int f26658g;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Runnable f26654c = new Runnable() { // from class: com.google.android.gms.common.api.internal.f0
            @Override // java.lang.Runnable
            public final void run() {
            }
        };

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private boolean f26657f = true;

        /* synthetic */ a(i0 i0Var) {
        }

        public C2033o<A, L> a() {
            C0860j.b(this.f26652a != null, "Must set register function");
            C0860j.b(this.f26653b != null, "Must set unregister function");
            C0860j.b(this.f26655d != null, "Must set holder");
            return new C2033o<>(new C2024g0(this, this.f26655d, this.f26656e, this.f26657f, this.f26658g), new C2026h0(this, (C2028j.a) C0860j.m(this.f26655d.b(), "Key must not be null")), this.f26654c, null);
        }

        public a<A, L> b(InterfaceC2034p<A, C3023m<Void>> interfaceC2034p) {
            this.f26652a = interfaceC2034p;
            return this;
        }

        public a<A, L> c(boolean z10) {
            this.f26657f = z10;
            return this;
        }

        public a<A, L> d(com.google.android.gms.common.c... cVarArr) {
            this.f26656e = cVarArr;
            return this;
        }

        public a<A, L> e(int i10) {
            this.f26658g = i10;
            return this;
        }

        public a<A, L> f(InterfaceC2034p<A, C3023m<Boolean>> interfaceC2034p) {
            this.f26653b = interfaceC2034p;
            return this;
        }

        public a<A, L> g(C2028j<L> c2028j) {
            this.f26655d = c2028j;
            return this;
        }
    }

    /* synthetic */ C2033o(AbstractC2032n abstractC2032n, AbstractC2039v abstractC2039v, Runnable runnable, j0 j0Var) {
        this.f26649a = abstractC2032n;
        this.f26650b = abstractC2039v;
        this.f26651c = runnable;
    }

    public static <A extends L7.a.b, L> a<A, L> a() {
        return new a<>(null);
    }
}
