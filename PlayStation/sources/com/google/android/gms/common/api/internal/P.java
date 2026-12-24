package com.google.android.gms.common.api.internal;

import M7.C0858h;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.4.0 */
/* JADX INFO: loaded from: classes2.dex */
final class P {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final C2013b f26556a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.google.android.gms.common.c f26557b;

    /* synthetic */ P(C2013b c2013b, com.google.android.gms.common.c cVar, O o10) {
        this.f26556a = c2013b;
        this.f26557b = cVar;
    }

    public final boolean equals(Object obj) {
        if (obj != null && (obj instanceof P)) {
            P p10 = (P) obj;
            if (C0858h.b(this.f26556a, p10.f26556a) && C0858h.b(this.f26557b, p10.f26557b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return C0858h.c(this.f26556a, this.f26557b);
    }

    public final String toString() {
        return C0858h.d(this).a("key", this.f26556a).a("feature", this.f26557b).toString();
    }
}
