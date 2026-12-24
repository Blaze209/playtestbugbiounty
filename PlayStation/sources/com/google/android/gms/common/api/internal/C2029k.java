package com.google.android.gms.common.api.internal;

import M7.C0860j;
import android.os.Looper;
import java.util.concurrent.Executor;

/* JADX INFO: renamed from: com.google.android.gms.common.api.internal.k, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.4.0 */
/* JADX INFO: loaded from: classes2.dex */
public class C2029k {
    public static <L> C2028j<L> a(L l10, Looper looper, String str) {
        C0860j.m(l10, "Listener must not be null");
        C0860j.m(looper, "Looper must not be null");
        C0860j.m(str, "Listener type must not be null");
        return new C2028j<>(looper, l10, str);
    }

    public static <L> C2028j<L> b(L l10, Executor executor, String str) {
        C0860j.m(l10, "Listener must not be null");
        C0860j.m(executor, "Executor must not be null");
        C0860j.m(str, "Listener type must not be null");
        return new C2028j<>(executor, l10, str);
    }

    public static <L> C2028j.a<L> c(L l10, String str) {
        C0860j.m(l10, "Listener must not be null");
        C0860j.m(str, "Listener type must not be null");
        C0860j.g(str, "Listener type must not be empty");
        return new C2028j.a<>(l10, str);
    }
}
