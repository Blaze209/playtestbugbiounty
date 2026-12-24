package com.google.android.gms.common.api.internal;

import M7.C0851a;
import com.google.android.gms.common.api.Status;
import com.google.errorprone.annotations.ResultIgnorabilityUnspecified;
import p213n8.C3023m;

/* JADX INFO: renamed from: com.google.android.gms.common.api.internal.u, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.4.0 */
/* JADX INFO: loaded from: classes2.dex */
public class C2038u {
    public static <ResultT> void a(Status status, ResultT resultt, C3023m<ResultT> c3023m) {
        if (status.t()) {
            c3023m.c(resultt);
        } else {
            c3023m.b(C0851a.a(status));
        }
    }

    public static void b(Status status, C3023m<Void> c3023m) {
        a(status, null, c3023m);
    }

    @ResultIgnorabilityUnspecified
    public static <ResultT> boolean c(Status status, ResultT resultt, C3023m<ResultT> c3023m) {
        return status.t() ? c3023m.e(resultt) : c3023m.d(C0851a.a(status));
    }
}
