package com.google.mlkit.nl.languageid.internal;

import G9.C0723d;
import G9.C0728i;
import G9.m;
import M7.C0860j;
import android.os.SystemClock;
import androidx.p018lifecycle.AbstractC1440j;
import androidx.p018lifecycle.y;
import com.google.mlkit.nl.languageid.IdentifiedLanguage;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicReference;
import p092f8.C2189b3;
import p092f8.C2201d3;
import p092f8.C2231i3;
import p092f8.E3;
import p092f8.EnumC2213f3;
import p092f8.EnumC2219g3;
import p092f8.EnumC2225h3;
import p092f8.F3;
import p092f8.J3;
import p092f8.K3;
import p092f8.L4;
import p092f8.M3;
import p092f8.T4;
import p092f8.V2;
import p092f8.V4;
import p092f8.W4;
import p092f8.e5;
import p092f8.l5;
import p213n8.AbstractC3022l;
import p213n8.C3012b;

/* JADX INFO: compiled from: com.google.mlkit:language-id-common@@16.1.0 */
/* JADX INFO: loaded from: classes2.dex */
public class a implements I9.c {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final I9.b f29111q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final T4 f29112u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final V4 f29113v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final Executor f29114w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final AtomicReference f29115x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final C3012b f29116y = new C3012b();

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private final EnumC2213f3 f29117z;

    /* JADX INFO: renamed from: com.google.mlkit.nl.languageid.internal.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: com.google.mlkit:language-id-common@@16.1.0 */
    public static final class C0349a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final T4 f29118a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final d f29119b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final C0723d f29120c;

        public C0349a(d dVar, C0723d c0723d) {
            this.f29119b = dVar;
            this.f29120c = c0723d;
            this.f29118a = e5.b(true != dVar.l() ? "play-services-mlkit-language-id" : "language-id");
        }

        public I9.c a(I9.b bVar) {
            this.f29119b.k(bVar);
            return a.t(bVar, this.f29119b, this.f29118a, this.f29120c);
        }
    }

    private a(I9.b bVar, d dVar, T4 t10, Executor executor) {
        this.f29111q = bVar;
        this.f29112u = t10;
        this.f29114w = executor;
        this.f29115x = new AtomicReference(dVar);
        this.f29117z = dVar.l() ? EnumC2213f3.TYPE_THICK : EnumC2213f3.TYPE_THIN;
        this.f29113v = V4.a(C0728i.c().b());
    }

    private final void I(long j10, boolean z10, M3 m10, J3 j11, EnumC2219g3 enumC2219g3) {
        long jElapsedRealtime = SystemClock.elapsedRealtime() - j10;
        this.f29112u.e(new c(this, jElapsedRealtime, z10, enumC2219g3, m10, j11), EnumC2225h3.ON_DEVICE_LANGUAGE_IDENTIFICATION_DETECT);
        long jCurrentTimeMillis = System.currentTimeMillis();
        this.f29113v.c(this.f29117z == EnumC2213f3.TYPE_THICK ? 24603 : 24602, enumC2219g3.zza(), jCurrentTimeMillis - jElapsedRealtime, jCurrentTimeMillis);
    }

    private static final C2201d3 S(Float f10) {
        C2189b3 c2189b3 = new C2189b3();
        c2189b3.a(Float.valueOf(f10 == null ? -1.0f : f10.floatValue()));
        return c2189b3.b();
    }

    public static I9.c t(I9.b bVar, d dVar, T4 t10, C0723d c0723d) {
        a aVar = new a(bVar, dVar, t10, c0723d.a(bVar.b()));
        T4 t11 = aVar.f29112u;
        C2231i3 c2231i3 = new C2231i3();
        c2231i3.c(aVar.f29117z);
        E3 e10 = new E3();
        e10.f(S(aVar.f29111q.a()));
        c2231i3.e(e10.i());
        t11.c(W4.e(c2231i3, 1), EnumC2225h3.ON_DEVICE_LANGUAGE_IDENTIFICATION_CREATE);
        ((d) aVar.f29115x.get()).d();
        return aVar;
    }

    final /* synthetic */ L4 A(long j10, boolean z10, EnumC2219g3 enumC2219g3, M3 m10, J3 j11) {
        E3 e10 = new E3();
        e10.f(S(this.f29111q.a()));
        V2 v10 = new V2();
        v10.a(Long.valueOf(j10));
        v10.c(Boolean.valueOf(z10));
        v10.b(enumC2219g3);
        e10.e(v10.d());
        if (m10 != null) {
            e10.d(m10);
        }
        if (j11 != null) {
            e10.c(j11);
        }
        C2231i3 c2231i3 = new C2231i3();
        c2231i3.c(this.f29117z);
        c2231i3.e(e10.i());
        return W4.d(c2231i3);
    }

    final /* synthetic */ List D(d dVar, String str, boolean z10) {
        Float fA = this.f29111q.a();
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        try {
            List<IdentifiedLanguage> listJ = dVar.j(str.substring(0, Math.min(str.length(), 200)), fA != null ? fA.floatValue() : 0.01f);
            l5 l5Var = new l5();
            for (IdentifiedLanguage identifiedLanguage : listJ) {
                F3 f10 = new F3();
                f10.b(identifiedLanguage.b());
                f10.a(Float.valueOf(identifiedLanguage.a()));
                l5Var.c(f10.c());
            }
            K3 k10 = new K3();
            k10.b(l5Var.d());
            I(jElapsedRealtime, z10, k10.c(), null, EnumC2219g3.NO_ERROR);
            return listJ;
        } catch (RuntimeException e10) {
            I(jElapsedRealtime, z10, null, null, EnumC2219g3.UNKNOWN_ERROR);
            throw e10;
        }
    }

    @Override // I9.c
    public final AbstractC3022l<List<IdentifiedLanguage>> a0(final String str) {
        C0860j.m(str, "Text can not be null");
        final d dVar = (d) this.f29115x.get();
        C0860j.p(dVar != null, "LanguageIdentification has been closed");
        final boolean zB = true ^ dVar.b();
        return dVar.a(this.f29114w, new Callable() { // from class: com.google.mlkit.nl.languageid.internal.b
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return this.f29121a.D(dVar, str, zB);
            }
        }, this.f29116y.b());
    }

    @Override // L7.h
    public final com.google.android.gms.common.c[] c() {
        return this.f29117z == EnumC2213f3.TYPE_THICK ? m.f3375a : new com.google.android.gms.common.c[]{m.f3386l};
    }

    @Override // I9.c, java.io.Closeable, java.lang.AutoCloseable
    @y(AbstractC1440j.a.ON_DESTROY)
    public void close() {
        d dVar = (d) this.f29115x.getAndSet(null);
        if (dVar == null) {
            return;
        }
        this.f29116y.a();
        dVar.f(this.f29114w);
        T4 t10 = this.f29112u;
        C2231i3 c2231i3 = new C2231i3();
        c2231i3.c(this.f29117z);
        E3 e10 = new E3();
        e10.f(S(this.f29111q.a()));
        c2231i3.e(e10.i());
        t10.c(W4.e(c2231i3, 1), EnumC2225h3.ON_DEVICE_LANGUAGE_IDENTIFICATION_CLOSE);
    }
}
