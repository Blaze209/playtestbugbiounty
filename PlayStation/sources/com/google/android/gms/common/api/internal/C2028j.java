package com.google.android.gms.common.api.internal;

import M7.C0860j;
import android.os.Looper;
import java.util.concurrent.Executor;

/* JADX INFO: renamed from: com.google.android.gms.common.api.internal.j, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.4.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C2028j<L> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Executor f26625a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private volatile Object f26626b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private volatile a f26627c;

    /* JADX INFO: renamed from: com.google.android.gms.common.api.internal.j$a */
    /* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.4.0 */
    public static final class a<L> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Object f26628a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final String f26629b;

        a(L l10, String str) {
            this.f26628a = l10;
            this.f26629b = str;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return this.f26628a == aVar.f26628a && this.f26629b.equals(aVar.f26629b);
        }

        public int hashCode() {
            return (System.identityHashCode(this.f26628a) * 31) + this.f26629b.hashCode();
        }
    }

    /* JADX INFO: renamed from: com.google.android.gms.common.api.internal.j$b */
    /* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.4.0 */
    public interface b<L> {
        void a(L l10);

        void b();
    }

    C2028j(Looper looper, L l10, String str) {
        this.f26625a = new U7.a(looper);
        this.f26626b = C0860j.m(l10, "Listener must not be null");
        this.f26627c = new a(l10, C0860j.f(str));
    }

    public void a() {
        this.f26626b = null;
        this.f26627c = null;
    }

    public a<L> b() {
        return this.f26627c;
    }

    public void c(final b<? super L> bVar) {
        C0860j.m(bVar, "Notifier must not be null");
        this.f26625a.execute(new Runnable() { // from class: com.google.android.gms.common.api.internal.X
            @Override // java.lang.Runnable
            public final void run() {
                this.f26570q.d(bVar);
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    final void d(b bVar) {
        Object obj = this.f26626b;
        if (obj == null) {
            bVar.b();
            return;
        }
        try {
            bVar.a(obj);
        } catch (RuntimeException e10) {
            bVar.b();
            throw e10;
        }
    }

    C2028j(Executor executor, L l10, String str) {
        this.f26625a = (Executor) C0860j.m(executor, "Executor must not be null");
        this.f26626b = C0860j.m(l10, "Listener must not be null");
        this.f26627c = new a(l10, C0860j.f(str));
    }
}
