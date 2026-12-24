package com.google.android.gms.auth.api.signin.internal;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.4.0 */
/* JADX INFO: loaded from: classes2.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f26452a = 1;

    public b a(Object obj) {
        this.f26452a = (this.f26452a * 31) + (obj == null ? 0 : obj.hashCode());
        return this;
    }

    public int b() {
        return this.f26452a;
    }

    public final b c(boolean z10) {
        this.f26452a = (this.f26452a * 31) + (z10 ? 1 : 0);
        return this;
    }
}
