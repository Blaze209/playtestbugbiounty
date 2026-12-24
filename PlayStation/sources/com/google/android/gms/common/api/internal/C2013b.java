package com.google.android.gms.common.api.internal;

import L7.a.d;
import M7.C0858h;

/* JADX INFO: renamed from: com.google.android.gms.common.api.internal.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.4.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C2013b<O extends L7.a.d> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f26582a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final L7.a f26583b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final L7.a.d f26584c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f26585d;

    private C2013b(L7.a aVar, L7.a.d dVar, String str) {
        this.f26583b = aVar;
        this.f26584c = dVar;
        this.f26585d = str;
        this.f26582a = C0858h.c(aVar, dVar, str);
    }

    public static <O extends L7.a.d> C2013b<O> a(L7.a<O> aVar, O o10, String str) {
        return new C2013b<>(aVar, o10, str);
    }

    public final String b() {
        return this.f26583b.c();
    }

    public final boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C2013b)) {
            return false;
        }
        C2013b c2013b = (C2013b) obj;
        return C0858h.b(this.f26583b, c2013b.f26583b) && C0858h.b(this.f26584c, c2013b.f26584c) && C0858h.b(this.f26585d, c2013b.f26585d);
    }

    public final int hashCode() {
        return this.f26582a;
    }
}
