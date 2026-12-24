package com.facebook.soloader;

import android.annotation.SuppressLint;

/* JADX INFO: compiled from: InstrumentedSoFileLoader.java */
/* JADX INFO: loaded from: classes2.dex */
public class o implements x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final x f26168a;

    public o(x xVar) {
        this.f26168a = xVar;
    }

    @Override // com.facebook.soloader.x
    @SuppressLint({"CatchGeneralException", "EmptyCatchBlock"})
    public void a(String str, int i10) {
        V6.b.j(this.f26168a, "load", i10);
        try {
            this.f26168a.a(str, i10);
            V6.b.i(null);
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                V6.b.i(th);
                throw th2;
            }
        }
    }
}
