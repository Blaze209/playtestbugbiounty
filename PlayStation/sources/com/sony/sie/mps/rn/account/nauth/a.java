package com.sony.sie.mps.rn.account.nauth;

import android.content.Context;
import java.util.concurrent.ExecutorService;
import p079eb.m;

/* JADX INFO: compiled from: NativeAuth.java */
/* JADX INFO: loaded from: classes2.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f30028a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Xa.a f30029b;

    public a(Context context, Xa.a aVar) {
        this.f30028a = context;
        this.f30029b = aVar;
    }

    public void a(ExecutorService executorService, int i10, d dVar) {
        if (i10 < 0) {
            i10 = 60000;
        }
        m mVarC = Wa.b.c(this.f30028a, this.f30029b);
        c cVarA = c.a();
        cVarA.b(this.f30028a, executorService, i10);
        cVarA.c(mVarC, dVar);
    }
}
