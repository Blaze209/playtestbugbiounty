package com.facebook.react.modules.network;

import android.content.Context;
import java.io.File;
import java.util.concurrent.TimeUnit;
import ke.C2910c;
import ke.z;

/* JADX INFO: compiled from: OkHttpClientProvider.java */
/* JADX INFO: loaded from: classes2.dex */
public class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static z f24904a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static i f24905b;

    public static z a() {
        i iVar = f24905b;
        return iVar != null ? iVar.a() : c().c();
    }

    public static z b(Context context) {
        i iVar = f24905b;
        return iVar != null ? iVar.a() : d(context).c();
    }

    public static z.a c() {
        z.a aVar = new z.a();
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        return aVar.f(0L, timeUnit).S(0L, timeUnit).W(0L, timeUnit).h(new p());
    }

    public static z.a d(Context context) {
        return e(context, 10485760);
    }

    public static z.a e(Context context, int i10) {
        z.a aVarC = c();
        return i10 == 0 ? aVarC : aVarC.d(new C2910c(new File(context.getCacheDir(), "http-cache"), i10));
    }

    public static z f() {
        if (f24904a == null) {
            f24904a = a();
        }
        return f24904a;
    }

    public static void g(i iVar) {
        f24905b = iVar;
    }
}
